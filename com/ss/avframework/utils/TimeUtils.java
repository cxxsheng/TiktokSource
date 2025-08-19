package com.ss.avframework.utils;

import com.ss.avframework.engine.MediaEngineFactory;

/* loaded from: classes8.dex */
public class TimeUtils {
    public static native long nativeNanoTime();

    public static native long nativeTimeUTCMicros();

    static {
        MediaEngineFactory.getVersion();
    }

    public static long currentTimeUs() {
        return nativeNanoTime() / 1000;
    }

    public static long nanoTime() {
        return nativeNanoTime();
    }

    public static long timeUTCMicros() {
        return nativeTimeUTCMicros();
    }

    public static long currentTimeMs() {
        return nativeNanoTime() / 1000000;
    }
}
