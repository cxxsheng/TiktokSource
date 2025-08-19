package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchTagQuery {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public float getProb() {
        return ILASDKDouyinJNI.SearchTagQuery_prob_get(this.swigCPtr, this);
    }

    public String getTag_name_() {
        return ILASDKDouyinJNI.SearchTagQuery_tag_name__get(this.swigCPtr, this);
    }

    public SearchTagQuery() {
        this(ILASDKDouyinJNI.new_SearchTagQuery(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchTagQuery(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchTagQuery searchTagQuery) {
        if (searchTagQuery == null) {
            return 0L;
        }
        return searchTagQuery.swigCPtr;
    }

    public void setProb(float f) {
        ILASDKDouyinJNI.SearchTagQuery_prob_set(this.swigCPtr, this, f);
    }

    public void setTag_name_(String str) {
        ILASDKDouyinJNI.SearchTagQuery_tag_name__set(this.swigCPtr, this, str);
    }

    public SearchTagQuery(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
