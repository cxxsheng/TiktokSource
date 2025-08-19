package com.ss.android.vesdk.algorithm;

/* loaded from: classes30.dex */
public class VEFaceDetectCropResult extends VEScanResult {
    public float mBoyProb;
    public int mSkinTone;

    public float getBoyProb() {
        return this.mBoyProb;
    }

    public int getSkinTone() {
        return this.mSkinTone;
    }

    public void setBoyProb(float f) {
        this.mBoyProb = f;
    }

    public void setSkinTone(int i) {
        this.mSkinTone = i;
    }
}
