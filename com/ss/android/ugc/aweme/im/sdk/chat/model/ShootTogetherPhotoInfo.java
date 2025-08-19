package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShootTogetherPhotoInfo {

    @SerializedName("lora_task_id")
    public String loraTaskId;

    @SerializedName("mix_style")
    public String mixStyle;

    @SerializedName("mixed_photo_list")
    public List<ShootTogetherImgInfo> mixedImages;

    @SerializedName("photo_type")
    public String photoType;

    @SerializedName("play_progress_denominator")
    public Integer playProgressDenominator;

    @SerializedName("preview_url_v2")
    public EncryptUrlModel previewUrl;

    @SerializedName("publish_schema")
    public String publishSchema;

    @SerializedName("update_time")
    public Long updateTime;

    public final ShootTogetherPhotoInfo copy(String str, List<ShootTogetherImgInfo> list, Integer num, String str2, String str3, Long l, String str4, EncryptUrlModel encryptUrlModel) {
        return new ShootTogetherPhotoInfo(str, list, num, str2, str3, l, str4, encryptUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherPhotoInfo)) {
            return false;
        }
        ShootTogetherPhotoInfo shootTogetherPhotoInfo = (ShootTogetherPhotoInfo) obj;
        return Intrinsics.areEqual(this.mixStyle, shootTogetherPhotoInfo.mixStyle) && Intrinsics.areEqual(this.mixedImages, shootTogetherPhotoInfo.mixedImages) && Intrinsics.areEqual(this.playProgressDenominator, shootTogetherPhotoInfo.playProgressDenominator) && Intrinsics.areEqual(this.publishSchema, shootTogetherPhotoInfo.publishSchema) && Intrinsics.areEqual(this.loraTaskId, shootTogetherPhotoInfo.loraTaskId) && Intrinsics.areEqual(this.updateTime, shootTogetherPhotoInfo.updateTime) && Intrinsics.areEqual(this.photoType, shootTogetherPhotoInfo.photoType) && Intrinsics.areEqual(this.previewUrl, shootTogetherPhotoInfo.previewUrl);
    }

    public int hashCode() {
        String str = this.mixStyle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ShootTogetherImgInfo> list = this.mixedImages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.playProgressDenominator;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.publishSchema;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loraTaskId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.updateTime;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.photoType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        EncryptUrlModel encryptUrlModel = this.previewUrl;
        return iHashCode7 + (encryptUrlModel != null ? encryptUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherPhotoInfo(mixStyle=");
        sb.append(this.mixStyle);
        sb.append(", mixedImages=");
        sb.append(this.mixedImages);
        sb.append(", playProgressDenominator=");
        sb.append(this.playProgressDenominator);
        sb.append(", publishSchema=");
        sb.append(this.publishSchema);
        sb.append(", loraTaskId=");
        sb.append(this.loraTaskId);
        sb.append(", updateTime=");
        sb.append(this.updateTime);
        sb.append(", photoType=");
        sb.append(this.photoType);
        sb.append(", previewUrl=");
        sb.append(this.previewUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLoraTaskId() {
        return this.loraTaskId;
    }

    public final String getMixStyle() {
        return this.mixStyle;
    }

    public final List<ShootTogetherImgInfo> getMixedImages() {
        return this.mixedImages;
    }

    public final String getPhotoType() {
        return this.photoType;
    }

    public final Integer getPlayProgressDenominator() {
        return this.playProgressDenominator;
    }

    public final EncryptUrlModel getPreviewUrl() {
        return this.previewUrl;
    }

    public final String getPublishSchema() {
        return this.publishSchema;
    }

    public final Long getUpdateTime() {
        return this.updateTime;
    }

    public ShootTogetherPhotoInfo() {
        this("", null, 0, null, null, null, null, null);
    }

    public final void setLoraTaskId(String str) {
        this.loraTaskId = str;
    }

    public final void setMixStyle(String str) {
        this.mixStyle = str;
    }

    public final void setMixedImages(List<ShootTogetherImgInfo> list) {
        this.mixedImages = list;
    }

    public final void setPhotoType(String str) {
        this.photoType = str;
    }

    public final void setPlayProgressDenominator(Integer num) {
        this.playProgressDenominator = num;
    }

    public final void setPreviewUrl(EncryptUrlModel encryptUrlModel) {
        this.previewUrl = encryptUrlModel;
    }

    public final void setPublishSchema(String str) {
        this.publishSchema = str;
    }

    public final void setUpdateTime(Long l) {
        this.updateTime = l;
    }

    public ShootTogetherPhotoInfo(String str, List<ShootTogetherImgInfo> list, Integer num, String str2, String str3, Long l, String str4, EncryptUrlModel encryptUrlModel) {
        this.mixStyle = str;
        this.mixedImages = list;
        this.playProgressDenominator = num;
        this.publishSchema = str2;
        this.loraTaskId = str3;
        this.updateTime = l;
        this.photoType = str4;
        this.previewUrl = encryptUrlModel;
    }
}
