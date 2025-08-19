package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class TeaDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public TeaDelegate() {
        this(ILAMaterialSDKJNI.new_TeaDelegate(), true);
        ILAMaterialSDKJNI.TeaDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.TeaDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.TeaDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TeaDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TeaDelegate teaDelegate) {
        if (teaDelegate == null) {
            return 0L;
        }
        return teaDelegate.swigCPtr;
    }

    public TeaDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public void TeaEvent(String str, ValudeWrapperVector valudeWrapperVector) {
        ILAMaterialSDKJNI.TeaDelegate_TeaEvent(this.swigCPtr, this, str, ValudeWrapperVector.getCPtr(valudeWrapperVector), valudeWrapperVector);
    }
}
