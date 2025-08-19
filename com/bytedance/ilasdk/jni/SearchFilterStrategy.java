package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchFilterStrategy {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getEnd() {
        return ILASDKDouyinJNI.SearchFilterStrategy_end_get(this.swigCPtr, this);
    }

    public float getPercent() {
        return ILASDKDouyinJNI.SearchFilterStrategy_percent_get(this.swigCPtr, this);
    }

    public int getStart() {
        return ILASDKDouyinJNI.SearchFilterStrategy_start_get(this.swigCPtr, this);
    }

    public SearchFilterStrategy() {
        this(ILASDKDouyinJNI.new_SearchFilterStrategy(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchFilterStrategy(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchFilterStrategy searchFilterStrategy) {
        if (searchFilterStrategy == null) {
            return 0L;
        }
        return searchFilterStrategy.swigCPtr;
    }

    public void setEnd(int i) {
        ILASDKDouyinJNI.SearchFilterStrategy_end_set(this.swigCPtr, this, i);
    }

    public void setPercent(float f) {
        ILASDKDouyinJNI.SearchFilterStrategy_percent_set(this.swigCPtr, this, f);
    }

    public void setStart(int i) {
        ILASDKDouyinJNI.SearchFilterStrategy_start_set(this.swigCPtr, this, i);
    }

    public SearchFilterStrategy(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
