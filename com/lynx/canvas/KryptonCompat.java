package com.lynx.canvas;

/* loaded from: classes30.dex */
public class KryptonCompat {
    public static native long nativeEnsureTaskRunnerForCurrentThread();

    public static long EnsureTaskRunnerForCurrentThread() {
        return nativeEnsureTaskRunnerForCurrentThread();
    }
}
