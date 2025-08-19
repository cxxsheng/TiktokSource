package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class LatLong {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id_() {
        return ILASDKDouyinJNI.LatLong_asset_id__get(this.swigCPtr, this);
    }

    public double getLatitude_() {
        return ILASDKDouyinJNI.LatLong_latitude__get(this.swigCPtr, this);
    }

    public double getLongitude_() {
        return ILASDKDouyinJNI.LatLong_longitude__get(this.swigCPtr, this);
    }

    public LatLong() {
        this(ILASDKDouyinJNI.new_LatLong(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_LatLong(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(LatLong latLong) {
        if (latLong == null) {
            return 0L;
        }
        return latLong.swigCPtr;
    }

    public void setAsset_id_(String str) {
        ILASDKDouyinJNI.LatLong_asset_id__set(this.swigCPtr, this, str);
    }

    public void setLatitude_(double d) {
        ILASDKDouyinJNI.LatLong_latitude__set(this.swigCPtr, this, d);
    }

    public void setLongitude_(double d) {
        ILASDKDouyinJNI.LatLong_longitude__set(this.swigCPtr, this, d);
    }

    public LatLong(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
