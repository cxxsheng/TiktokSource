package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchResultEx {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int GetCategoriesSize() {
        return ILASDKDouyinJNI.SearchResultEx_GetCategoriesSize(this.swigCPtr, this);
    }

    public SearchResultEx() {
        this(ILASDKDouyinJNI.new_SearchResultEx(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchResultEx(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public AssetVector getAsset_list_() {
        long jSearchResultEx_asset_list__get = ILASDKDouyinJNI.SearchResultEx_asset_list__get(this.swigCPtr, this);
        if (jSearchResultEx_asset_list__get == 0) {
            return null;
        }
        return new AssetVector(jSearchResultEx_asset_list__get, false);
    }

    public SearchCategoryVector getCategories_() {
        long jSearchResultEx_categories__get = ILASDKDouyinJNI.SearchResultEx_categories__get(this.swigCPtr, this);
        if (jSearchResultEx_categories__get == 0) {
            return null;
        }
        return new SearchCategoryVector(jSearchResultEx_categories__get, false);
    }

    public StringVector getRecommend_keywords_() {
        long jSearchResultEx_recommend_keywords__get = ILASDKDouyinJNI.SearchResultEx_recommend_keywords__get(this.swigCPtr, this);
        if (jSearchResultEx_recommend_keywords__get == 0) {
            return null;
        }
        return new StringVector(jSearchResultEx_recommend_keywords__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchResultEx searchResultEx) {
        if (searchResultEx == null) {
            return 0L;
        }
        return searchResultEx.swigCPtr;
    }

    public void setAsset_list_(AssetVector assetVector) {
        ILASDKDouyinJNI.SearchResultEx_asset_list__set(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector);
    }

    public void setCategories_(SearchCategoryVector searchCategoryVector) {
        ILASDKDouyinJNI.SearchResultEx_categories__set(this.swigCPtr, this, SearchCategoryVector.getCPtr(searchCategoryVector), searchCategoryVector);
    }

    public void setRecommend_keywords_(StringVector stringVector) {
        ILASDKDouyinJNI.SearchResultEx_recommend_keywords__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public SearchCategory GetCategoryAtIndex(int i) {
        long jSearchResultEx_GetCategoryAtIndex = ILASDKDouyinJNI.SearchResultEx_GetCategoryAtIndex(this.swigCPtr, this, i);
        if (jSearchResultEx_GetCategoryAtIndex == 0) {
            return null;
        }
        return new SearchCategory(jSearchResultEx_GetCategoryAtIndex, true);
    }

    public SearchResultEx(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
