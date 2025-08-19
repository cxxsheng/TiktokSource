package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchQuery {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getAuto_search_count() {
        return ILASDKDouyinJNI.SearchQuery_auto_search_count_get(this.swigCPtr, this);
    }

    public String getKey_tags_json_string_() {
        return ILASDKDouyinJNI.SearchQuery_key_tags_json_string__get(this.swigCPtr, this);
    }

    public String getKeyword_() {
        return ILASDKDouyinJNI.SearchQuery_keyword__get(this.swigCPtr, this);
    }

    public int getMax_category_count() {
        return ILASDKDouyinJNI.SearchQuery_max_category_count_get(this.swigCPtr, this);
    }

    public SearchQuery() {
        this(ILASDKDouyinJNI.new_SearchQuery(), true);
    }

    public SearchEnterFrom getEnter_from_() {
        return SearchEnterFrom.swigToEnum(ILASDKDouyinJNI.SearchQuery_enter_from__get(this.swigCPtr, this));
    }

    public SearchTypeEx getSearch_type_() {
        return SearchTypeEx.swigToEnum(ILASDKDouyinJNI.SearchQuery_search_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchQuery(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public SearchDelegate getDelegate_() {
        long jSearchQuery_delegate__get = ILASDKDouyinJNI.SearchQuery_delegate__get(this.swigCPtr, this);
        if (jSearchQuery_delegate__get == 0) {
            return null;
        }
        return new SearchDelegate(jSearchQuery_delegate__get, true);
    }

    public SearchFilter getFilter_() {
        long jSearchQuery_filter__get = ILASDKDouyinJNI.SearchQuery_filter__get(this.swigCPtr, this);
        if (jSearchQuery_filter__get == 0) {
            return null;
        }
        return new SearchFilter(jSearchQuery_filter__get, true);
    }

    public StringSet getIn_local_ids() {
        long jSearchQuery_in_local_ids_get = ILASDKDouyinJNI.SearchQuery_in_local_ids_get(this.swigCPtr, this);
        if (jSearchQuery_in_local_ids_get == 0) {
            return null;
        }
        return new StringSet(jSearchQuery_in_local_ids_get, false);
    }

    public StringVector getKeywords_() {
        long jSearchQuery_keywords__get = ILASDKDouyinJNI.SearchQuery_keywords__get(this.swigCPtr, this);
        if (jSearchQuery_keywords__get == 0) {
            return null;
        }
        return new StringVector(jSearchQuery_keywords__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchQuery searchQuery) {
        if (searchQuery == null) {
            return 0L;
        }
        return searchQuery.swigCPtr;
    }

    public void setAuto_search_count(int i) {
        ILASDKDouyinJNI.SearchQuery_auto_search_count_set(this.swigCPtr, this, i);
    }

    public void setKey_tags_json_string_(String str) {
        ILASDKDouyinJNI.SearchQuery_key_tags_json_string__set(this.swigCPtr, this, str);
    }

    public void setKeyword_(String str) {
        ILASDKDouyinJNI.SearchQuery_keyword__set(this.swigCPtr, this, str);
    }

    public void setMax_category_count(int i) {
        ILASDKDouyinJNI.SearchQuery_max_category_count_set(this.swigCPtr, this, i);
    }

    public void setDelegate_(SearchDelegate searchDelegate) {
        ILASDKDouyinJNI.SearchQuery_delegate__set(this.swigCPtr, this, SearchDelegate.getCPtr(searchDelegate), searchDelegate);
    }

    public void setEnter_from_(SearchEnterFrom searchEnterFrom) {
        ILASDKDouyinJNI.SearchQuery_enter_from__set(this.swigCPtr, this, searchEnterFrom.swigValue());
    }

    public void setFilter_(SearchFilter searchFilter) {
        ILASDKDouyinJNI.SearchQuery_filter__set(this.swigCPtr, this, SearchFilter.getCPtr(searchFilter), searchFilter);
    }

    public void setIn_local_ids(StringSet stringSet) {
        ILASDKDouyinJNI.SearchQuery_in_local_ids_set(this.swigCPtr, this, StringSet.getCPtr(stringSet), stringSet);
    }

    public void setKeywords_(StringVector stringVector) {
        ILASDKDouyinJNI.SearchQuery_keywords__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setSearch_type_(SearchTypeEx searchTypeEx) {
        ILASDKDouyinJNI.SearchQuery_search_type__set(this.swigCPtr, this, searchTypeEx.swigValue());
    }

    public SearchQuery(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
