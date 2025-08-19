package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ScanProgressDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ScanProgressDelegate() {
        this(ILAMaterialSDKJNI.new_ScanProgressDelegate(), true);
        ILAMaterialSDKJNI.ScanProgressDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ScanProgressDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ScanProgressDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanProgressDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanProgressDelegate scanProgressDelegate) {
        if (scanProgressDelegate == null) {
            return 0L;
        }
        return scanProgressDelegate.swigCPtr;
    }

    public ScanProgressDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Progress(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        if (getClass() == ScanProgressDelegate.class) {
            ILAMaterialSDKJNI.ScanProgressDelegate_Progress(this.swigCPtr, this, i, i2, i3, Asset.getCPtr(asset), asset, ScanResult.getCPtr(scanResult), scanResult, z, z2);
        } else {
            ILAMaterialSDKJNI.ScanProgressDelegate_ProgressSwigExplicitScanProgressDelegate(this.swigCPtr, this, i, i2, i3, Asset.getCPtr(asset), asset, ScanResult.getCPtr(scanResult), scanResult, z, z2);
        }
    }
}
