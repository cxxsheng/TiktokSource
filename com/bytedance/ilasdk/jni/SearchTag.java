package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class SearchTag {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getAsset_count_() {
        return ILASDKDouyinJNI.SearchTag_asset_count__get(this.swigCPtr, this);
    }

    public String getOrigin_name_() {
        return ILASDKDouyinJNI.SearchTag_origin_name__get(this.swigCPtr, this);
    }

    public String getShow_name_() {
        return ILASDKDouyinJNI.SearchTag_show_name__get(this.swigCPtr, this);
    }

    public SearchTag() {
        this(ILASDKDouyinJNI.new_SearchTag(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_SearchTag(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public TagVector getTag_list_() {
        long jSearchTag_tag_list__get = ILASDKDouyinJNI.SearchTag_tag_list__get(this.swigCPtr, this);
        if (jSearchTag_tag_list__get == 0) {
            return null;
        }
        return new TagVector(jSearchTag_tag_list__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(SearchTag searchTag) {
        if (searchTag == null) {
            return 0L;
        }
        return searchTag.swigCPtr;
    }

    public void setAsset_count_(int i) {
        ILASDKDouyinJNI.SearchTag_asset_count__set(this.swigCPtr, this, i);
    }

    public void setOrigin_name_(String str) {
        ILASDKDouyinJNI.SearchTag_origin_name__set(this.swigCPtr, this, str);
    }

    public void setShow_name_(String str) {
        ILASDKDouyinJNI.SearchTag_show_name__set(this.swigCPtr, this, str);
    }

    public void setTag_list_(TagVector tagVector) {
        ILASDKDouyinJNI.SearchTag_tag_list__set(this.swigCPtr, this, TagVector.getCPtr(tagVector), tagVector);
    }

    public SearchTag(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
