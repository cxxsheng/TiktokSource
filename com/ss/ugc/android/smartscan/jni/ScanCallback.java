package com.ss.ugc.android.smartscan.jni;

/* loaded from: classes50.dex */
public class ScanCallback {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ScanCallback() {
        this(SmartScanJNI.new_ScanCallback(), true);
        SmartScanJNI.ScanCallback_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        SmartScanJNI.ScanCallback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        SmartScanJNI.ScanCallback_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_ScanCallback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanCallback scanCallback) {
        if (scanCallback == null) {
            return 0L;
        }
        return scanCallback.swigCPtr;
    }

    public ScanCallback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void onFailed(int i, String str) {
        SmartScanJNI.ScanCallback_onFailed(this.swigCPtr, this, i, str);
    }

    public void onSuccess(int i, ScanResult scanResult) {
        SmartScanJNI.ScanCallback_onSuccess(this.swigCPtr, this, i, ScanResult.getCPtr(scanResult), scanResult);
    }
}
