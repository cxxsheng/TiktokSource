package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class SweepInterpreterCacheOpt {
    public static native void enable();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
