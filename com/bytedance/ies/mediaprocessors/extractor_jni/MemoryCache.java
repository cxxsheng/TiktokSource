package com.bytedance.ies.mediaprocessors.extractor_jni;

/* loaded from: classes50.dex */
public final class MemoryCache extends CacheAdapter {
    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void finalize() {
        delete();
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void clearAll() {
        MPFeatureExtractorJNI.MemoryCache_clearAll(0L, this);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final synchronized void delete() {
        super.delete();
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void swigSetCMemOwn(boolean z) {
        super.swigSetCMemOwn(z);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void clear(VecString vecString) {
        long j;
        if (vecString == null) {
            j = 0;
        } else {
            j = vecString.a;
        }
        MPFeatureExtractorJNI.MemoryCache_clear(0L, this, j, vecString);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void clearTypes(VecString vecString) {
        long j;
        if (vecString == null) {
            j = 0;
        } else {
            j = vecString.a;
        }
        MPFeatureExtractorJNI.MemoryCache_clearTypes__SWIG_1(0L, this, j, vecString);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void save(Result result) {
        MPFeatureExtractorJNI.MemoryCache_save__SWIG_1(0L, this, Result.getCPtr(result), result);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void clearTypes(VecAlgorithmType vecAlgorithmType) {
        long j;
        if (vecAlgorithmType == null) {
            j = 0;
        } else {
            j = vecAlgorithmType.a;
        }
        MPFeatureExtractorJNI.MemoryCache_clearTypes__SWIG_0(0L, this, j, vecAlgorithmType);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final FeatureResultList query(Input input) {
        long j;
        if (input == null) {
            j = 0;
        } else {
            j = input.LIZ;
        }
        return new FeatureResultList(MPFeatureExtractorJNI.MemoryCache_query__SWIG_0(0L, this, j, input), true);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final void save(FeatureResultList featureResultList) {
        long j;
        if (featureResultList == null) {
            j = 0;
        } else {
            j = featureResultList.a;
        }
        MPFeatureExtractorJNI.MemoryCache_save__SWIG_0(0L, this, j, featureResultList);
    }

    @Override // com.bytedance.ies.mediaprocessors.extractor_jni.CacheAdapter
    public final Result query(String str, String str2) {
        long jMemoryCache_query__SWIG_1 = MPFeatureExtractorJNI.MemoryCache_query__SWIG_1(0L, this, str, str2);
        if (jMemoryCache_query__SWIG_1 == 0) {
            return null;
        }
        return new Result(jMemoryCache_query__SWIG_1, true);
    }
}
