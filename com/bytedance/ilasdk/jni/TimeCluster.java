package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class TimeCluster {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getName_() {
        return ILAMaterialSDKJNI.TimeCluster_name__get(this.swigCPtr, this);
    }

    public TimeClusterType getTime_cluster_type_() {
        return TimeClusterType.swigToEnum(ILAMaterialSDKJNI.TimeCluster_time_cluster_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TimeCluster(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringVector getAsset_ids_() {
        long jTimeCluster_asset_ids__get = ILAMaterialSDKJNI.TimeCluster_asset_ids__get(this.swigCPtr, this);
        if (jTimeCluster_asset_ids__get == 0) {
            return null;
        }
        return new StringVector(jTimeCluster_asset_ids__get, false);
    }

    public Asset getCover_asset_() {
        long jTimeCluster_cover_asset__get = ILAMaterialSDKJNI.TimeCluster_cover_asset__get(this.swigCPtr, this);
        if (jTimeCluster_cover_asset__get == 0) {
            return null;
        }
        return new Asset(jTimeCluster_cover_asset__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TimeCluster timeCluster) {
        if (timeCluster == null) {
            return 0L;
        }
        return timeCluster.swigCPtr;
    }

    public void setName_(String str) {
        ILAMaterialSDKJNI.TimeCluster_name__set(this.swigCPtr, this, str);
    }

    public void setAsset_ids_(StringVector stringVector) {
        ILAMaterialSDKJNI.TimeCluster_asset_ids__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setCover_asset_(Asset asset) {
        ILAMaterialSDKJNI.TimeCluster_cover_asset__set(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    public void setTime_cluster_type_(TimeClusterType timeClusterType) {
        ILAMaterialSDKJNI.TimeCluster_time_cluster_type__set(this.swigCPtr, this, timeClusterType.swigValue());
    }

    public TimeCluster(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public TimeCluster(String str, Asset asset, TimeClusterType timeClusterType) {
        this(ILAMaterialSDKJNI.new_TimeCluster(str, Asset.getCPtr(asset), asset, timeClusterType.swigValue()), true);
    }
}
