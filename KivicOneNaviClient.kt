package com.example.navertokivic

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import com.thinkware.smarthud.NaviHUDData

class KivicOneNaviClient(private val context: Context) {
    private var messenger: Messenger? = null
    private var isBound = false

    private val connection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            messenger = Messenger(service)
            isBound = true
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            messenger = null
            isBound = false
        }
    }

    fun connect() {
        val intent = Intent("com.kivic.tbt.action.ONENAVI_CONNECTION_START").apply {
            setPackage("com.kivic.hudcontrol")
        }
        context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    fun send(data: NaviHUDData) {
        if (!isBound || messenger == null) return
        val msg = Message.obtain(null, 1) // WHAT_ONE_NAVI_TBT_DATA = 1
        msg.data = Bundle().apply {
            putParcelable("NAVIDATA_INZINIOUS", data)
        }
        try {
            messenger?.send(msg)
        } catch (e: RemoteException) {
            isBound = false
        }
    }

    fun disconnect() {
        if (isBound) {
            context.unbindService(connection)
            isBound = false
            messenger = null
        }
    }
}
