package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ScanFinishDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ScanFinishDelegate() {
        this(ILAMaterialSDKJNI.new_ScanFinishDelegate(), true);
        ILAMaterialSDKJNI.ScanFinishDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ScanFinishDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ScanFinishDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ScanFinishDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ScanFinishDelegate scanFinishDelegate) {
        if (scanFinishDelegate == null) {
            return 0L;
        }
        return scanFinishDelegate.swigCPtr;
    }

    public ScanFinishDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Finish(int i, StringVector stringVector, StringIntMap stringIntMap) {
        if (getClass() == ScanFinishDelegate.class) {
            ILAMaterialSDKJNI.ScanFinishDelegate_Finish(this.swigCPtr, this, i, StringVector.getCPtr(stringVector), stringVector, StringIntMap.getCPtr(stringIntMap), stringIntMap);
        } else {
            ILAMaterialSDKJNI.ScanFinishDelegate_FinishSwigExplicitScanFinishDelegate(this.swigCPtr, this, i, StringVector.getCPtr(stringVector), stringVector, StringIntMap.getCPtr(stringIntMap), stringIntMap);
        }
    }
}
