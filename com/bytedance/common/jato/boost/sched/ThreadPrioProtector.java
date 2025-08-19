package com.bytedance.common.jato.boost.sched;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class ThreadPrioProtector {
    public static native void addThreadPrioProtect(int i, int i2, int i3);

    public static native void nativeInit();

    public static native void setPrioProtectEnabled(boolean z);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
