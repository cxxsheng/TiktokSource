package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ReadAssetLatLngDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public ReadAssetLatLngDelegate() {
        this(ILASDKDouyinJNI.new_ReadAssetLatLngDelegate(), true);
        ILASDKDouyinJNI.ReadAssetLatLngDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.ReadAssetLatLngDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.ReadAssetLatLngDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_ReadAssetLatLngDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(ReadAssetLatLngDelegate readAssetLatLngDelegate) {
        if (readAssetLatLngDelegate == null) {
            return 0L;
        }
        return readAssetLatLngDelegate.swigCPtr;
    }

    public ReadAssetLatLngDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int UpdateLatLng(PermissionState permissionState, Asset asset) {
        if (getClass() == ReadAssetLatLngDelegate.class) {
            return ILASDKDouyinJNI.ReadAssetLatLngDelegate_UpdateLatLng(this.swigCPtr, this, permissionState.swigValue(), Asset.getCPtr(asset), asset);
        }
        return ILASDKDouyinJNI.ReadAssetLatLngDelegate_UpdateLatLngSwigExplicitReadAssetLatLngDelegate(this.swigCPtr, this, permissionState.swigValue(), Asset.getCPtr(asset), asset);
    }
}
