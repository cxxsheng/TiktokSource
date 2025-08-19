package com.bytedance.common.jato.lock;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes.dex */
public class LockMaxSpinsOpt {
    public static native void nativeSetMaxSpins(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void setLockMaxSpins(int i) {
        nativeSetMaxSpins(i);
    }
}
