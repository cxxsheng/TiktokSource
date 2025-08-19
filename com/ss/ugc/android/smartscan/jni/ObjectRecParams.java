package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes49.dex */
public class ObjectRecParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public ObjectRecParams() {
        this(SmartScanJNI.new_ObjectRecParams(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ObjectRecParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public ImageBuffer getImageBuffer() {
        long jObjectRecParams_imageBuffer_get = SmartScanJNI.ObjectRecParams_imageBuffer_get(this.swigCPtr, this);
        if (jObjectRecParams_imageBuffer_get == 0) {
            return null;
        }
        return new ImageBuffer(jObjectRecParams_imageBuffer_get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ObjectRecParams objectRecParams) {
        if (objectRecParams == null) {
            return 0L;
        }
        return objectRecParams.swigCPtr;
    }

    public void setImageBuffer(ImageBuffer imageBuffer) {
        SmartScanJNI.ObjectRecParams_imageBuffer_set(this.swigCPtr, this, ImageBuffer.getCPtr(imageBuffer), imageBuffer);
    }

    public ObjectRecParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
