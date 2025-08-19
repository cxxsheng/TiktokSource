package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public boolean getHit_blacklist_() {
        return ILASDKDouyinJNI.SearchResult_hit_blacklist__get(this.swigCPtr, this);
    }

    public SearchResult() {
        this(ILASDKDouyinJNI.new_SearchResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringVector getAsset_ids_() {
        long jSearchResult_asset_ids__get = ILASDKDouyinJNI.SearchResult_asset_ids__get(this.swigCPtr, this);
        if (jSearchResult_asset_ids__get == 0) {
            return null;
        }
        return new StringVector(jSearchResult_asset_ids__get, false);
    }

    public StringSearchMatchInfoVectorMap getMatch_infos_() {
        long jSearchResult_match_infos__get = ILASDKDouyinJNI.SearchResult_match_infos__get(this.swigCPtr, this);
        if (jSearchResult_match_infos__get == 0) {
            return null;
        }
        return new StringSearchMatchInfoVectorMap(jSearchResult_match_infos__get, false);
    }

    public StringVector getRecommend_keywords_() {
        long jSearchResult_recommend_keywords__get = ILASDKDouyinJNI.SearchResult_recommend_keywords__get(this.swigCPtr, this);
        if (jSearchResult_recommend_keywords__get == 0) {
            return null;
        }
        return new StringVector(jSearchResult_recommend_keywords__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchResult searchResult) {
        if (searchResult == null) {
            return 0L;
        }
        return searchResult.swigCPtr;
    }

    public void setHit_blacklist_(boolean z) {
        ILASDKDouyinJNI.SearchResult_hit_blacklist__set(this.swigCPtr, this, z);
    }

    public void setAsset_ids_(StringVector stringVector) {
        ILASDKDouyinJNI.SearchResult_asset_ids__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public void setMatch_infos_(StringSearchMatchInfoVectorMap stringSearchMatchInfoVectorMap) {
        ILASDKDouyinJNI.SearchResult_match_infos__set(this.swigCPtr, this, StringSearchMatchInfoVectorMap.getCPtr(stringSearchMatchInfoVectorMap), stringSearchMatchInfoVectorMap);
    }

    public void setRecommend_keywords_(StringVector stringVector) {
        ILASDKDouyinJNI.SearchResult_recommend_keywords__set(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector);
    }

    public SearchResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
