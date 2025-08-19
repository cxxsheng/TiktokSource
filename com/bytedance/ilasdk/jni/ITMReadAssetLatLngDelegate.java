package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class ITMReadAssetLatLngDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public ITMReadAssetLatLngDelegate() {
        this(ILAMaterialSDKJNI.new_ITMReadAssetLatLngDelegate(), true);
        ILAMaterialSDKJNI.ITMReadAssetLatLngDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        ILAMaterialSDKJNI.ITMReadAssetLatLngDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        ILAMaterialSDKJNI.ITMReadAssetLatLngDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_ITMReadAssetLatLngDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public static long getCPtr(ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate) {
        if (iTMReadAssetLatLngDelegate == null) {
            return 0L;
        }
        return iTMReadAssetLatLngDelegate.swigCPtr;
    }

    public static long swigRelease(ITMReadAssetLatLngDelegate iTMReadAssetLatLngDelegate) {
        if (iTMReadAssetLatLngDelegate != null) {
            if (iTMReadAssetLatLngDelegate.swigCMemOwn) {
                long j = iTMReadAssetLatLngDelegate.swigCPtr;
                iTMReadAssetLatLngDelegate.swigCMemOwn = false;
                iTMReadAssetLatLngDelegate.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public ITMReadAssetLatLngDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int UpdateLatLng(PermissionState permissionState, Asset asset) {
        if (getClass() == ITMReadAssetLatLngDelegate.class) {
            return ILAMaterialSDKJNI.ITMReadAssetLatLngDelegate_UpdateLatLng(this.swigCPtr, this, permissionState.swigValue(), Asset.getCPtr(asset), asset);
        }
        return ILAMaterialSDKJNI.ITMReadAssetLatLngDelegate_UpdateLatLngSwigExplicitITMReadAssetLatLngDelegate(this.swigCPtr, this, permissionState.swigValue(), Asset.getCPtr(asset), asset);
    }
}
