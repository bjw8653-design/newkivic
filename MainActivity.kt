package com.example.navertokivic

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.thinkware.smarthud.NaviHUDData

class MainActivity : Activity() {

    private lateinit var testClient: KivicOneNaviClient
    private val handler = Handler(Looper.getMainLooper())
    private var isSendingTest = false
    private var testTbtCode = 11
    private lateinit var statusText: TextView

    private val testLoop = object : Runnable {
        override fun run() {
            if (!isSendingTest) return
            val data = NaviHUDData().apply {
                basicData.naviDisplayStatus = 1
                basicData.naviStatus = 1
                basicData.gpsMode = 1
                basicData.isGps = 1
                basicData.posSpeed = 68
                basicData.totalDistance = 5400
                basicData.totalTime = 600L

                currentTbt.tbtDistance = 250
                currentTbt.tbtCode = testTbtCode
                currentTbt.tbtName = "테스트 도로"

                nextTbt.tbtDistance = 500
                nextTbt.tbtCode = 11
                safeData.isSafe = 0
            }
            testClient.send(data)
            statusText.text = "테스트 송출 중 (코드: $testTbtCode / 68km/h / 250m)\n최근 로그: ${NaverToKivicService.lastLog}"
            handler.postDelayed(this, 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        testClient = KivicOneNaviClient(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        statusText = TextView(this).apply {
            text = "1. 키빅 앱에서 내비 모드를 OneNavi로 설정하세요.\n2. 아래 권한 허용 후 테스트를 눌러보세요."
            textSize = 15f
        }

        val btnPermNoti = Button(this).apply {
            text = "1. 알림 접근 권한 설정 열기"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        val btnPermGps = Button(this).apply {
            text = "2. 위치(GPS) 권한 허용"
            setOnClickListener {
                requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 100)
            }
        }

        val btnToggleTest = Button(this).apply {
            text = "3. 가짜 TBT 테스트 시작 / 중지"
            setOnClickListener {
                if (!isSendingTest) {
                    testClient.connect()
                    isSendingTest = true
                    handler.postDelayed(testLoop, 500L)
                } else {
                    isSendingTest = false
                    handler.removeCallbacks(testLoop)
                    testClient.disconnect()
                    statusText.text = "테스트 중지됨\n최근 로그: ${NaverToKivicService.lastLog}"
                }
            }
        }

        val btnCodePlus = Button(this).apply {
            text = "회전 코드(tbtCode) +1 증가"
            setOnClickListener {
                testTbtCode++
                statusText.text = "현재 테스트 코드: $testTbtCode"
            }
        }

        val btnCodeMinus = Button(this).apply {
            text = "회전 코드(tbtCode) -1 감소"
            setOnClickListener {
                if (testTbtCode > 0) testTbtCode--
                statusText.text = "현재 테스트 코드: $testTbtCode"
            }
        }

        layout.addView(statusText)
        layout.addView(btnPermNoti)
        layout.addView(btnPermGps)
        layout.addView(btnToggleTest)
        layout.addView(btnCodePlus)
        layout.addView(btnCodeMinus)
        setContentView(layout)
    }

    override fun onDestroy() {
        super.onDestroy()
        isSendingTest = false
        handler.removeCallbacks(testLoop)
        testClient.disconnect()
    }
}
