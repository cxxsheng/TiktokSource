package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class YoungGcOpt {
    public static native boolean doYoungGcOpt(double d);

    static {
        JatoNativeLoader.loadLibrary();
    }
}
