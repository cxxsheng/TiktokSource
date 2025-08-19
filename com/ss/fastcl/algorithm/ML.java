package com.ss.fastcl.algorithm;

/* loaded from: classes.dex */
public class ML {

    public enum AlgoType {
        XGB,
        LGBM
    }

    public static native long nativeCreateEngineInstance(String str, int i);

    public static native void nativeDestroyEngine(long j);

    public static native int nativePredicationEngine(long j, long j2, long j3);
}
