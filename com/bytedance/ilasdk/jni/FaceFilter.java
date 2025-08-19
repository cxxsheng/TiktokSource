package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class FaceFilter {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getMax_face_in_per_asset_() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_in_per_asset__get(this.swigCPtr, this);
    }

    public float getMax_face_incomplete_prob() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_incomplete_prob_get(this.swigCPtr, this);
    }

    public float getMax_face_occlusion_prob() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_occlusion_prob_get(this.swigCPtr, this);
    }

    public int getMax_face_pitch_abs_() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_pitch_abs__get(this.swigCPtr, this);
    }

    public float getMax_face_proportion_() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_proportion__get(this.swigCPtr, this);
    }

    public int getMax_face_roll_abs_() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_roll_abs__get(this.swigCPtr, this);
    }

    public int getMax_face_yaw_abs_() {
        return ILAMaterialSDKJNI.FaceFilter_max_face_yaw_abs__get(this.swigCPtr, this);
    }

    public float getMin_face_proportion_() {
        return ILAMaterialSDKJNI.FaceFilter_min_face_proportion__get(this.swigCPtr, this);
    }

    public float getMin_real_face_prob() {
        return ILAMaterialSDKJNI.FaceFilter_min_real_face_prob_get(this.swigCPtr, this);
    }

    public FaceFilter() {
        this(ILAMaterialSDKJNI.new_FaceFilter(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FaceFilter(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(FaceFilter faceFilter) {
        if (faceFilter == null) {
            return 0L;
        }
        return faceFilter.swigCPtr;
    }

    public void setMax_face_in_per_asset_(int i) {
        ILAMaterialSDKJNI.FaceFilter_max_face_in_per_asset__set(this.swigCPtr, this, i);
    }

    public void setMax_face_incomplete_prob(float f) {
        ILAMaterialSDKJNI.FaceFilter_max_face_incomplete_prob_set(this.swigCPtr, this, f);
    }

    public void setMax_face_occlusion_prob(float f) {
        ILAMaterialSDKJNI.FaceFilter_max_face_occlusion_prob_set(this.swigCPtr, this, f);
    }

    public void setMax_face_pitch_abs_(int i) {
        ILAMaterialSDKJNI.FaceFilter_max_face_pitch_abs__set(this.swigCPtr, this, i);
    }

    public void setMax_face_proportion_(float f) {
        ILAMaterialSDKJNI.FaceFilter_max_face_proportion__set(this.swigCPtr, this, f);
    }

    public void setMax_face_roll_abs_(int i) {
        ILAMaterialSDKJNI.FaceFilter_max_face_roll_abs__set(this.swigCPtr, this, i);
    }

    public void setMax_face_yaw_abs_(int i) {
        ILAMaterialSDKJNI.FaceFilter_max_face_yaw_abs__set(this.swigCPtr, this, i);
    }

    public void setMin_face_proportion_(float f) {
        ILAMaterialSDKJNI.FaceFilter_min_face_proportion__set(this.swigCPtr, this, f);
    }

    public void setMin_real_face_prob(float f) {
        ILAMaterialSDKJNI.FaceFilter_min_real_face_prob_set(this.swigCPtr, this, f);
    }

    public FaceFilter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
