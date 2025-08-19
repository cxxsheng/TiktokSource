package com.ss.android.vesdk.lens;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VERhythmicMotionParam extends VEBaseRecorderLensParams {
    public float[] cropList = new float[3];
    public float maxAlpha;
    public float maxVelocity;

    public VERhythmicMotionParam() {
        this.algorithmFlag = 29;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setFloatArray("CropList", this.cropList);
        bundle.setFloat("MaxAlpha", this.maxAlpha);
        bundle.setFloat("MaxVelocity", this.maxVelocity);
        return bundle;
    }
}
