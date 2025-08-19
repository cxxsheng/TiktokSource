package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AssetSourceType {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getFrom_app() {
        return ILASDKDouyinJNI.AssetSourceType_from_app_get(this.swigCPtr, this);
    }

    public boolean getIs_favorite() {
        return ILASDKDouyinJNI.AssetSourceType_is_favorite_get(this.swigCPtr, this);
    }

    public AssetSourceType() {
        this(ILASDKDouyinJNI.new_AssetSourceType(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_AssetSourceType(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AssetSourceType assetSourceType) {
        if (assetSourceType == null) {
            return 0L;
        }
        return assetSourceType.swigCPtr;
    }

    public void setFrom_app(String str) {
        ILASDKDouyinJNI.AssetSourceType_from_app_set(this.swigCPtr, this, str);
    }

    public void setIs_favorite(boolean z) {
        ILASDKDouyinJNI.AssetSourceType_is_favorite_set(this.swigCPtr, this, z);
    }

    public AssetSourceType(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
