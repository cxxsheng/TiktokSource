package com.bytedance.common.jato.jit;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class JitPassesOpt {
    public static native void setPasses(String[] strArr);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
