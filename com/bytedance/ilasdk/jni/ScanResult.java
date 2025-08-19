package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ScanResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id_() {
        return ILAMaterialSDKJNI.ScanResult_asset_id__get(this.swigCPtr, this);
    }

    public boolean getBig_leader_() {
        return ILAMaterialSDKJNI.ScanResult_big_leader__get(this.swigCPtr, this);
    }

    public float getFace_score_() {
        return ILAMaterialSDKJNI.ScanResult_face_score__get(this.swigCPtr, this);
    }

    public long getFrame_() {
        return ILAMaterialSDKJNI.ScanResult_frame__get(this.swigCPtr, this);
    }

    public float getMeanless_score_() {
        return ILAMaterialSDKJNI.ScanResult_meanless_score__get(this.swigCPtr, this);
    }

    public boolean getPorn_() {
        return ILAMaterialSDKJNI.ScanResult_porn__get(this.swigCPtr, this);
    }

    public float getPortrait_score_() {
        return ILAMaterialSDKJNI.ScanResult_portrait_score__get(this.swigCPtr, this);
    }

    public float getQuality_score_() {
        return ILAMaterialSDKJNI.ScanResult_quality_score__get(this.swigCPtr, this);
    }

    public float getScore_() {
        return ILAMaterialSDKJNI.ScanResult_score__get(this.swigCPtr, this);
    }

    public float getSharpness_score_() {
        return ILAMaterialSDKJNI.ScanResult_sharpness_score__get(this.swigCPtr, this);
    }

    public float getVida_score_() {
        return ILAMaterialSDKJNI.ScanResult_vida_score__get(this.swigCPtr, this);
    }

    public ScanResult() {
        this(ILAMaterialSDKJNI.new_ScanResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public FloatVector getClip128_30m_normal_() {
        long jScanResult_clip128_30m_normal__get = ILAMaterialSDKJNI.ScanResult_clip128_30m_normal__get(this.swigCPtr, this);
        if (jScanResult_clip128_30m_normal__get == 0) {
            return null;
        }
        return new FloatVector(jScanResult_clip128_30m_normal__get, false);
    }

    public DoubleVector getClip128_normal_() {
        long jScanResult_clip128_normal__get = ILAMaterialSDKJNI.ScanResult_clip128_normal__get(this.swigCPtr, this);
        if (jScanResult_clip128_normal__get == 0) {
            return null;
        }
        return new DoubleVector(jScanResult_clip128_normal__get, false);
    }

    public FaceVector getFaces_() {
        long jScanResult_faces__get = ILAMaterialSDKJNI.ScanResult_faces__get(this.swigCPtr, this);
        if (jScanResult_faces__get == 0) {
            return null;
        }
        return new FaceVector(jScanResult_faces__get, false);
    }

    public ModelTypeSet getModels_scanned_() {
        long jScanResult_models_scanned__get = ILAMaterialSDKJNI.ScanResult_models_scanned__get(this.swigCPtr, this);
        if (jScanResult_models_scanned__get == 0) {
            return null;
        }
        return new ModelTypeSet(jScanResult_models_scanned__get, false);
    }

    public SkeletonVector getSkeletons_() {
        long jScanResult_skeletons__get = ILAMaterialSDKJNI.ScanResult_skeletons__get(this.swigCPtr, this);
        if (jScanResult_skeletons__get == 0) {
            return null;
        }
        return new SkeletonVector(jScanResult_skeletons__get, false);
    }

    public TagVector getTags_() {
        long jScanResult_tags__get = ILAMaterialSDKJNI.ScanResult_tags__get(this.swigCPtr, this);
        if (jScanResult_tags__get == 0) {
            return null;
        }
        return new TagVector(jScanResult_tags__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanResult scanResult) {
        if (scanResult == null) {
            return 0L;
        }
        return scanResult.swigCPtr;
    }

    public void setAsset_id_(String str) {
        ILAMaterialSDKJNI.ScanResult_asset_id__set(this.swigCPtr, this, str);
    }

    public void setBig_leader_(boolean z) {
        ILAMaterialSDKJNI.ScanResult_big_leader__set(this.swigCPtr, this, z);
    }

    public void setFace_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_face_score__set(this.swigCPtr, this, f);
    }

    public void setFrame_(long j) {
        ILAMaterialSDKJNI.ScanResult_frame__set(this.swigCPtr, this, j);
    }

    public void setMeanless_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_meanless_score__set(this.swigCPtr, this, f);
    }

    public void setPorn_(boolean z) {
        ILAMaterialSDKJNI.ScanResult_porn__set(this.swigCPtr, this, z);
    }

    public void setPortrait_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_portrait_score__set(this.swigCPtr, this, f);
    }

    public void setQuality_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_quality_score__set(this.swigCPtr, this, f);
    }

    public void setScore_(float f) {
        ILAMaterialSDKJNI.ScanResult_score__set(this.swigCPtr, this, f);
    }

    public void setSharpness_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_sharpness_score__set(this.swigCPtr, this, f);
    }

    public void setVida_score_(float f) {
        ILAMaterialSDKJNI.ScanResult_vida_score__set(this.swigCPtr, this, f);
    }

    public void setClip128_30m_normal_(FloatVector floatVector) {
        ILAMaterialSDKJNI.ScanResult_clip128_30m_normal__set(this.swigCPtr, this, FloatVector.getCPtr(floatVector), floatVector);
    }

    public void setClip128_normal_(DoubleVector doubleVector) {
        ILAMaterialSDKJNI.ScanResult_clip128_normal__set(this.swigCPtr, this, DoubleVector.getCPtr(doubleVector), doubleVector);
    }

    public void setFaces_(FaceVector faceVector) {
        ILAMaterialSDKJNI.ScanResult_faces__set(this.swigCPtr, this, FaceVector.getCPtr(faceVector), faceVector);
    }

    public void setModels_scanned_(ModelTypeSet modelTypeSet) {
        ILAMaterialSDKJNI.ScanResult_models_scanned__set(this.swigCPtr, this, ModelTypeSet.getCPtr(modelTypeSet), modelTypeSet);
    }

    public void setSkeletons_(SkeletonVector skeletonVector) {
        ILAMaterialSDKJNI.ScanResult_skeletons__set(this.swigCPtr, this, SkeletonVector.getCPtr(skeletonVector), skeletonVector);
    }

    public void setTags_(TagVector tagVector) {
        ILAMaterialSDKJNI.ScanResult_tags__set(this.swigCPtr, this, TagVector.getCPtr(tagVector), tagVector);
    }

    public ScanResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
