package com.bytedance.creationkit.jni;

/* loaded from: classes32.dex */
public class NPFaceFeatureInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getBottom() {
        return NLEPresetJNI.NPFaceFeatureInfo_bottom_get(this.swigCPtr, this);
    }

    public float getLeft() {
        return NLEPresetJNI.NPFaceFeatureInfo_left_get(this.swigCPtr, this);
    }

    public float getRight() {
        return NLEPresetJNI.NPFaceFeatureInfo_right_get(this.swigCPtr, this);
    }

    public float getTop() {
        return NLEPresetJNI.NPFaceFeatureInfo_top_get(this.swigCPtr, this);
    }

    public NPFaceFeatureInfo() {
        this(NLEPresetJNI.new_NPFaceFeatureInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                NLEPresetJNI.delete_NPFaceFeatureInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(NPFaceFeatureInfo nPFaceFeatureInfo) {
        if (nPFaceFeatureInfo == null) {
            return 0L;
        }
        return nPFaceFeatureInfo.swigCPtr;
    }

    public void setBottom(float f) {
        NLEPresetJNI.NPFaceFeatureInfo_bottom_set(this.swigCPtr, this, f);
    }

    public void setLeft(float f) {
        NLEPresetJNI.NPFaceFeatureInfo_left_set(this.swigCPtr, this, f);
    }

    public void setRight(float f) {
        NLEPresetJNI.NPFaceFeatureInfo_right_set(this.swigCPtr, this, f);
    }

    public void setTop(float f) {
        NLEPresetJNI.NPFaceFeatureInfo_top_set(this.swigCPtr, this, f);
    }

    public NPFaceFeatureInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
