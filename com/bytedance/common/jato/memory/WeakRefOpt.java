package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class WeakRefOpt {
    public static native boolean reduceBlock();

    public static native boolean repalceDisableCheckpointWithSTW();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
