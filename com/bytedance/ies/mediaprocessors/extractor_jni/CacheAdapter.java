package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public class CacheAdapter {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public void clearAll() {
        MPFeatureExtractorJNI.CacheAdapter_clearAll(this.swigCPtr, this);
    }

    public void swigDirectorDisconnect() {
        swigSetCMemOwn(false);
        delete();
    }

    public CacheAdapter() {
        this(MPFeatureExtractorJNI.new_CacheAdapter(), true);
        MPFeatureExtractorJNI.CacheAdapter_director_connect(this, this.swigCPtr, true, true);
    }

    public void swigReleaseOwnership() {
        swigSetCMemOwn(false);
        MPFeatureExtractorJNI.CacheAdapter_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        swigSetCMemOwn(true);
        MPFeatureExtractorJNI.CacheAdapter_change_ownership(this, this.swigCPtr, true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                MPFeatureExtractorJNI.delete_CacheAdapter(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(CacheAdapter cacheAdapter) {
        if (cacheAdapter == null) {
            return 0L;
        }
        return cacheAdapter.swigCPtr;
    }

    public void clear(VecString vecString) {
        long j;
        long j2 = this.swigCPtr;
        if (vecString == null) {
            j = 0;
        } else {
            j = vecString.a;
        }
        MPFeatureExtractorJNI.CacheAdapter_clear(j2, this, j, vecString);
    }

    public void clearTypes(VecAlgorithmType vecAlgorithmType) {
        long j;
        long j2 = this.swigCPtr;
        if (vecAlgorithmType == null) {
            j = 0;
        } else {
            j = vecAlgorithmType.a;
        }
        MPFeatureExtractorJNI.CacheAdapter_clearTypes__SWIG_0(j2, this, j, vecAlgorithmType);
    }

    public void save(Result result) {
        MPFeatureExtractorJNI.CacheAdapter_save__SWIG_1(this.swigCPtr, this, Result.getCPtr(result), result);
    }

    public void clearTypes(VecString vecString) {
        long j;
        long j2 = this.swigCPtr;
        if (vecString == null) {
            j = 0;
        } else {
            j = vecString.a;
        }
        MPFeatureExtractorJNI.CacheAdapter_clearTypes__SWIG_1(j2, this, j, vecString);
    }

    public FeatureResultList query(Input input) {
        long j;
        long j2 = this.swigCPtr;
        if (input == null) {
            j = 0;
        } else {
            j = input.LIZ;
        }
        return new FeatureResultList(MPFeatureExtractorJNI.CacheAdapter_query__SWIG_0(j2, this, j, input), true);
    }

    public void save(FeatureResultList featureResultList) {
        long j;
        long j2 = this.swigCPtr;
        if (featureResultList == null) {
            j = 0;
        } else {
            j = featureResultList.a;
        }
        MPFeatureExtractorJNI.CacheAdapter_save__SWIG_0(j2, this, j, featureResultList);
    }

    public CacheAdapter(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public Result query(String str, String str2) {
        long jCacheAdapter_query__SWIG_1 = MPFeatureExtractorJNI.CacheAdapter_query__SWIG_1(this.swigCPtr, this, str, str2);
        if (jCacheAdapter_query__SWIG_1 == 0) {
            return null;
        }
        return new Result(jCacheAdapter_query__SWIG_1, true);
    }
}
