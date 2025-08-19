package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class TagWeight {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getTag_id_() {
        return ILASDKDouyinJNI.TagWeight_tag_id__get(this.swigCPtr, this);
    }

    public float getWeight_() {
        return ILASDKDouyinJNI.TagWeight_weight__get(this.swigCPtr, this);
    }

    public TagType getType_() {
        return TagType.swigToEnum(ILASDKDouyinJNI.TagWeight_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_TagWeight(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TagWeight tagWeight) {
        if (tagWeight == null) {
            return 0L;
        }
        return tagWeight.swigCPtr;
    }

    public void setTag_id_(String str) {
        ILASDKDouyinJNI.TagWeight_tag_id__set(this.swigCPtr, this, str);
    }

    public void setWeight_(float f) {
        ILASDKDouyinJNI.TagWeight_weight__set(this.swigCPtr, this, f);
    }

    public void setType_(TagType tagType) {
        ILASDKDouyinJNI.TagWeight_type__set(this.swigCPtr, this, tagType.swigValue());
    }

    public TagWeight(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public TagWeight(TagType tagType, String str, float f) {
        this(ILASDKDouyinJNI.new_TagWeight(tagType.swigValue(), str, f), true);
    }
}
