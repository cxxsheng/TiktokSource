package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class PastMemoryResult {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getCity_() {
        return ILASDKDouyinJNI.PastMemoryResult_city__get(this.swigCPtr, this);
    }

    public String getCountry_() {
        return ILASDKDouyinJNI.PastMemoryResult_country__get(this.swigCPtr, this);
    }

    public int getSimilar_cluster_id_() {
        return ILASDKDouyinJNI.PastMemoryResult_similar_cluster_id__get(this.swigCPtr, this);
    }

    public double getVida_score_() {
        return ILASDKDouyinJNI.PastMemoryResult_vida_score__get(this.swigCPtr, this);
    }

    public PastMemoryResult() {
        this(ILASDKDouyinJNI.new_PastMemoryResult(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_PastMemoryResult(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public AOI getAoi_() {
        long jPastMemoryResult_aoi__get = ILASDKDouyinJNI.PastMemoryResult_aoi__get(this.swigCPtr, this);
        if (jPastMemoryResult_aoi__get == 0) {
            return null;
        }
        return new AOI(jPastMemoryResult_aoi__get, true);
    }

    public Asset getAsset_() {
        long jPastMemoryResult_asset__get = ILASDKDouyinJNI.PastMemoryResult_asset__get(this.swigCPtr, this);
        if (jPastMemoryResult_asset__get == 0) {
            return null;
        }
        return new Asset(jPastMemoryResult_asset__get, true);
    }

    public DoubleVector getClip128_normal_() {
        long jPastMemoryResult_clip128_normal__get = ILASDKDouyinJNI.PastMemoryResult_clip128_normal__get(this.swigCPtr, this);
        if (jPastMemoryResult_clip128_normal__get == 0) {
            return null;
        }
        return new DoubleVector(jPastMemoryResult_clip128_normal__get, false);
    }

    public TagVector getTags_() {
        long jPastMemoryResult_tags__get = ILASDKDouyinJNI.PastMemoryResult_tags__get(this.swigCPtr, this);
        if (jPastMemoryResult_tags__get == 0) {
            return null;
        }
        return new TagVector(jPastMemoryResult_tags__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(PastMemoryResult pastMemoryResult) {
        if (pastMemoryResult == null) {
            return 0L;
        }
        return pastMemoryResult.swigCPtr;
    }

    public void setCity_(String str) {
        ILASDKDouyinJNI.PastMemoryResult_city__set(this.swigCPtr, this, str);
    }

    public void setCountry_(String str) {
        ILASDKDouyinJNI.PastMemoryResult_country__set(this.swigCPtr, this, str);
    }

    public void setSimilar_cluster_id_(int i) {
        ILASDKDouyinJNI.PastMemoryResult_similar_cluster_id__set(this.swigCPtr, this, i);
    }

    public void setVida_score_(double d) {
        ILASDKDouyinJNI.PastMemoryResult_vida_score__set(this.swigCPtr, this, d);
    }

    public void setAoi_(AOI aoi) {
        ILASDKDouyinJNI.PastMemoryResult_aoi__set(this.swigCPtr, this, AOI.getCPtr(aoi), aoi);
    }

    public void setAsset_(Asset asset) {
        ILASDKDouyinJNI.PastMemoryResult_asset__set(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    public void setClip128_normal_(DoubleVector doubleVector) {
        ILASDKDouyinJNI.PastMemoryResult_clip128_normal__set(this.swigCPtr, this, DoubleVector.getCPtr(doubleVector), doubleVector);
    }

    public void setTags_(TagVector tagVector) {
        ILASDKDouyinJNI.PastMemoryResult_tags__set(this.swigCPtr, this, TagVector.getCPtr(tagVector), tagVector);
    }

    public PastMemoryResult(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
