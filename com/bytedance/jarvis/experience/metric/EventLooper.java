package com.bytedance.jarvis.experience.metric;

import android.os.Looper;

/* loaded from: classes.dex */
public class EventLooper {
    public static native boolean nativeInit(long j);

    public static boolean LIZ() {
        if (!SoLoader.hasInitialized() || Looper.myLooper() == null) {
            return false;
        }
        return nativeInit(0L);
    }
}
