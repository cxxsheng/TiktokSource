package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ImageBufferProducer {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ImageBufferProducer() {
        this(SmartScanJNI.new_ImageBufferProducer(), true);
        SmartScanJNI.ImageBufferProducer_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.ImageBufferProducer_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.ImageBufferProducer_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ImageBufferProducer(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ImageBufferProducer imageBufferProducer) {
        if (imageBufferProducer == null) {
            return 0L;
        }
        return imageBufferProducer.swigCPtr;
    }

    public void obtainImageBuffer(ImageBufferCallback imageBufferCallback) {
        SmartScanJNI.ImageBufferProducer_obtainImageBuffer(this.swigCPtr, this, ImageBufferCallback.getCPtr(imageBufferCallback), imageBufferCallback);
    }

    public ImageBufferProducer(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
