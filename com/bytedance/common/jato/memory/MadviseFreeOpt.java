package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class MadviseFreeOpt {
    public static native boolean replaceDontNeedToFree();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
