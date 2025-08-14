package com.naskar.routineapp.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.naskar.routineapp.util.NotificationUtil
import com.naskar.routineapp.R

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        NotificationUtil.ensureChannel(context)
        val id = intent.getIntExtra("id", 0)
        val title = intent.getStringExtra("title") ?: "Routine"
        val notif = NotificationCompat.Builder(context, NotificationUtil.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Time for: $title")
            .setContentText("Open Daily hacks")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        NotificationManagerCompat.from(context).notify(id, notif)
    }
}
