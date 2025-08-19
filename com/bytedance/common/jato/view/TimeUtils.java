package com.bytedance.common.jato.view;

/* loaded from: classes49.dex */
public class TimeUtils {
    public static long baseMs;
    public static long baseNs;

    public static long getNow() {
        return System.nanoTime() / 1000;
    }

    public static void init() {
        baseMs = System.currentTimeMillis();
        baseNs = System.nanoTime();
    }

    public static long microToMill(long j) {
        if (baseNs == 0) {
            init();
        }
        return (((j * 1000) - baseNs) / 1000000) + baseMs;
    }

    public static long nanoToMill(long j) {
        if (baseNs == 0) {
            init();
        }
        return ((j - baseNs) / 1000000) + baseMs;
    }
}
