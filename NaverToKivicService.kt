package com.example.navertokivic

import android.Manifest
import android.app.Notification
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Handler
import android.os.Looper
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import androidx.core.app.ActivityCompat
import com.thinkware.smarthud.NaviHUDData
import kotlin.math.roundToInt

class NaverToKivicService : NotificationListenerService(), LocationListener {

    companion object {
        private const val TAG = "NaverToKivic"
        private const val NAVER_MAP_PKG = "com.nhn.android.nmap"
        @Volatile var lastLog: String = "대기 중..."
    }

    private lateinit var kivicClient: KivicOneNaviClient
    private var locationManager: LocationManager? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    private var isNavigating = false
    private var currentSpeedKmh = 0
    private var currentDistMeters = 0
    private var currentTbtCode = 11
    private var currentTbtName = ""

    // 5초 타임아웃(ONE_NAVI_ALIVE_CHECK_TIMEOUT) 방지용 1초 주기 전송
    private val heartbeatTask = object : Runnable {
        override fun run() {
            if (isNavigating) {
                sendCurrentState()
            }
            mainHandler.postDelayed(this, 1000L)
        }
    }

    override fun onListenerConnected() {
        super.onListenerConnected()
        kivicClient = KivicOneNaviClient(this)
        kivicClient.connect()
        startGps()
        mainHandler.post(heartbeatTask)
        lastLog = "알림 리스너 및 키빅 서비스 연결 시도 완료"
        Log.d(TAG, lastLog)
    }

    override fun onListenerDisconnected() {
        super.onListenerDisconnected()
        mainHandler.removeCallbacks(heartbeatTask)
        locationManager?.removeUpdates(this)
        if (::kivicClient.isInitialized) {
            kivicClient.disconnect()
        }
    }

    private fun startGps() {
        locationManager = getSystemService(LOCATION_SERVICE) as LocationManager
        if (ActivityCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        locationManager?.requestLocationUpdates(
            LocationManager.GPS_PROVIDER, 500L, 0f, this
        )
    }

    override fun onLocationChanged(location: Location) {
        currentSpeedKmh = if (location.hasSpeed()) {
            (location.speed * 3.6f).roundToInt()
        } else 0
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.packageName != NAVER_MAP_PKG) return

        val extras = sbn.notification.extras
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString().orEmpty()
        val bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString().orEmpty()

        val raw = listOf(title, text, bigText).filter { it.isNotBlank() }.joinToString(" | ")
        val dist = parseDistanceMeters(raw) ?: return

        isNavigating = true
        currentDistMeters = dist
        currentTbtCode = mapTurnCode(raw)
        currentTbtName = title.ifBlank { text }.take(24)
        lastLog = "수신: $raw -> 거리:${dist}m, 코드:$currentTbtCode, 속도:${currentSpeedKmh}"
        Log.d(TAG, lastLog)

        sendCurrentState()
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        if (sbn.packageName != NAVER_MAP_PKG) return
        isNavigating = false
        sendStopState()
    }

    private fun sendCurrentState() {
        if (!::kivicClient.isInitialized) return
        val data = NaviHUDData().apply {
            basicData.naviDisplayStatus = 1
            basicData.naviStatus = 1
            basicData.gpsMode = 1
            basicData.isGps = 1
            basicData.posSpeed = currentSpeedKmh

            currentTbt.tbtDistance = currentDistMeters
            currentTbt.tbtCode = currentTbtCode
            currentTbt.tbtName = currentTbtName

            nextTbt.tbtDistance = 0
            nextTbt.tbtCode = 0
            safeData.isSafe = 0
        }
        kivicClient.send(data)
    }

    private fun sendStopState() {
        if (!::kivicClient.isInitialized) return
        val data = NaviHUDData().apply {
            basicData.naviDisplayStatus = 0
            basicData.naviStatus = 0
        }
        kivicClient.send(data)
    }

    private fun parseDistanceMeters(raw: String): Int? {
        val regex = Regex("""(\d+(?:\.\d+)?)\s*(km|m)""", RegexOption.IGNORE_CASE)
        val match = regex.find(raw) ?: return null
        val value = match.groupValues[1].toDoubleOrNull() ?: return null
        return if (match.groupValues[2].lowercase() == "km") {
            (value * 1000).roundToInt()
        } else {
            value.roundToInt()
        }
    }

    private fun mapTurnCode(raw: String): Int {
        return when {
            raw.contains("유턴") || raw.contains("U턴") -> 14
            raw.contains("좌회전") -> 12
            raw.contains("우회전") -> 13
            raw.contains("왼쪽") -> 17
            raw.contains("오른쪽") -> 18
            raw.contains("목적지") || raw.contains("도착") -> 201
            else -> 11
        }
    }
}
