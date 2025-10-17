package com.fkurt.mp3musicplayback

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class MusicService: Service() {
    private var player: MediaPlayer?=null
    private val channelId="music_channel"

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val url = intent?.getStringExtra("url")

        if(Build.VERSION.SDK_INT>= Build.VERSION_CODES.O)
        {
            val channel=NotificationChannel(channelId,"Music Channel",android.app.NotificationManager.IMPORTANCE_LOW)
            val manager=getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
        val notification: Notification =NotificationCompat.Builder(this,channelId)
            .setContentTitle("Now Playing")
            .setContentText("Playing music...")
            .setSmallIcon(R.drawable.ic_launcher_background)//buraya music icon koy
            .build()

        startForeground(1,notification)

        player?.stop()
        player=MediaPlayer().apply {
            setDataSource(url)
            prepare()
            start()
        }

        return START_STICKY
    }

    override fun onDestroy() {
        player?.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

}