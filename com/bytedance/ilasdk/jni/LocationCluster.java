package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class LocationCluster {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getName_() {
        return ILAMaterialSDKJNI.LocationCluster_name__get(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_LocationCluster(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringVector getAsset_ids_() {
        long jLocationCluster_asset_ids__get = ILAMaterialSDKJNI.LocationCluster_asset_ids__get(this.swigCPtr, this);
        if (jLocationCluster_asset_ids__get == 0) {
            return null;
        }
        return new StringVector(jLocationCluster_asset_ids__get, false);
    }

    public Asset getCover_asset_() {
        long jLocationCluster_cover_asset__get = ILAMaterialSDKJNI.LocationCluster_cover_asset__get(this.swigCPtr, this);
        if (jLocationCluster_cover_asset__get == 0) {
            return null;
        }
        return new Asset(jLocationCluster_cover_asset__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(LocationCluster locationCluster) {
        if (locationCluster == null) {
            return 0L;
        }
        return locationCluster.swigCPtr;
    }

    public void setName_(String str) {
        ILAMaterialSDKJNI.LocationCluster_name__set(this.swigCPtr, this, str);
    }

    public void setAsset_ids_(StringVector stringVector) {
        ILAMaterialSDKJNI.LocationCluster_asset_ids__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setCover_asset_(Asset asset) {
        ILAMaterialSDKJNI.LocationCluster_cover_asset__set(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    public LocationCluster(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public LocationCluster(String str, String str2) {
        this(ILAMaterialSDKJNI.new_LocationCluster(str, str2), true);
    }
}
