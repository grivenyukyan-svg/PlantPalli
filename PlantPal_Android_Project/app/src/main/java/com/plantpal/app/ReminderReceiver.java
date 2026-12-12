package com.plantpal.app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class ReminderReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String plant = intent.getStringExtra("plant");
        if (plant == null || plant.trim().isEmpty()) plant = "your plant";
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        String channelId = "plantpal_reminders";
        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(new NotificationChannel(channelId, "Plant reminders", NotificationManager.IMPORTANCE_DEFAULT));
        }
        Intent open = new Intent(context, MainActivity.class);
        PendingIntent content = PendingIntent.getActivity(context, 0, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        android.app.Notification.Builder builder = Build.VERSION.SDK_INT >= 26
            ? new android.app.Notification.Builder(context, channelId)
            : new android.app.Notification.Builder(context);
        builder.setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Time to water!")
            .setContentText("Check on " + plant + " 🌱")
            .setAutoCancel(true)
            .setContentIntent(content);
        manager.notify(Math.abs(plant.hashCode()), builder.build());
    }
}
