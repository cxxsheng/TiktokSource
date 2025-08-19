package com.ss.android.vesdk;

import android.app.ActivityManager;
import android.content.Context;

/* loaded from: classes3.dex */
public class TEMemMonitor {
    public ActivityManager mActivityManager;
    public Context mContext;

    private double getAvailMemorybyService() {
        this.mActivityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        return r1.availMem;
    }

    private double getTotalMemorybyService() {
        this.mActivityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        return r1.totalMem;
    }

    public double sample() {
        double availMemorybyService = getAvailMemorybyService();
        double totalMemorybyService = getTotalMemorybyService();
        if (totalMemorybyService == 0.0d) {
            return 0.0d;
        }
        return with2PointDouble(((totalMemorybyService - availMemorybyService) * 100.0d) / totalMemorybyService);
    }

    public TEMemMonitor(Context context) {
        this.mContext = context;
        this.mActivityManager = (ActivityManager) context.getSystemService("activity");
    }

    private double with2PointDouble(double d) {
        return Math.round(d * 100.0d) / 100.0d;
    }
}
