package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes47.dex */
public class RegionSpaceMlockOpt {
    public static native void enable(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
