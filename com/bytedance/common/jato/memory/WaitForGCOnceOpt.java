package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class WaitForGCOnceOpt {
    public static native void enableInner(long j);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void enable() {
        enableInner(Runtime.getRuntime().maxMemory());
    }
}
