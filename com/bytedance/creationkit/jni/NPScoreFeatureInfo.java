package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPScoreFeatureInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getScore() {
        return NLEPresetJNI.NPScoreFeatureInfo_score_get(this.swigCPtr, this);
    }

    public double getTimestamp() {
        return NLEPresetJNI.NPScoreFeatureInfo_timestamp_get(this.swigCPtr, this);
    }

    public NPScoreFeatureInfo() {
        this(NLEPresetJNI.new_NPScoreFeatureInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPScoreFeatureInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPScoreFeatureInfo nPScoreFeatureInfo) {
        if (nPScoreFeatureInfo == null) {
            return 0L;
        }
        return nPScoreFeatureInfo.swigCPtr;
    }

    public void setScore(float f) {
        NLEPresetJNI.NPScoreFeatureInfo_score_set(this.swigCPtr, this, f);
    }

    public void setTimestamp(double d) {
        NLEPresetJNI.NPScoreFeatureInfo_timestamp_set(this.swigCPtr, this, d);
    }

    public NPScoreFeatureInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
