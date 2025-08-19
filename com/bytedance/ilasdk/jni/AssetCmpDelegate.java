package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AssetCmpDelegate {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public AssetCmpDelegate() {
        this(ILASDKDouyinJNI.new_AssetCmpDelegate(), true);
        ILASDKDouyinJNI.AssetCmpDelegate_director_connect(this, this.swigCPtr, true, false);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        ILASDKDouyinJNI.AssetCmpDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        ILASDKDouyinJNI.AssetCmpDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AssetCmpDelegate(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AssetCmpDelegate assetCmpDelegate) {
        if (assetCmpDelegate == null) {
            return 0L;
        }
        return assetCmpDelegate.swigCPtr;
    }

    public AssetCmpDelegate(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public boolean Cmp(AssetTask assetTask, AssetTask assetTask2) {
        return ILASDKDouyinJNI.AssetCmpDelegate_Cmp(this.swigCPtr, this, AssetTask.getCPtr(assetTask), assetTask, AssetTask.getCPtr(assetTask2), assetTask2);
    }
}
