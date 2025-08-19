package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Face {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float GetProportion() {
        return ILAMaterialSDKJNI.Face_GetProportion(this.swigCPtr, this);
    }

    public boolean IsMale() {
        return ILAMaterialSDKJNI.Face_IsMale(this.swigCPtr, this);
    }

    public float getAge_() {
        return ILAMaterialSDKJNI.Face_age__get(this.swigCPtr, this);
    }

    public String getAsset_id_() {
        return ILAMaterialSDKJNI.Face_asset_id__get(this.swigCPtr, this);
    }

    public float getAttractive_() {
        return ILAMaterialSDKJNI.Face_attractive__get(this.swigCPtr, this);
    }

    public float getBottom_() {
        return ILAMaterialSDKJNI.Face_bottom__get(this.swigCPtr, this);
    }

    public float getBoy_prob_() {
        return ILAMaterialSDKJNI.Face_boy_prob__get(this.swigCPtr, this);
    }

    public float getEye_dist_() {
        return ILAMaterialSDKJNI.Face_eye_dist__get(this.swigCPtr, this);
    }

    public long getFace_id_() {
        return ILAMaterialSDKJNI.Face_face_id__get(this.swigCPtr, this);
    }

    public float getFace_incomplete_prob_() {
        return ILAMaterialSDKJNI.Face_face_incomplete_prob__get(this.swigCPtr, this);
    }

    public float getFace_occlusion_prob_() {
        return ILAMaterialSDKJNI.Face_face_occlusion_prob__get(this.swigCPtr, this);
    }

    public long getFrame_() {
        return ILAMaterialSDKJNI.Face_frame__get(this.swigCPtr, this);
    }

    public float getHappy_score_() {
        return ILAMaterialSDKJNI.Face_happy_score__get(this.swigCPtr, this);
    }

    public float getLeft_() {
        return ILAMaterialSDKJNI.Face_left__get(this.swigCPtr, this);
    }

    public float getPitch_() {
        return ILAMaterialSDKJNI.Face_pitch__get(this.swigCPtr, this);
    }

    public float getQuality_() {
        return ILAMaterialSDKJNI.Face_quality__get(this.swigCPtr, this);
    }

    public float getReal_face_prob_() {
        return ILAMaterialSDKJNI.Face_real_face_prob__get(this.swigCPtr, this);
    }

    public float getRight_() {
        return ILAMaterialSDKJNI.Face_right__get(this.swigCPtr, this);
    }

    public float getRoll_() {
        return ILAMaterialSDKJNI.Face_roll__get(this.swigCPtr, this);
    }

    public float getScore_() {
        return ILAMaterialSDKJNI.Face_score__get(this.swigCPtr, this);
    }

    public float getTop_() {
        return ILAMaterialSDKJNI.Face_top__get(this.swigCPtr, this);
    }

    public float getYaw_() {
        return ILAMaterialSDKJNI.Face_yaw__get(this.swigCPtr, this);
    }

    public Face() {
        this(ILAMaterialSDKJNI.new_Face(), true);
    }

    public FaceRect GetFaceRect() {
        return new FaceRect(ILAMaterialSDKJNI.Face_GetFaceRect(this.swigCPtr, this), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_Face(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public FloatVector getFeatures_() {
        long jFace_features__get = ILAMaterialSDKJNI.Face_features__get(this.swigCPtr, this);
        if (jFace_features__get == 0) {
            return null;
        }
        return new FloatVector(jFace_features__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Face face) {
        if (face == null) {
            return 0L;
        }
        return face.swigCPtr;
    }

    public void setAge_(float f) {
        ILAMaterialSDKJNI.Face_age__set(this.swigCPtr, this, f);
    }

    public void setAsset_id_(String str) {
        ILAMaterialSDKJNI.Face_asset_id__set(this.swigCPtr, this, str);
    }

    public void setAttractive_(float f) {
        ILAMaterialSDKJNI.Face_attractive__set(this.swigCPtr, this, f);
    }

    public void setBottom_(float f) {
        ILAMaterialSDKJNI.Face_bottom__set(this.swigCPtr, this, f);
    }

    public void setBoy_prob_(float f) {
        ILAMaterialSDKJNI.Face_boy_prob__set(this.swigCPtr, this, f);
    }

    public void setEye_dist_(float f) {
        ILAMaterialSDKJNI.Face_eye_dist__set(this.swigCPtr, this, f);
    }

    public void setFace_id_(long j) {
        ILAMaterialSDKJNI.Face_face_id__set(this.swigCPtr, this, j);
    }

    public void setFace_incomplete_prob_(float f) {
        ILAMaterialSDKJNI.Face_face_incomplete_prob__set(this.swigCPtr, this, f);
    }

    public void setFace_occlusion_prob_(float f) {
        ILAMaterialSDKJNI.Face_face_occlusion_prob__set(this.swigCPtr, this, f);
    }

    public void setFrame_(long j) {
        ILAMaterialSDKJNI.Face_frame__set(this.swigCPtr, this, j);
    }

    public void setHappy_score_(float f) {
        ILAMaterialSDKJNI.Face_happy_score__set(this.swigCPtr, this, f);
    }

    public void setLeft_(float f) {
        ILAMaterialSDKJNI.Face_left__set(this.swigCPtr, this, f);
    }

    public void setPitch_(float f) {
        ILAMaterialSDKJNI.Face_pitch__set(this.swigCPtr, this, f);
    }

    public void setQuality_(float f) {
        ILAMaterialSDKJNI.Face_quality__set(this.swigCPtr, this, f);
    }

    public void setReal_face_prob_(float f) {
        ILAMaterialSDKJNI.Face_real_face_prob__set(this.swigCPtr, this, f);
    }

    public void setRight_(float f) {
        ILAMaterialSDKJNI.Face_right__set(this.swigCPtr, this, f);
    }

    public void setRoll_(float f) {
        ILAMaterialSDKJNI.Face_roll__set(this.swigCPtr, this, f);
    }

    public void setScore_(float f) {
        ILAMaterialSDKJNI.Face_score__set(this.swigCPtr, this, f);
    }

    public void setTop_(float f) {
        ILAMaterialSDKJNI.Face_top__set(this.swigCPtr, this, f);
    }

    public void setYaw_(float f) {
        ILAMaterialSDKJNI.Face_yaw__set(this.swigCPtr, this, f);
    }

    public void setFeatures_(FloatVector floatVector) {
        ILAMaterialSDKJNI.Face_features__set(this.swigCPtr, this, FloatVector.getCPtr(floatVector), floatVector);
    }

    public Face(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
