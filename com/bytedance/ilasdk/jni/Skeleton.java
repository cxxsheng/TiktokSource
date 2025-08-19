package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Skeleton {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id() {
        return ILAMaterialSDKJNI.Skeleton_asset_id_get(this.swigCPtr, this);
    }

    public float getBottom() {
        return ILAMaterialSDKJNI.Skeleton_bottom_get(this.swigCPtr, this);
    }

    public long getFrame() {
        return ILAMaterialSDKJNI.Skeleton_frame_get(this.swigCPtr, this);
    }

    public float getLeft() {
        return ILAMaterialSDKJNI.Skeleton_left_get(this.swigCPtr, this);
    }

    public float getRight() {
        return ILAMaterialSDKJNI.Skeleton_right_get(this.swigCPtr, this);
    }

    public long getSkeleton_id() {
        return ILAMaterialSDKJNI.Skeleton_skeleton_id_get(this.swigCPtr, this);
    }

    public float getTop() {
        return ILAMaterialSDKJNI.Skeleton_top_get(this.swigCPtr, this);
    }

    public Skeleton() {
        this(ILAMaterialSDKJNI.new_Skeleton(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_Skeleton(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public BoolVector getPoints_detected() {
        long jSkeleton_points_detected_get = ILAMaterialSDKJNI.Skeleton_points_detected_get(this.swigCPtr, this);
        if (jSkeleton_points_detected_get == 0) {
            return null;
        }
        return new BoolVector(jSkeleton_points_detected_get, false);
    }

    public FloatVector getPoints_score() {
        long jSkeleton_points_score_get = ILAMaterialSDKJNI.Skeleton_points_score_get(this.swigCPtr, this);
        if (jSkeleton_points_score_get == 0) {
            return null;
        }
        return new FloatVector(jSkeleton_points_score_get, false);
    }

    public SkeletonCoordinateVector getPoints_xy() {
        long jSkeleton_points_xy_get = ILAMaterialSDKJNI.Skeleton_points_xy_get(this.swigCPtr, this);
        if (jSkeleton_points_xy_get == 0) {
            return null;
        }
        return new SkeletonCoordinateVector(jSkeleton_points_xy_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Skeleton skeleton) {
        if (skeleton == null) {
            return 0L;
        }
        return skeleton.swigCPtr;
    }

    public void setAsset_id(String str) {
        ILAMaterialSDKJNI.Skeleton_asset_id_set(this.swigCPtr, this, str);
    }

    public void setBottom(float f) {
        ILAMaterialSDKJNI.Skeleton_bottom_set(this.swigCPtr, this, f);
    }

    public void setFrame(long j) {
        ILAMaterialSDKJNI.Skeleton_frame_set(this.swigCPtr, this, j);
    }

    public void setLeft(float f) {
        ILAMaterialSDKJNI.Skeleton_left_set(this.swigCPtr, this, f);
    }

    public void setRight(float f) {
        ILAMaterialSDKJNI.Skeleton_right_set(this.swigCPtr, this, f);
    }

    public void setSkeleton_id(long j) {
        ILAMaterialSDKJNI.Skeleton_skeleton_id_set(this.swigCPtr, this, j);
    }

    public void setTop(float f) {
        ILAMaterialSDKJNI.Skeleton_top_set(this.swigCPtr, this, f);
    }

    public void setPoints_detected(BoolVector boolVector) {
        ILAMaterialSDKJNI.Skeleton_points_detected_set(this.swigCPtr, this, BoolVector.getCPtr(boolVector), boolVector);
    }

    public void setPoints_score(FloatVector floatVector) {
        ILAMaterialSDKJNI.Skeleton_points_score_set(this.swigCPtr, this, FloatVector.getCPtr(floatVector), floatVector);
    }

    public void setPoints_xy(SkeletonCoordinateVector skeletonCoordinateVector) {
        ILAMaterialSDKJNI.Skeleton_points_xy_set(this.swigCPtr, this, SkeletonCoordinateVector.getCPtr(skeletonCoordinateVector), skeletonCoordinateVector);
    }

    public Skeleton(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
