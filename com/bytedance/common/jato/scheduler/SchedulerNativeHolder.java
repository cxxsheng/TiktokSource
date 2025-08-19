package com.bytedance.common.jato.scheduler;

import android.content.Context;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class SchedulerNativeHolder {
    public static boolean sInited;

    public static native int nativeInit(int i, int i2, Context context);

    public static synchronized boolean ensureInited() {
        if (!sInited && JatoNativeLoader.loadLibrary()) {
            sInited = true;
        }
        return sInited;
    }
}
