package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ABSettingDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ABSettingDelegate() {
        this(ILAMaterialSDKJNI.new_ABSettingDelegate(), true);
        ILAMaterialSDKJNI.ABSettingDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILAMaterialSDKJNI.ABSettingDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILAMaterialSDKJNI.ABSettingDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ABSettingDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ABSettingDelegate aBSettingDelegate) {
        if (aBSettingDelegate == null) {
            return 0L;
        }
        return aBSettingDelegate.swigCPtr;
    }

    public void GetSetting(ValueWrapper valueWrapper) {
        if (getClass() == ABSettingDelegate.class) {
            ILAMaterialSDKJNI.ABSettingDelegate_GetSetting(this.swigCPtr, this, ValueWrapper.getCPtr(valueWrapper), valueWrapper);
        } else {
            ILAMaterialSDKJNI.ABSettingDelegate_GetSettingSwigExplicitABSettingDelegate(this.swigCPtr, this, ValueWrapper.getCPtr(valueWrapper), valueWrapper);
        }
    }

    public ABSettingDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
