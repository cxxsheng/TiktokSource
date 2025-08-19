package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes49.dex */
public class ImageBufferCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageBufferCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageBufferCallback imageBufferCallback) {
        if (imageBufferCallback == null) {
            return 0L;
        }
        return imageBufferCallback.swigCPtr;
    }

    public void onComplete(ImageBuffer imageBuffer) {
        SmartScanJNI.ImageBufferCallback_onComplete(this.swigCPtr, this, ImageBuffer.getCPtr(imageBuffer), imageBuffer);
    }

    public ImageBufferCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
