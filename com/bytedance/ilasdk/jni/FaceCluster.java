package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class FaceCluster {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getId_() {
        return ILAMaterialSDKJNI.FaceCluster_id__get(this.swigCPtr, this);
    }

    public String getName_() {
        return ILAMaterialSDKJNI.FaceCluster_name__get(this.swigCPtr, this);
    }

    public FaceCluster() {
        this(ILAMaterialSDKJNI.new_FaceCluster(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FaceCluster(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public FaceVector getAsset_infos_() {
        long jFaceCluster_asset_infos__get = ILAMaterialSDKJNI.FaceCluster_asset_infos__get(this.swigCPtr, this);
        if (jFaceCluster_asset_infos__get == 0) {
            return null;
        }
        return new FaceVector(jFaceCluster_asset_infos__get, false);
    }

    public Face getCover_face_() {
        long jFaceCluster_cover_face__get = ILAMaterialSDKJNI.FaceCluster_cover_face__get(this.swigCPtr, this);
        if (jFaceCluster_cover_face__get == 0) {
            return null;
        }
        return new Face(jFaceCluster_cover_face__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(FaceCluster faceCluster) {
        if (faceCluster == null) {
            return 0L;
        }
        return faceCluster.swigCPtr;
    }

    public void setId_(int i) {
        ILAMaterialSDKJNI.FaceCluster_id__set(this.swigCPtr, this, i);
    }

    public void setName_(String str) {
        ILAMaterialSDKJNI.FaceCluster_name__set(this.swigCPtr, this, str);
    }

    public void setAsset_infos_(FaceVector faceVector) {
        ILAMaterialSDKJNI.FaceCluster_asset_infos__set(this.swigCPtr, this, FaceVector.getCPtr(faceVector), faceVector);
    }

    public void setCover_face_(Face face) {
        ILAMaterialSDKJNI.FaceCluster_cover_face__set(this.swigCPtr, this, Face.getCPtr(face), face);
    }

    public FaceCluster(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
