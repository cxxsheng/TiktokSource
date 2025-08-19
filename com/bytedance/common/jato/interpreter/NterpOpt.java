package com.bytedance.common.jato.interpreter;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes.dex */
public class NterpOpt {
    public static native void eraserCanMethodUseNterp();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
