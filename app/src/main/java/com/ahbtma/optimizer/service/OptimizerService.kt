package com.ahbtma.optimizer.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat

class OptimizerService : Service() {

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(1, createNotification())
        // Perform optimization tasks
        return START_STICKY
    }

    private fun createNotification(): android.app.Notification {
        return NotificationCompat.Builder(this, "optimizer_channel")
            .setContentTitle("AhBtMa Optimizer")
            .setContentText("Đang tối ưu hóa...")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()
    }
}
