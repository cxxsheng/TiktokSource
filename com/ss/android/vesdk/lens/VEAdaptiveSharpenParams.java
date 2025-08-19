package com.ss.android.vesdk.lens;

import com.ss.android.ttve.nativePort.TEBundle;

/* loaded from: classes30.dex */
public class VEAdaptiveSharpenParams extends VEBaseRecorderLensParams {
    public int initDelayFrameCnt;
    public int processDelayFrameCnt;
    public int sceneMode = 3;
    public float amount = -1.0f;
    public float overRatio = -1.0f;
    public float edgeWeightGamma = -1.0f;
    public int diffImgSmoothEnable = -1;
    public int powerLevelPara = 4;

    public VEAdaptiveSharpenParams() {
        this.algorithmFlag = 24;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("SceneMode", this.sceneMode);
        bundle.setFloat("Amount", this.amount);
        bundle.setFloat("OverRatio", this.overRatio);
        bundle.setFloat("EdgeWeightGamma", this.edgeWeightGamma);
        bundle.setInt("DiffImgSmoothEnable", this.diffImgSmoothEnable);
        bundle.setInt("PowerLevelPara", this.powerLevelPara);
        bundle.setInt("InitDelayFrameCnt", this.initDelayFrameCnt);
        bundle.setInt("ProcessDelayFrameCnt", this.processDelayFrameCnt);
        return bundle;
    }
}
