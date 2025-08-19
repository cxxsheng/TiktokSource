package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class Asset {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getAsset_id_() {
        return ILAMaterialSDKJNI.Asset_asset_id__get(this.swigCPtr, this);
    }

    public long getCreate_time_ms_() {
        return ILAMaterialSDKJNI.Asset_create_time_ms__get(this.swigCPtr, this);
    }

    public long getDuration_ms_() {
        return ILAMaterialSDKJNI.Asset_duration_ms__get(this.swigCPtr, this);
    }

    public boolean getHas_set_location_() {
        return ILAMaterialSDKJNI.Asset_has_set_location__get(this.swigCPtr, this);
    }

    public int getHeight_() {
        return ILAMaterialSDKJNI.Asset_height__get(this.swigCPtr, this);
    }

    public double getLatitude_() {
        return ILAMaterialSDKJNI.Asset_latitude__get(this.swigCPtr, this);
    }

    public double getLongitude_() {
        return ILAMaterialSDKJNI.Asset_longitude__get(this.swigCPtr, this);
    }

    public String getSource_() {
        return ILAMaterialSDKJNI.Asset_source__get(this.swigCPtr, this);
    }

    public double getVida_score_() {
        return ILAMaterialSDKJNI.Asset_vida_score__get(this.swigCPtr, this);
    }

    public int getWidth_() {
        return ILAMaterialSDKJNI.Asset_width__get(this.swigCPtr, this);
    }

    public Asset() {
        this(ILAMaterialSDKJNI.new_Asset(), true);
    }

    public AssetMediaType getMedia_type_() {
        return AssetMediaType.swigToEnum(ILAMaterialSDKJNI.Asset_media_type__get(this.swigCPtr, this));
    }

    public AERotateMode getRotate_mode_() {
        return AERotateMode.swigToEnum(ILAMaterialSDKJNI.Asset_rotate_mode__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILAMaterialSDKJNI.delete_Asset(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public DecodeImageBufferVector getBuffer_() {
        long jAsset_buffer__get = ILAMaterialSDKJNI.Asset_buffer__get(this.swigCPtr, this);
        if (jAsset_buffer__get == 0) {
            return null;
        }
        return new DecodeImageBufferVector(jAsset_buffer__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(Asset asset) {
        if (asset == null) {
            return 0L;
        }
        return asset.swigCPtr;
    }

    public void setAsset_id_(String str) {
        ILAMaterialSDKJNI.Asset_asset_id__set(this.swigCPtr, this, str);
    }

    public void setCreate_time_ms_(long j) {
        ILAMaterialSDKJNI.Asset_create_time_ms__set(this.swigCPtr, this, j);
    }

    public void setDuration_ms_(long j) {
        ILAMaterialSDKJNI.Asset_duration_ms__set(this.swigCPtr, this, j);
    }

    public void setHas_set_location_(boolean z) {
        ILAMaterialSDKJNI.Asset_has_set_location__set(this.swigCPtr, this, z);
    }

    public void setHeight_(int i) {
        ILAMaterialSDKJNI.Asset_height__set(this.swigCPtr, this, i);
    }

    public void setLatitude_(double d) {
        ILAMaterialSDKJNI.Asset_latitude__set(this.swigCPtr, this, d);
    }

    public void setLongitude_(double d) {
        ILAMaterialSDKJNI.Asset_longitude__set(this.swigCPtr, this, d);
    }

    public void setSource_(String str) {
        ILAMaterialSDKJNI.Asset_source__set(this.swigCPtr, this, str);
    }

    public void setVida_score_(double d) {
        ILAMaterialSDKJNI.Asset_vida_score__set(this.swigCPtr, this, d);
    }

    public void setWidth_(int i) {
        ILAMaterialSDKJNI.Asset_width__set(this.swigCPtr, this, i);
    }

    public void setBuffer_(DecodeImageBufferVector decodeImageBufferVector) {
        ILAMaterialSDKJNI.Asset_buffer__set(this.swigCPtr, this, DecodeImageBufferVector.getCPtr(decodeImageBufferVector), decodeImageBufferVector);
    }

    public void setMedia_type_(AssetMediaType assetMediaType) {
        ILAMaterialSDKJNI.Asset_media_type__set(this.swigCPtr, this, assetMediaType.swigValue());
    }

    public void setRotate_mode_(AERotateMode aERotateMode) {
        ILAMaterialSDKJNI.Asset_rotate_mode__set(this.swigCPtr, this, aERotateMode.swigValue());
    }

    public Asset(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
