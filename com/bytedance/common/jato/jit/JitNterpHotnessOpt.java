package com.bytedance.common.jato.jit;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class JitNterpHotnessOpt {
    public static native void setJitHotness(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
