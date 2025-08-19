package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchFilter {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getMax_aspect_ratio_() {
        return ILAMaterialSDKJNI.SearchFilter_max_aspect_ratio__get(this.swigCPtr, this);
    }

    public long getMax_height_() {
        return ILAMaterialSDKJNI.SearchFilter_max_height__get(this.swigCPtr, this);
    }

    public long getMax_width_() {
        return ILAMaterialSDKJNI.SearchFilter_max_width__get(this.swigCPtr, this);
    }

    public float getMin_aspect_ratio_() {
        return ILAMaterialSDKJNI.SearchFilter_min_aspect_ratio__get(this.swigCPtr, this);
    }

    public long getMin_height_() {
        return ILAMaterialSDKJNI.SearchFilter_min_height__get(this.swigCPtr, this);
    }

    public float getMin_sharpness_score() {
        return ILAMaterialSDKJNI.SearchFilter_min_sharpness_score_get(this.swigCPtr, this);
    }

    public long getMin_width_() {
        return ILAMaterialSDKJNI.SearchFilter_min_width__get(this.swigCPtr, this);
    }

    public int getPage_count_() {
        return ILAMaterialSDKJNI.SearchFilter_page_count__get(this.swigCPtr, this);
    }

    public int getPage_offset_() {
        return ILAMaterialSDKJNI.SearchFilter_page_offset__get(this.swigCPtr, this);
    }

    public SearchFilter() {
        this(ILAMaterialSDKJNI.new_SearchFilter(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_SearchFilter(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public IntVectorStringMap getExInclude_tags() {
        long jSearchFilter_exInclude_tags_get = ILAMaterialSDKJNI.SearchFilter_exInclude_tags_get(this.swigCPtr, this);
        if (jSearchFilter_exInclude_tags_get == 0) {
            return null;
        }
        return new IntVectorStringMap(jSearchFilter_exInclude_tags_get, false);
    }

    public FaceFilter getFace_filter_() {
        long jSearchFilter_face_filter__get = ILAMaterialSDKJNI.SearchFilter_face_filter__get(this.swigCPtr, this);
        if (jSearchFilter_face_filter__get == 0) {
            return null;
        }
        return new FaceFilter(jSearchFilter_face_filter__get, true);
    }

    public AssetMediaTypeSet getFilter_asset_types_() {
        long jSearchFilter_filter_asset_types__get = ILAMaterialSDKJNI.SearchFilter_filter_asset_types__get(this.swigCPtr, this);
        if (jSearchFilter_filter_asset_types__get == 0) {
            return null;
        }
        return new AssetMediaTypeSet(jSearchFilter_filter_asset_types__get, false);
    }

    public StringSet getFilter_ids_() {
        long jSearchFilter_filter_ids__get = ILAMaterialSDKJNI.SearchFilter_filter_ids__get(this.swigCPtr, this);
        if (jSearchFilter_filter_ids__get == 0) {
            return null;
        }
        return new StringSet(jSearchFilter_filter_ids__get, false);
    }

    public IntVectorStringMap getInclude_tags() {
        long jSearchFilter_include_tags_get = ILAMaterialSDKJNI.SearchFilter_include_tags_get(this.swigCPtr, this);
        if (jSearchFilter_include_tags_get == 0) {
            return null;
        }
        return new IntVectorStringMap(jSearchFilter_include_tags_get, false);
    }

    public static long getCPtr(SearchFilter searchFilter) {
        if (searchFilter == null) {
            return 0L;
        }
        return searchFilter.swigCPtr;
    }

    public void setMax_aspect_ratio_(float f) {
        ILAMaterialSDKJNI.SearchFilter_max_aspect_ratio__set(this.swigCPtr, this, f);
    }

    public void setMax_height_(long j) {
        ILAMaterialSDKJNI.SearchFilter_max_height__set(this.swigCPtr, this, j);
    }

    public void setMax_width_(long j) {
        ILAMaterialSDKJNI.SearchFilter_max_width__set(this.swigCPtr, this, j);
    }

    public void setMin_aspect_ratio_(float f) {
        ILAMaterialSDKJNI.SearchFilter_min_aspect_ratio__set(this.swigCPtr, this, f);
    }

    public void setMin_height_(long j) {
        ILAMaterialSDKJNI.SearchFilter_min_height__set(this.swigCPtr, this, j);
    }

    public void setMin_sharpness_score(float f) {
        ILAMaterialSDKJNI.SearchFilter_min_sharpness_score_set(this.swigCPtr, this, f);
    }

    public void setMin_width_(long j) {
        ILAMaterialSDKJNI.SearchFilter_min_width__set(this.swigCPtr, this, j);
    }

    public void setPage_count_(int i) {
        ILAMaterialSDKJNI.SearchFilter_page_count__set(this.swigCPtr, this, i);
    }

    public void setPage_offset_(int i) {
        ILAMaterialSDKJNI.SearchFilter_page_offset__set(this.swigCPtr, this, i);
    }

    public void setExInclude_tags(IntVectorStringMap intVectorStringMap) {
        ILAMaterialSDKJNI.SearchFilter_exInclude_tags_set(this.swigCPtr, this, IntVectorStringMap.getCPtr(intVectorStringMap), intVectorStringMap);
    }

    public void setFace_filter_(FaceFilter faceFilter) {
        ILAMaterialSDKJNI.SearchFilter_face_filter__set(this.swigCPtr, this, FaceFilter.getCPtr(faceFilter), faceFilter);
    }

    public void setFilter_asset_types_(AssetMediaTypeSet assetMediaTypeSet) {
        ILAMaterialSDKJNI.SearchFilter_filter_asset_types__set(this.swigCPtr, this, AssetMediaTypeSet.getCPtr(assetMediaTypeSet), assetMediaTypeSet);
    }

    public void setFilter_ids_(StringSet stringSet) {
        ILAMaterialSDKJNI.SearchFilter_filter_ids__set(this.swigCPtr, this, StringSet.getCPtr(stringSet), stringSet);
    }

    public void setInclude_tags(IntVectorStringMap intVectorStringMap) {
        ILAMaterialSDKJNI.SearchFilter_include_tags_set(this.swigCPtr, this, IntVectorStringMap.getCPtr(intVectorStringMap), intVectorStringMap);
    }

    public static long swigRelease(SearchFilter searchFilter) {
        if (searchFilter != null) {
            if (searchFilter.swigCMemOwn) {
                long j = searchFilter.swigCPtr;
                searchFilter.swigCMemOwn = false;
                searchFilter.delete();
                return j;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }
        return 0L;
    }

    public SearchFilter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
