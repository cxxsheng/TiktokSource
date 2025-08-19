package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class CommonCallbackDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public CommonCallbackDelegate() {
        this(ILAMaterialSDKJNI.new_CommonCallbackDelegate(), true);
        ILAMaterialSDKJNI.CommonCallbackDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.CommonCallbackDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.CommonCallbackDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_CommonCallbackDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(CommonCallbackDelegate commonCallbackDelegate) {
        if (commonCallbackDelegate == null) {
            return 0L;
        }
        return commonCallbackDelegate.swigCPtr;
    }

    public void Callback(int i) {
        if (getClass() == CommonCallbackDelegate.class) {
            ILAMaterialSDKJNI.CommonCallbackDelegate_Callback(this.swigCPtr, this, i);
        } else {
            ILAMaterialSDKJNI.CommonCallbackDelegate_CallbackSwigExplicitCommonCallbackDelegate(this.swigCPtr, this, i);
        }
    }

    public CommonCallbackDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
