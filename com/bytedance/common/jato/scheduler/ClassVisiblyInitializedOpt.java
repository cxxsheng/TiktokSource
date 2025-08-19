package com.bytedance.common.jato.scheduler;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class ClassVisiblyInitializedOpt {
    public static native void enable();

    public static native void setMax(int i);

    public static native void setUseMembarrier(boolean z);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
