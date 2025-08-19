package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchMatchInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public long getCrate_time_ms_() {
        return ILASDKDouyinJNI.SearchMatchInfo_crate_time_ms__get(this.swigCPtr, this);
    }

    public float getProb_() {
        return ILASDKDouyinJNI.SearchMatchInfo_prob__get(this.swigCPtr, this);
    }

    public String getTag_name_() {
        return ILASDKDouyinJNI.SearchMatchInfo_tag_name__get(this.swigCPtr, this);
    }

    public SearchMatchInfo() {
        this(ILASDKDouyinJNI.new_SearchMatchInfo(), true);
    }

    public TagType getTag_type_() {
        return TagType.swigToEnum(ILASDKDouyinJNI.SearchMatchInfo_tag_type__get(this.swigCPtr, this));
    }

    public SearchLabelType getType_() {
        return SearchLabelType.swigToEnum(ILASDKDouyinJNI.SearchMatchInfo_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchMatchInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchMatchInfo searchMatchInfo) {
        if (searchMatchInfo == null) {
            return 0L;
        }
        return searchMatchInfo.swigCPtr;
    }

    public void setCrate_time_ms_(long j) {
        ILASDKDouyinJNI.SearchMatchInfo_crate_time_ms__set(this.swigCPtr, this, j);
    }

    public void setProb_(float f) {
        ILASDKDouyinJNI.SearchMatchInfo_prob__set(this.swigCPtr, this, f);
    }

    public void setTag_name_(String str) {
        ILASDKDouyinJNI.SearchMatchInfo_tag_name__set(this.swigCPtr, this, str);
    }

    public void setTag_type_(TagType tagType) {
        ILASDKDouyinJNI.SearchMatchInfo_tag_type__set(this.swigCPtr, this, tagType.swigValue());
    }

    public void setType_(SearchLabelType searchLabelType) {
        ILASDKDouyinJNI.SearchMatchInfo_type__set(this.swigCPtr, this, searchLabelType.swigValue());
    }

    public SearchMatchInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
