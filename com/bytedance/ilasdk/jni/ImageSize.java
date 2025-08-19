package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ImageSize {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getHeight_() {
        return ILAMaterialSDKJNI.ImageSize_height__get(this.swigCPtr, this);
    }

    public int getWidth_() {
        return ILAMaterialSDKJNI.ImageSize_width__get(this.swigCPtr, this);
    }

    public ImageSize() {
        this(ILAMaterialSDKJNI.new_ImageSize(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ImageSize(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ImageSize imageSize) {
        if (imageSize == null) {
            return 0L;
        }
        return imageSize.swigCPtr;
    }

    public void setHeight_(int i) {
        ILAMaterialSDKJNI.ImageSize_height__set(this.swigCPtr, this, i);
    }

    public void setWidth_(int i) {
        ILAMaterialSDKJNI.ImageSize_width__set(this.swigCPtr, this, i);
    }

    public static long swigRelease(ImageSize imageSize) {
        if (imageSize != null) {
            if (imageSize.swigCMemOwn) {
                long j = imageSize.swigCPtr;
                imageSize.swigCMemOwn = false;
                imageSize.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ImageSize(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
