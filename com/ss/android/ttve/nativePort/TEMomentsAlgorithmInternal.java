package com.ss.android.ttve.nativePort;

import com.ss.android.ttve.model.VEMomentsBimInputImage;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ttve.model.VEMomentsCimInput;
import com.ss.android.ttve.model.VEMomentsCimResult;
import com.ss.android.ttve.model.refactor.VEAlgorithmInitParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmInput;
import com.ss.android.ttve.model.refactor.VEAlgorithmOutput;
import com.ss.android.ttve.model.refactor.VEAlgorithmRuntimeParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmSuperParams;

/* loaded from: classes32.dex */
public class TEMomentsAlgorithmInternal {
    public long LIZ;

    private native long nativeCreateHandler(int i);

    private native int nativeDestroyAlgorithmEnv(long j);

    private native VEAlgorithmOutput nativeGetAlgorithmResult(long j, VEAlgorithmInput vEAlgorithmInput, VEAlgorithmRuntimeParams vEAlgorithmRuntimeParams);

    private native VEMomentsBimResult nativeGetBimImageInfo(long j, VEMomentsBimInputImage vEMomentsBimInputImage, int i);

    private native VEMomentsBimResult nativeGetBimVideoInfo(long j, VEMomentsBimInputVideo vEMomentsBimInputVideo, int i);

    private native VEMomentsCimResult nativeGetCimInfo(long j, VEMomentsCimInput vEMomentsCimInput);

    private native VEMomentsBimResult nativeGetIntelligentTemplateBimImageInfo(long j, VEMomentsBimInputImage vEMomentsBimInputImage, int i, boolean z);

    private native VEMomentsBimResult nativeGetIntelligentTemplateBimVideoInfo(long j, VEMomentsBimInputVideo vEMomentsBimInputVideo, int i, boolean z);

    private native int nativeInitAlgorithmEnv(long j, VEAlgorithmInitParams vEAlgorithmInitParams, VEAlgorithmSuperParams vEAlgorithmSuperParams);

    static {
        TENativeLibsLoader.loadLibrary();
    }

    public final synchronized int LIZ() {
        long j = this.LIZ;
        if (j <= 0) {
            return -112;
        }
        int iNativeDestroyAlgorithmEnv = nativeDestroyAlgorithmEnv(j);
        this.LIZ = 0L;
        return iNativeDestroyAlgorithmEnv;
    }

    public final synchronized VEMomentsCimResult LJ(VEMomentsCimInput vEMomentsCimInput) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetCimInfo(j, vEMomentsCimInput);
    }

    public final synchronized VEAlgorithmOutput LIZIZ(VEAlgorithmInput vEAlgorithmInput, VEAlgorithmRuntimeParams vEAlgorithmRuntimeParams) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetAlgorithmResult(j, vEAlgorithmInput, vEAlgorithmRuntimeParams);
    }

    public final synchronized VEMomentsBimResult LIZJ(VEMomentsBimInputImage vEMomentsBimInputImage, int i) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetBimImageInfo(j, vEMomentsBimInputImage, i);
    }

    public final synchronized VEMomentsBimResult LIZLLL(VEMomentsBimInputVideo vEMomentsBimInputVideo, int i) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetBimVideoInfo(j, vEMomentsBimInputVideo, i);
    }

    public final synchronized int LJII(VEAlgorithmInitParams vEAlgorithmInitParams, VEAlgorithmSuperParams vEAlgorithmSuperParams) {
        if (this.LIZ > 0) {
            return -2;
        }
        long jNativeCreateHandler = nativeCreateHandler(vEAlgorithmInitParams.initType.getValue());
        this.LIZ = jNativeCreateHandler;
        if (jNativeCreateHandler <= 0) {
            return -112;
        }
        return nativeInitAlgorithmEnv(jNativeCreateHandler, vEAlgorithmInitParams, vEAlgorithmSuperParams);
    }

    public final synchronized VEMomentsBimResult LJFF(VEMomentsBimInputImage vEMomentsBimInputImage, int i, boolean z) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetIntelligentTemplateBimImageInfo(j, vEMomentsBimInputImage, i, z);
    }

    public final synchronized VEMomentsBimResult LJI(VEMomentsBimInputVideo vEMomentsBimInputVideo, int i, boolean z) {
        long j = this.LIZ;
        if (j <= 0) {
            return null;
        }
        return nativeGetIntelligentTemplateBimVideoInfo(j, vEMomentsBimInputVideo, i, z);
    }
}
