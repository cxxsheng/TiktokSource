package com.bytedance.common.jato.util;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes14.dex */
public class TimeUtils {
    public static native float nProcessCpuTimeMultiplier();

    public static native long nSystemTime(int i);

    public static boolean checkInit() {
        return JatoNativeLoader.isLoaded();
    }

    public static long currentProcessTime() {
        if (!checkInit()) {
            return 0L;
        }
        return nSystemTime(2);
    }

    public static long currentThreadTime() {
        if (!checkInit()) {
            return 0L;
        }
        return nSystemTime(3);
    }

    public static long currentBootTime() {
        if (!checkInit()) {
            return System.nanoTime();
        }
        return nSystemTime(4);
    }

    public static long currentTimeNanos() {
        if (!checkInit()) {
            return System.nanoTime();
        }
        return nSystemTime(1);
    }

    public static float processCpuTimeMultiplier() {
        if (!checkInit()) {
            return Runtime.getRuntime().availableProcessors();
        }
        return nProcessCpuTimeMultiplier();
    }
}
