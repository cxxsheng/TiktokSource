package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class MonitorDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public MonitorDelegate() {
        this(ILAMaterialSDKJNI.new_MonitorDelegate(), true);
        ILAMaterialSDKJNI.MonitorDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.MonitorDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.MonitorDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_MonitorDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(MonitorDelegate monitorDelegate) {
        if (monitorDelegate == null) {
            return 0L;
        }
        return monitorDelegate.swigCPtr;
    }

    public MonitorDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void Monitor(String str, ValudeWrapperVector valudeWrapperVector, ValudeWrapperVector valudeWrapperVector2, ValudeWrapperVector valudeWrapperVector3) {
        ILAMaterialSDKJNI.MonitorDelegate_Monitor(this.swigCPtr, this, str, ValudeWrapperVector.getCPtr(valudeWrapperVector), valudeWrapperVector, ValudeWrapperVector.getCPtr(valudeWrapperVector2), valudeWrapperVector2, ValudeWrapperVector.getCPtr(valudeWrapperVector3), valudeWrapperVector3);
    }
}
