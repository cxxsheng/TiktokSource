package com.ss.android.vesdk.algorithm;

import com.ss.android.vesdk.algorithm.VEBachSceneRecognitionParam;

/* loaded from: classes30.dex */
public class VEBachSceneRecognitionResult extends VEScanResult {
    public int mErrCode;
    public float mProb;
    public VEBachSceneRecognitionParam.RECONGNITION_TYPE mType;

    public int getErrCode() {
        return this.mErrCode;
    }

    public float getProb() {
        return this.mProb;
    }

    public VEBachSceneRecognitionParam.RECONGNITION_TYPE getSceneType() {
        return this.mType;
    }
}
