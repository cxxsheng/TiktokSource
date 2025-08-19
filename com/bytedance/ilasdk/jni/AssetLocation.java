package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class AssetLocation {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id_() {
        return ILAMaterialSDKJNI.AssetLocation_asset_id__get(this.swigCPtr, this);
    }

    public double getLatitude_() {
        return ILAMaterialSDKJNI.AssetLocation_latitude__get(this.swigCPtr, this);
    }

    public double getLongitude_() {
        return ILAMaterialSDKJNI.AssetLocation_longitude__get(this.swigCPtr, this);
    }

    public int getStatus_() {
        return ILAMaterialSDKJNI.AssetLocation_status__get(this.swigCPtr, this);
    }

    public AssetLocation() {
        this(ILAMaterialSDKJNI.new_AssetLocation(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_AssetLocation(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public LocationItem getAoi() {
        long jAssetLocation_aoi_get = ILAMaterialSDKJNI.AssetLocation_aoi_get(this.swigCPtr, this);
        if (jAssetLocation_aoi_get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_aoi_get, true);
    }

    public LocationItem getCity_() {
        long jAssetLocation_city__get = ILAMaterialSDKJNI.AssetLocation_city__get(this.swigCPtr, this);
        if (jAssetLocation_city__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_city__get, true);
    }

    public LocationItem getContinent_() {
        long jAssetLocation_continent__get = ILAMaterialSDKJNI.AssetLocation_continent__get(this.swigCPtr, this);
        if (jAssetLocation_continent__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_continent__get, true);
    }

    public LocationItem getCountry_() {
        long jAssetLocation_country__get = ILAMaterialSDKJNI.AssetLocation_country__get(this.swigCPtr, this);
        if (jAssetLocation_country__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_country__get, true);
    }

    public LocationItem getDistrict_() {
        long jAssetLocation_district__get = ILAMaterialSDKJNI.AssetLocation_district__get(this.swigCPtr, this);
        if (jAssetLocation_district__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_district__get, true);
    }

    public LocationItem getSubdivision_() {
        long jAssetLocation_subdivision__get = ILAMaterialSDKJNI.AssetLocation_subdivision__get(this.swigCPtr, this);
        if (jAssetLocation_subdivision__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_subdivision__get, true);
    }

    public LocationItem getTown_() {
        long jAssetLocation_town__get = ILAMaterialSDKJNI.AssetLocation_town__get(this.swigCPtr, this);
        if (jAssetLocation_town__get == 0) {
            return null;
        }
        return new LocationItem(jAssetLocation_town__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(AssetLocation assetLocation) {
        if (assetLocation == null) {
            return 0L;
        }
        return assetLocation.swigCPtr;
    }

    public void setAsset_id_(String str) {
        ILAMaterialSDKJNI.AssetLocation_asset_id__set(this.swigCPtr, this, str);
    }

    public void setLatitude_(double d) {
        ILAMaterialSDKJNI.AssetLocation_latitude__set(this.swigCPtr, this, d);
    }

    public void setLongitude_(double d) {
        ILAMaterialSDKJNI.AssetLocation_longitude__set(this.swigCPtr, this, d);
    }

    public void setStatus_(int i) {
        ILAMaterialSDKJNI.AssetLocation_status__set(this.swigCPtr, this, i);
    }

    public void setAoi(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_aoi_set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setCity_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_city__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setContinent_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_continent__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setCountry_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_country__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setDistrict_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_district__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setSubdivision_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_subdivision__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public void setTown_(LocationItem locationItem) {
        ILAMaterialSDKJNI.AssetLocation_town__set(this.swigCPtr, this, LocationItem.getCPtr(locationItem), locationItem);
    }

    public AssetLocation(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
