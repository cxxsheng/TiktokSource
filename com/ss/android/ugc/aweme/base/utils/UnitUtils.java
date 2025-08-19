package com.ss.android.ugc.aweme.base.utils;

import X.C840820Wrt;
import android.content.Context;

/* loaded from: classes40.dex */
public class UnitUtils {
    public static double scale = -1.0d;

    public static long day2Mill(int i) {
        return i * 86400000;
    }

    public static long day2Minute(int i) {
        return i * 1440;
    }

    public static long day2Second(int i) {
        return i * 86400;
    }

    public static long hour2Mill(int i) {
        return i * 3600000;
    }

    public static long min2Mill(long j) {
        return j * 60000;
    }

    public static long min2Second(long j) {
        return j * 60;
    }

    public static long second2Mill(long j) {
        return j * 1000;
    }

    public static void resetScale() {
        scale = -1.0d;
    }

    public static long mill2Second(long j) {
        return j / 1000;
    }

    public static long min2Day(long j) {
        return j / 1440;
    }

    public static int mill2Day(long j) {
        return (int) (j / 86400000);
    }

    public static int mill2Hour(long j) {
        return (int) (j / 3600000);
    }

    public static int mill2Minutes(long j) {
        return (int) (j / 60000);
    }

    public static int px2sp(double d) {
        return (int) ((d / C840820Wrt.LIZJ().getResources().getDisplayMetrics().scaledDensity) + 0.5d);
    }

    public static int sp2px(double d) {
        return (int) ((d * C840820Wrt.LIZJ().getResources().getDisplayMetrics().scaledDensity) + 0.5d);
    }

    public static int dp2px(double d) {
        if (scale == -1.0d) {
            scale = C840820Wrt.LIZJ().getResources().getDisplayMetrics().density;
        }
        return (int) ((d * scale) + 0.5d);
    }

    public static int px2dp(double d) {
        if (scale == -1.0d) {
            scale = C840820Wrt.LIZJ().getResources().getDisplayMetrics().density;
        }
        return (int) ((d / scale) + 0.5d);
    }

    public static int csspx2px(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) / 2.0f);
    }

    public static int dp2px(Context context, double d) {
        if (context == null) {
            return dp2px(d);
        }
        return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5d);
    }

    public static int px2csspx(Context context, int i) {
        return (int) ((i * 2.0f) / context.getResources().getDisplayMetrics().density);
    }
}
