package com.ss.android.ttve.nativePort;

import com.ss.android.ttve.model.VEAlgorithmResult;

/* loaded from: classes30.dex */
public class TEAlgorithmUtils {
    public static long mHandler = -1;

    public static native long nativeCreateHandler();

    public static native int nativeInitAlgorithm(long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, long j2, long j3, int i, int i2, int i3);

    public static native void nativeRelease(long j);

    public static native int nativeSetC1Param(long j, int i, float f);

    public static native int nativeSetFaceClustingParam(long j, int i, float f);

    public static native int nativeSetFaceParam(long j, int i, float f);

    public static native VEAlgorithmResult nativeStart(long j, String str, boolean z);

    public static native VEAlgorithmResult nativeStartFaceClusting(long j, float[] fArr, int i, int i2);

    public static native VEAlgorithmResult nativeStartSimilarity(long j, byte[][] bArr, int i);

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public static void release() {
        long j = mHandler;
        if (j == -1) {
            return;
        }
        nativeRelease(j);
        mHandler = -1L;
    }

    public static VEAlgorithmResult startSimilarity(byte[][] bArr) {
        return nativeStartSimilarity(mHandler, bArr, bArr.length);
    }

    public static int setC1Param(int i, float f) {
        return nativeSetC1Param(mHandler, i, f);
    }

    public static int setFaceClustingParam(int i, float f) {
        return nativeSetFaceClustingParam(mHandler, i, f);
    }

    public static int setFaceParam(int i, float f) {
        return nativeSetFaceParam(mHandler, i, f);
    }

    public static VEAlgorithmResult start(String str, boolean z) {
        return nativeStart(mHandler, str, z);
    }

    public static VEAlgorithmResult startFaceClusting(float[] fArr, int i) {
        return nativeStartFaceClusting(mHandler, fArr, fArr.length, i);
    }

    public static int initAlgorithm(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, long j, long j2, int i, int i2, int i3) {
        long jNativeCreateHandler = nativeCreateHandler();
        mHandler = jNativeCreateHandler;
        if (jNativeCreateHandler <= 0) {
            return -106;
        }
        return nativeInitAlgorithm(jNativeCreateHandler, z, z2, z3, z4, z5, z6, j, j2, i, i3, i2);
    }
}
