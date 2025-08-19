package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class FaceRect {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getHeight() {
        return ILAMaterialSDKJNI.FaceRect_height_get(this.swigCPtr, this);
    }

    public float getWidth() {
        return ILAMaterialSDKJNI.FaceRect_width_get(this.swigCPtr, this);
    }

    public float getX() {
        return ILAMaterialSDKJNI.FaceRect_x_get(this.swigCPtr, this);
    }

    public float getY() {
        return ILAMaterialSDKJNI.FaceRect_y_get(this.swigCPtr, this);
    }

    public FaceRect() {
        this(ILAMaterialSDKJNI.new_FaceRect(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_FaceRect(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(FaceRect faceRect) {
        if (faceRect == null) {
            return 0L;
        }
        return faceRect.swigCPtr;
    }

    public void setHeight(float f) {
        ILAMaterialSDKJNI.FaceRect_height_set(this.swigCPtr, this, f);
    }

    public void setWidth(float f) {
        ILAMaterialSDKJNI.FaceRect_width_set(this.swigCPtr, this, f);
    }

    public void setX(float f) {
        ILAMaterialSDKJNI.FaceRect_x_set(this.swigCPtr, this, f);
    }

    public void setY(float f) {
        ILAMaterialSDKJNI.FaceRect_y_set(this.swigCPtr, this, f);
    }

    public static long swigRelease(FaceRect faceRect) {
        if (faceRect != null) {
            if (faceRect.swigCMemOwn) {
                long j = faceRect.swigCPtr;
                faceRect.swigCMemOwn = false;
                faceRect.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public FaceRect(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
