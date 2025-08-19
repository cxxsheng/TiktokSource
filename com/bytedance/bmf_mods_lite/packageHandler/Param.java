package com.bytedance.bmf_mods_lite.packageHandler;

import X.C2304801F3j;

/* loaded from: classes47.dex */
public class Param {
    public long LIZ;

    private native String nativeBmfParamDump(long j);

    private native int nativeBmfParamErase(long j, long j2);

    private native double nativeBmfParamGetDouble(long j, long j2, double d);

    private native double[] nativeBmfParamGetDoubleList(long j, long j2, double[] dArr);

    private native float nativeBmfParamGetFloat(long j, long j2, float f);

    private native float[] nativeBmfParamGetFloatList(long j, long j2, float[] fArr);

    private native int nativeBmfParamGetInt(long j, long j2, int i);

    private native int[] nativeBmfParamGetIntList(long j, long j2, int[] iArr);

    private native long nativeBmfParamGetLong(long j, long j2, long j3);

    private native long[] nativeBmfParamGetLongList(long j, long j2, long[] jArr);

    private native String nativeBmfParamGetString(long j, long j2, String str);

    private native boolean nativeBmfParamHasKey(long j, long j2);

    private native int nativeBmfParamSetDouble(long j, long j2, double d);

    private native int nativeBmfParamSetDoubleList(long j, long j2, double[] dArr);

    private native int nativeBmfParamSetFloat(long j, long j2, float f);

    private native int nativeBmfParamSetFloatList(long j, long j2, float[] fArr);

    private native int nativeBmfParamSetInt(long j, long j2, int i);

    private native int nativeBmfParamSetIntList(long j, long j2, int[] iArr);

    private native int nativeBmfParamSetLong(long j, long j2, long j3);

    private native int nativeBmfParamSetLongList(long j, long j2, long[] jArr);

    private native int nativeBmfParamSetString(long j, long j2, String str);

    private native long nativeCreateBmfParam();

    private native void nativeReleaseBmfParam(long j);

    public final void finalize() {
        long j = this.LIZ;
        if (j != 0) {
            nativeReleaseBmfParam(j);
            this.LIZ = 0L;
        }
    }

    public Param() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return;
        }
        this.LIZ = nativeCreateBmfParam();
    }

    public final void LIZ(long j, float[] fArr) {
        long j2 = this.LIZ;
        if (j2 == 0) {
            return;
        }
        nativeBmfParamSetFloatList(j2, j, fArr);
    }

    public final void LIZIZ(int i, long j) {
        long j2 = this.LIZ;
        if (j2 == 0) {
            return;
        }
        nativeBmfParamSetInt(j2, j, i);
    }
}
