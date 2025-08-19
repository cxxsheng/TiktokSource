package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ClearImageRecCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ClearImageRecCallback() {
        this(SmartScanJNI.new_ClearImageRecCallback(), true);
        SmartScanJNI.ClearImageRecCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.ClearImageRecCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.ClearImageRecCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ClearImageRecCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ClearImageRecCallback clearImageRecCallback) {
        if (clearImageRecCallback == null) {
            return 0L;
        }
        return clearImageRecCallback.swigCPtr;
    }

    public void onSuccess(ImageGradingResult imageGradingResult) {
        SmartScanJNI.ClearImageRecCallback_onSuccess(this.swigCPtr, this, ImageGradingResult.getCPtr(imageGradingResult), imageGradingResult);
    }

    public ClearImageRecCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFail(float f, String str) {
        SmartScanJNI.ClearImageRecCallback_onFail(this.swigCPtr, this, f, str);
    }
}
