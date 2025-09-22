package com.example.memestreamapp_icetask2

import android.content.Context
import android.os.Build

object NotificationUtil {

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "MemeStream notifications"
            val desc = "Notifications for new nearby memes and trending memes"
            val importance = android.app.NotificationManager.IMPORTANCE_DEFAULT
            val channel = android.app.NotificationChannel("meme_stream_channel", name, importance)
            channel.description = desc
            val nm = context.getSystemService(android.content.Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
            nm.createNotificationChannel(channel)
        }
    }
}