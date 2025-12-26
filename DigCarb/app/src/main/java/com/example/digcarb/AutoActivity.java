package com.example.digcarb;

import android.app.usage.*;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class AutoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!hasPermission()) {
            startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS));
            finish();
            return;
        }

        double totalCO2 = calculateUsageCarbon();

        Intent i = new Intent(this, ResultActivity.class);
        i.putExtra("total", totalCO2);
        startActivity(i);
        finish();
    }

    private boolean hasPermission() {
        UsageStatsManager usm = (UsageStatsManager) getSystemService(USAGE_STATS_SERVICE);
        long time = System.currentTimeMillis();
        List<UsageStats> stats =
                usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY,
                        time - 1000 * 60 * 60 * 24, time);
        return stats != null && !stats.isEmpty();
    }

    private double calculateUsageCarbon() {
        UsageStatsManager usm =
                (UsageStatsManager) getSystemService(USAGE_STATS_SERVICE);

        long time = System.currentTimeMillis();
        List<UsageStats> stats =
                usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY,
                        time - 86400000, time);

        double total = 0;

        for (UsageStats u : stats) {
            double hours = u.getTotalTimeInForeground() / 3600000.0;
            total += CarbonCalculator.appUsageCarbon(hours, "VIDEO");
        }
        return total;
    }
}
