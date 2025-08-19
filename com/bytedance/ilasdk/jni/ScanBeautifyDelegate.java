package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ScanBeautifyDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ScanBeautifyDelegate() {
        this(ILAMaterialSDKJNI.new_ScanBeautifyDelegate(), true);
        ILAMaterialSDKJNI.ScanBeautifyDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ScanBeautifyDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ScanBeautifyDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanBeautifyDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanBeautifyDelegate scanBeautifyDelegate) {
        if (scanBeautifyDelegate == null) {
            return 0L;
        }
        return scanBeautifyDelegate.swigCPtr;
    }

    public ScanBeautifyDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void OneClickFinish(int i, String str, StringIntMap stringIntMap) {
        if (getClass() == ScanBeautifyDelegate.class) {
            ILAMaterialSDKJNI.ScanBeautifyDelegate_OneClickFinish(this.swigCPtr, this, i, str, StringIntMap.getCPtr(stringIntMap), stringIntMap);
        } else {
            ILAMaterialSDKJNI.ScanBeautifyDelegate_OneClickFinishSwigExplicitScanBeautifyDelegate(this.swigCPtr, this, i, str, StringIntMap.getCPtr(stringIntMap), stringIntMap);
        }
    }

    public void OneClickProgress(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        if (getClass() == ScanBeautifyDelegate.class) {
            ILAMaterialSDKJNI.ScanBeautifyDelegate_OneClickProgress(this.swigCPtr, this, i, i2, i3, Asset.getCPtr(asset), asset, ScanResult.getCPtr(scanResult), scanResult, z, z2);
        } else {
            ILAMaterialSDKJNI.ScanBeautifyDelegate_OneClickProgressSwigExplicitScanBeautifyDelegate(this.swigCPtr, this, i, i2, i3, Asset.getCPtr(asset), asset, ScanResult.getCPtr(scanResult), scanResult, z, z2);
        }
    }
}
