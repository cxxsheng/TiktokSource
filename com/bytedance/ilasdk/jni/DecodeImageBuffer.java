package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class DecodeImageBuffer {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public long getFrame_() {
        return ILAMaterialSDKJNI.DecodeImageBuffer_frame__get(this.swigCPtr, this);
    }

    public int getHeight_() {
        return ILAMaterialSDKJNI.DecodeImageBuffer_height__get(this.swigCPtr, this);
    }

    public int getWidth_() {
        return ILAMaterialSDKJNI.DecodeImageBuffer_width__get(this.swigCPtr, this);
    }

    public void recycle() {
        ILAMaterialSDKJNI.DecodeImageBuffer_recycle(this.swigCPtr, this);
    }

    public DecodeImageBuffer() {
        this(ILAMaterialSDKJNI.new_DecodeImageBuffer(), true);
    }

    public AEFlipMode getFlipMode_() {
        return AEFlipMode.swigToEnum(ILAMaterialSDKJNI.DecodeImageBuffer_flipMode__get(this.swigCPtr, this));
    }

    public AEPixelFormat getFormat_() {
        return AEPixelFormat.swigToEnum(ILAMaterialSDKJNI.DecodeImageBuffer_format__get(this.swigCPtr, this));
    }

    public AERotateMode getRotateMode_() {
        return AERotateMode.swigToEnum(ILAMaterialSDKJNI.DecodeImageBuffer_rotateMode__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_DecodeImageBuffer(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(DecodeImageBuffer decodeImageBuffer) {
        if (decodeImageBuffer == null) {
            return 0L;
        }
        return decodeImageBuffer.swigCPtr;
    }

    public void setData(byte[] bArr) {
        ILAMaterialSDKJNI.DecodeImageBuffer_setData(this.swigCPtr, this, bArr);
    }

    public void setFrame_(long j) {
        ILAMaterialSDKJNI.DecodeImageBuffer_frame__set(this.swigCPtr, this, j);
    }

    public void setHeight_(int i) {
        ILAMaterialSDKJNI.DecodeImageBuffer_height__set(this.swigCPtr, this, i);
    }

    public void setWidth_(int i) {
        ILAMaterialSDKJNI.DecodeImageBuffer_width__set(this.swigCPtr, this, i);
    }

    public void setFlipMode_(AEFlipMode aEFlipMode) {
        ILAMaterialSDKJNI.DecodeImageBuffer_flipMode__set(this.swigCPtr, this, aEFlipMode.swigValue());
    }

    public void setFormat_(AEPixelFormat aEPixelFormat) {
        ILAMaterialSDKJNI.DecodeImageBuffer_format__set(this.swigCPtr, this, aEPixelFormat.swigValue());
    }

    public void setRotateMode_(AERotateMode aERotateMode) {
        ILAMaterialSDKJNI.DecodeImageBuffer_rotateMode__set(this.swigCPtr, this, aERotateMode.swigValue());
    }

    public DecodeImageBuffer(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
