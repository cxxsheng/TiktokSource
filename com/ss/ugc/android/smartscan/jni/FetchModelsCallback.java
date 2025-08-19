package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class FetchModelsCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void onFail() {
        SmartScanJNI.FetchModelsCallback_onFail(this.swigCPtr, this);
    }

    public void onSuccess() {
        SmartScanJNI.FetchModelsCallback_onSuccess(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public FetchModelsCallback() {
        this(SmartScanJNI.new_FetchModelsCallback(), true);
        SmartScanJNI.FetchModelsCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.FetchModelsCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.FetchModelsCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_FetchModelsCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(FetchModelsCallback fetchModelsCallback) {
        if (fetchModelsCallback == null) {
            return 0L;
        }
        return fetchModelsCallback.swigCPtr;
    }

    public FetchModelsCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
