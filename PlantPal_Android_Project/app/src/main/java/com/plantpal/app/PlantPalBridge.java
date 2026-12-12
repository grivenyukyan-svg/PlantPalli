package com.plantpal.app;

import android.content.Context;
import android.content.Intent;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;
import android.webkit.JavascriptInterface;

public class PlantPalBridge {
    private final Context context;
    PlantPalBridge(Context context) { this.context = context; }

    @JavascriptInterface
    public void scheduleReminder(String plant, int hour, int minute, int repeatDays) {
        int requestCode = Math.abs(plant.hashCode());
        Intent intent = new Intent(context, ReminderReceiver.class);
        intent.putExtra("plant", plant);
        PendingIntent pending = PendingIntent.getBroadcast(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.set(java.util.Calendar.HOUR_OF_DAY, hour);
        cal.set(java.util.Calendar.MINUTE, minute);
        cal.set(java.util.Calendar.SECOND, 0);
        if (cal.getTimeInMillis() <= System.currentTimeMillis()) cal.add(java.util.Calendar.DAY_OF_YEAR, 1);
        long interval = Math.max(1, repeatDays) * AlarmManager.INTERVAL_DAY;
        AlarmManager alarms = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        alarms.setInexactRepeating(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), interval, pending);
    }
}
