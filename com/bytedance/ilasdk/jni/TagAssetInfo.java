package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class TagAssetInfo {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id_() {
        return ILAMaterialSDKJNI.TagAssetInfo_asset_id__get(this.swigCPtr, this);
    }

    public long getCreate_time_ms_() {
        return ILAMaterialSDKJNI.TagAssetInfo_create_time_ms__get(this.swigCPtr, this);
    }

    public float getTag_prob_() {
        return ILAMaterialSDKJNI.TagAssetInfo_tag_prob__get(this.swigCPtr, this);
    }

    public TagAssetInfo() {
        this(ILAMaterialSDKJNI.new_TagAssetInfo(), true);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_TagAssetInfo(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(TagAssetInfo tagAssetInfo) {
        if (tagAssetInfo == null) {
            return 0L;
        }
        return tagAssetInfo.swigCPtr;
    }

    public void setAsset_id_(String str) {
        ILAMaterialSDKJNI.TagAssetInfo_asset_id__set(this.swigCPtr, this, str);
    }

    public void setCreate_time_ms_(long j) {
        ILAMaterialSDKJNI.TagAssetInfo_create_time_ms__set(this.swigCPtr, this, j);
    }

    public void setTag_prob_(float f) {
        ILAMaterialSDKJNI.TagAssetInfo_tag_prob__set(this.swigCPtr, this, f);
    }

    public TagAssetInfo(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
