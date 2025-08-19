package com.bytedance.android.livesdk.utils;

/* loaded from: classes52.dex */
public class DoubleClickUtil {
    public static int LIZ = -1;
    public static long LIZIZ;

    public static boolean isDoubleClick(int i) {
        if (LIZ != i) {
            LIZ = i;
            LIZIZ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ < 500) {
            return true;
        }
        LIZIZ = jCurrentTimeMillis;
        return false;
    }

    public static boolean isDoubleClick(int i, long j) {
        if (LIZ != i) {
            LIZ = i;
            LIZIZ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ < j) {
            return true;
        }
        LIZIZ = jCurrentTimeMillis;
        return false;
    }
}
