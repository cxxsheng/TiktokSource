package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Search {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public static void ClearSearchCache() {
        ILASDKDouyinJNI.Search_ClearSearchCache();
    }

    public void finalize() {
        delete();
    }

    public int QueryScanCount() {
        return ILASDKDouyinJNI.Search_QueryScanCount(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_Search(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Search search) {
        if (search == null) {
            return 0L;
        }
        return search.swigCPtr;
    }

    public static SearchTagQueryVector ParseJson(String str) {
        return new SearchTagQueryVector(ILASDKDouyinJNI.Search_ParseJson(str), true);
    }

    public boolean PrepareSearchEnvironment(AssetVector assetVector) {
        return ILASDKDouyinJNI.Search_PrepareSearchEnvironment__SWIG_0(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector);
    }

    public SearchTagVector QueryTopSearchTag(int i) {
        return new SearchTagVector(ILASDKDouyinJNI.Search_QueryTopSearchTag(this.swigCPtr, this, i), true);
    }

    public AssetVector SearchFace(SearchFilter searchFilter) {
        return new AssetVector(ILASDKDouyinJNI.Search_SearchFace(this.swigCPtr, this, SearchFilter.getCPtr(searchFilter), searchFilter), true);
    }

    public FaceVector SearchFilteredFace(SearchFilter searchFilter) {
        return new FaceVector(ILASDKDouyinJNI.Search_SearchFilteredFace(this.swigCPtr, this, SearchFilter.getCPtr(searchFilter), searchFilter), true);
    }

    public Search(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static void PreSplitText(String str, SearchTypeEx searchTypeEx) {
        ILASDKDouyinJNI.Search_PreSplitText(str, searchTypeEx.swigValue());
    }

    public TagVector SearchTagCluster(int i, int i2) {
        return new TagVector(ILASDKDouyinJNI.Search_SearchTagCluster(this.swigCPtr, this, i, i2), true);
    }

    public boolean PrepareSearchEnvironment(AssetVector assetVector, boolean z) {
        return ILASDKDouyinJNI.Search_PrepareSearchEnvironment__SWIG_1(this.swigCPtr, this, AssetVector.getCPtr(assetVector), assetVector, z);
    }

    public FaceClusterVector SearchFaceCluster(IntVector intVector, int i) {
        return new FaceClusterVector(ILASDKDouyinJNI.Search_SearchFaceCluster(this.swigCPtr, this, IntVector.getCPtr(intVector), intVector, i), true);
    }

    public SearchResult SearchKeywords(SearchQuery searchQuery, boolean z) {
        long jSearch_SearchKeywords = ILASDKDouyinJNI.Search_SearchKeywords(this.swigCPtr, this, SearchQuery.getCPtr(searchQuery), searchQuery, z);
        if (jSearch_SearchKeywords == 0) {
            return null;
        }
        return new SearchResult(jSearch_SearchKeywords, true);
    }

    public SearchResult SearchText(String str, boolean z) {
        long jSearch_SearchText__SWIG_0 = ILASDKDouyinJNI.Search_SearchText__SWIG_0(this.swigCPtr, this, str, z);
        if (jSearch_SearchText__SWIG_0 == 0) {
            return null;
        }
        return new SearchResult(jSearch_SearchText__SWIG_0, true);
    }

    public TimeClusterVector SearchTimeCluster(StringVector stringVector, int i) {
        return new TimeClusterVector(ILASDKDouyinJNI.Search_SearchTimeCluster(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector, i), true);
    }

    public SearchResultEx SearchWithQuery(SearchQuery searchQuery, SearchDelegate searchDelegate) {
        long jSearch_SearchWithQuery = ILASDKDouyinJNI.Search_SearchWithQuery(this.swigCPtr, this, SearchQuery.getCPtr(searchQuery), searchQuery, SearchDelegate.getCPtr(searchDelegate), searchDelegate);
        if (jSearch_SearchWithQuery == 0) {
            return null;
        }
        return new SearchResultEx(jSearch_SearchWithQuery, true);
    }

    public LocationClusterVector SearchLocationCluster(StringVector stringVector, StringVector stringVector2, int i) {
        return new LocationClusterVector(ILASDKDouyinJNI.Search_SearchLocationCluster(this.swigCPtr, this, StringVector.getCPtr(stringVector), stringVector, StringVector.getCPtr(stringVector2), stringVector2, i), true);
    }

    public SearchResult SearchText(String str, StringSet stringSet, boolean z) {
        long jSearch_SearchText__SWIG_1 = ILASDKDouyinJNI.Search_SearchText__SWIG_1(this.swigCPtr, this, str, StringSet.getCPtr(stringSet), stringSet, z);
        if (jSearch_SearchText__SWIG_1 == 0) {
            return null;
        }
        return new SearchResult(jSearch_SearchText__SWIG_1, true);
    }
}
