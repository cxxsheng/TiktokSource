package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchCategory {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCategory_name_() {
        return ILASDKDouyinJNI.SearchCategory_category_name__get(this.swigCPtr, this);
    }

    public String getCover_id() {
        return ILASDKDouyinJNI.SearchCategory_cover_id_get(this.swigCPtr, this);
    }

    public SearchCategory() {
        this(ILASDKDouyinJNI.new_SearchCategory(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchCategory(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public AssetVector getAsset_list_() {
        long jSearchCategory_asset_list__get = ILASDKDouyinJNI.SearchCategory_asset_list__get(this.swigCPtr, this);
        if (jSearchCategory_asset_list__get == 0) {
            return null;
        }
        return new AssetVector(jSearchCategory_asset_list__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchCategory searchCategory) {
        if (searchCategory == null) {
            return 0L;
        }
        return searchCategory.swigCPtr;
    }

    public void setCategory_name_(String str) {
        ILASDKDouyinJNI.SearchCategory_category_name__set(this.swigCPtr, this, str);
    }

    public void setCover_id(String str) {
        ILASDKDouyinJNI.SearchCategory_cover_id_set(this.swigCPtr, this, str);
    }

    public void setAsset_list_(AssetVector assetVector) {
        ILASDKDouyinJNI.SearchCategory_asset_list__set(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector);
    }

    public SearchCategory(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
