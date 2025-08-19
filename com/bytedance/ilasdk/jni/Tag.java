package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Tag {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public int getAsset_count_() {
        return ILAMaterialSDKJNI.Tag_asset_count__get(this.swigCPtr, this);
    }

    public int getSortSize() {
        return ILAMaterialSDKJNI.Tag_sortSize_get(this.swigCPtr, this);
    }

    public float getTag_area_() {
        return ILAMaterialSDKJNI.Tag_tag_area__get(this.swigCPtr, this);
    }

    public String getTag_id_() {
        return ILAMaterialSDKJNI.Tag_tag_id__get(this.swigCPtr, this);
    }

    public String getTag_name_() {
        return ILAMaterialSDKJNI.Tag_tag_name__get(this.swigCPtr, this);
    }

    public float getTag_prob_() {
        return ILAMaterialSDKJNI.Tag_tag_prob__get(this.swigCPtr, this);
    }

    public Tag() {
        this(ILAMaterialSDKJNI.new_Tag(), true);
    }

    public TagType getType_() {
        return TagType.swigToEnum(ILAMaterialSDKJNI.Tag_type__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_Tag(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public TagAssetInfoVector getAsset_ids_() {
        long jTag_asset_ids__get = ILAMaterialSDKJNI.Tag_asset_ids__get(this.swigCPtr, this);
        if (jTag_asset_ids__get == 0) {
            return null;
        }
        return new TagAssetInfoVector(jTag_asset_ids__get, false);
    }

    public Asset getCover_asset_() {
        long jTag_cover_asset__get = ILAMaterialSDKJNI.Tag_cover_asset__get(this.swigCPtr, this);
        if (jTag_cover_asset__get == 0) {
            return null;
        }
        return new Asset(jTag_cover_asset__get, true);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Tag tag) {
        if (tag == null) {
            return 0L;
        }
        return tag.swigCPtr;
    }

    public void setAsset_count_(int i) {
        ILAMaterialSDKJNI.Tag_asset_count__set(this.swigCPtr, this, i);
    }

    public void setSortSize(int i) {
        ILAMaterialSDKJNI.Tag_sortSize_set(this.swigCPtr, this, i);
    }

    public void setTag_area_(float f) {
        ILAMaterialSDKJNI.Tag_tag_area__set(this.swigCPtr, this, f);
    }

    public void setTag_id_(String str) {
        ILAMaterialSDKJNI.Tag_tag_id__set(this.swigCPtr, this, str);
    }

    public void setTag_name_(String str) {
        ILAMaterialSDKJNI.Tag_tag_name__set(this.swigCPtr, this, str);
    }

    public void setTag_prob_(float f) {
        ILAMaterialSDKJNI.Tag_tag_prob__set(this.swigCPtr, this, f);
    }

    public void setAsset_ids_(TagAssetInfoVector tagAssetInfoVector) {
        ILAMaterialSDKJNI.Tag_asset_ids__set(this.swigCPtr, this, TagAssetInfoVector.getCPtr(tagAssetInfoVector), tagAssetInfoVector);
    }

    public void setCover_asset_(Asset asset) {
        ILAMaterialSDKJNI.Tag_cover_asset__set(this.swigCPtr, this, Asset.getCPtr(asset), asset);
    }

    public void setType_(TagType tagType) {
        ILAMaterialSDKJNI.Tag_type__set(this.swigCPtr, this, tagType.swigValue());
    }

    public Tag(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
