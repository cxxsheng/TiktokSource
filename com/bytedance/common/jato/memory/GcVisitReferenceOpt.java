package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class GcVisitReferenceOpt {
    public static native boolean doGcVisitReferenceOpt();

    static {
        JatoNativeLoader.loadLibrary();
    }
}
