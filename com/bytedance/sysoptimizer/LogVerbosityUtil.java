package com.bytedance.sysoptimizer;

/* loaded from: classes21.dex */
public class LogVerbosityUtil {
    public static native void nOpen();

    public static void open() {
        if (SysOptimizer.loadOptimizerLibrary(null)) {
            nOpen();
        }
    }
}
