package com.bytedance.common.jato.gfx;

import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes21.dex */
public class JatoWebViewUtil {
    public static native boolean nInitVizThreadOptHook(int i);

    public static native boolean nOptimizeVizThreadPrio(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void initVizThreadOpt() {
        initVizThreadOpt(-1000);
    }

    public static void initVizThreadOpt(int i) {
        nInitVizThreadOptHook(i);
    }

    public static void optimizeVizThreadPriority(int i) {
        nOptimizeVizThreadPrio(i);
    }
}
