package com.bytedance.common.jato.threads;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class ThreadSuspendTimeout {
    public static native void setSuspendTimeoutInSeconds(long j);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
