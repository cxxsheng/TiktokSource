package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ObjectRecCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ObjectRecCallback() {
        this(SmartScanJNI.new_ObjectRecCallback(), true);
        SmartScanJNI.ObjectRecCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.ObjectRecCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.ObjectRecCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ObjectRecCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ObjectRecCallback objectRecCallback) {
        if (objectRecCallback == null) {
            return 0L;
        }
        return objectRecCallback.swigCPtr;
    }

    public void onFail(String str) {
        SmartScanJNI.ObjectRecCallback_onFail(this.swigCPtr, this, str);
    }

    public void onSuccess(ImageRecognitionResult imageRecognitionResult) {
        SmartScanJNI.ObjectRecCallback_onSuccess(this.swigCPtr, this, ImageRecognitionResult.getCPtr(imageRecognitionResult), imageRecognitionResult);
    }

    public ObjectRecCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
