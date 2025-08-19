package com.lynx.tasm.featurecount;

import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxEnvKey;

/* loaded from: classes46.dex */
public class LynxFeatureCounter {
    public static volatile boolean sEnable = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_FEATURE_COUNTER, false);
    public static volatile boolean sIsNativeLibraryLoaded;

    public static native void nativeFeatureCount(int i, int i2);

    public static void setEnable(boolean z) {
        sEnable = z;
    }

    public static void count(int i, int i2) {
        if (!sEnable) {
            return;
        }
        if (!sIsNativeLibraryLoaded) {
            sIsNativeLibraryLoaded = LynxEnv.inst().isNativeLibraryLoaded();
        }
        if (sIsNativeLibraryLoaded) {
            nativeFeatureCount(i, i2);
        }
    }
}
