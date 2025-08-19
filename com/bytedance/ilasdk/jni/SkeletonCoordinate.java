package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SkeletonCoordinate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getX() {
        return ILAMaterialSDKJNI.SkeletonCoordinate_x_get(this.swigCPtr, this);
    }

    public float getY() {
        return ILAMaterialSDKJNI.SkeletonCoordinate_y_get(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_SkeletonCoordinate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(SkeletonCoordinate skeletonCoordinate) {
        if (skeletonCoordinate == null) {
            return 0L;
        }
        return skeletonCoordinate.swigCPtr;
    }

    public void setX(float f) {
        ILAMaterialSDKJNI.SkeletonCoordinate_x_set(this.swigCPtr, this, f);
    }

    public void setY(float f) {
        ILAMaterialSDKJNI.SkeletonCoordinate_y_set(this.swigCPtr, this, f);
    }

    public static long swigRelease(SkeletonCoordinate skeletonCoordinate) {
        if (skeletonCoordinate != null) {
            if (skeletonCoordinate.swigCMemOwn) {
                long j = skeletonCoordinate.swigCPtr;
                skeletonCoordinate.swigCMemOwn = false;
                skeletonCoordinate.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public SkeletonCoordinate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public SkeletonCoordinate(float f, float f2) {
        this(ILAMaterialSDKJNI.new_SkeletonCoordinate(f, f2), true);
    }
}
