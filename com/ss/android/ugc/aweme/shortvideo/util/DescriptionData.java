package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DescriptionData implements Serializable {

    @SerializedName("ai_generated_music")
    public String aiGeneratedMusic;

    @SerializedName("aigc_info")
    public AIGCInfo aigcInfo;

    @SerializedName("edit_info")
    public long editInfo;

    @SerializedName("moment_info")
    public MomentInfo momentInfo;

    @SerializedName("product")
    public String product;

    @SerializedName("prop_list")
    public String propList;

    @SerializedName("sticker_extra_info")
    public String stickerExtraInfo;

    @SerializedName("template")
    public TemplateInfo templateInfo;

    @SerializedName("upload_duet_item")
    public String uploadDuetItem;

    @SerializedName("upload_duet_origin")
    public String uploadDuetOrigin;

    public final DescriptionData copy(String str, String str2, String str3, String str4, MomentInfo momentInfo, long j, AIGCInfo aIGCInfo, TemplateInfo templateInfo, String str5, String str6) {
        return new DescriptionData(str, str2, str3, str4, momentInfo, j, aIGCInfo, templateInfo, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DescriptionData)) {
            return false;
        }
        DescriptionData descriptionData = (DescriptionData) obj;
        return Intrinsics.areEqual(this.product, descriptionData.product) && Intrinsics.areEqual(this.propList, descriptionData.propList) && Intrinsics.areEqual(this.uploadDuetOrigin, descriptionData.uploadDuetOrigin) && Intrinsics.areEqual(this.uploadDuetItem, descriptionData.uploadDuetItem) && Intrinsics.areEqual(this.momentInfo, descriptionData.momentInfo) && this.editInfo == descriptionData.editInfo && Intrinsics.areEqual(this.aigcInfo, descriptionData.aigcInfo) && Intrinsics.areEqual(this.templateInfo, descriptionData.templateInfo) && Intrinsics.areEqual(this.stickerExtraInfo, descriptionData.stickerExtraInfo) && Intrinsics.areEqual(this.aiGeneratedMusic, descriptionData.aiGeneratedMusic);
    }

    public int hashCode() {
        String str = this.product;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.propList;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uploadDuetOrigin;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uploadDuetItem;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MomentInfo momentInfo = this.momentInfo;
        int iHashCode5 = momentInfo == null ? 0 : momentInfo.hashCode();
        long j = this.editInfo;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        AIGCInfo aIGCInfo = this.aigcInfo;
        int iHashCode6 = (i + (aIGCInfo == null ? 0 : aIGCInfo.hashCode())) * 31;
        TemplateInfo templateInfo = this.templateInfo;
        int iHashCode7 = (iHashCode6 + (templateInfo == null ? 0 : templateInfo.hashCode())) * 31;
        String str5 = this.stickerExtraInfo;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.aiGeneratedMusic;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DescriptionData(product=");
        sb.append(this.product);
        sb.append(", propList=");
        sb.append(this.propList);
        sb.append(", uploadDuetOrigin=");
        sb.append(this.uploadDuetOrigin);
        sb.append(", uploadDuetItem=");
        sb.append(this.uploadDuetItem);
        sb.append(", momentInfo=");
        sb.append(this.momentInfo);
        sb.append(", editInfo=");
        sb.append(this.editInfo);
        sb.append(", aigcInfo=");
        sb.append(this.aigcInfo);
        sb.append(", templateInfo=");
        sb.append(this.templateInfo);
        sb.append(", stickerExtraInfo=");
        sb.append(this.stickerExtraInfo);
        sb.append(", aiGeneratedMusic=");
        sb.append(this.aiGeneratedMusic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAiGeneratedMusic() {
        return this.aiGeneratedMusic;
    }

    public final AIGCInfo getAigcInfo() {
        return this.aigcInfo;
    }

    public final long getEditInfo() {
        return this.editInfo;
    }

    public final MomentInfo getMomentInfo() {
        return this.momentInfo;
    }

    public final String getProduct() {
        return this.product;
    }

    public final String getPropList() {
        return this.propList;
    }

    public final String getStickerExtraInfo() {
        return this.stickerExtraInfo;
    }

    public final TemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public final String getUploadDuetItem() {
        return this.uploadDuetItem;
    }

    public final String getUploadDuetOrigin() {
        return this.uploadDuetOrigin;
    }

    public DescriptionData() {
        this(null, null, null, null, null, 0L, null, null, null, null);
    }

    public final void setAiGeneratedMusic(String str) {
        this.aiGeneratedMusic = str;
    }

    public final void setAigcInfo(AIGCInfo aIGCInfo) {
        this.aigcInfo = aIGCInfo;
    }

    public final void setEditInfo(long j) {
        this.editInfo = j;
    }

    public final void setMomentInfo(MomentInfo momentInfo) {
        this.momentInfo = momentInfo;
    }

    public final void setProduct(String str) {
        this.product = str;
    }

    public final void setPropList(String str) {
        this.propList = str;
    }

    public final void setStickerExtraInfo(String str) {
        this.stickerExtraInfo = str;
    }

    public final void setTemplateInfo(TemplateInfo templateInfo) {
        this.templateInfo = templateInfo;
    }

    public final void setUploadDuetItem(String str) {
        this.uploadDuetItem = str;
    }

    public final void setUploadDuetOrigin(String str) {
        this.uploadDuetOrigin = str;
    }

    public DescriptionData(String str, String str2, String str3, String str4, MomentInfo momentInfo, long j, AIGCInfo aIGCInfo, TemplateInfo templateInfo, String str5, String str6) {
        this.product = str;
        this.propList = str2;
        this.uploadDuetOrigin = str3;
        this.uploadDuetItem = str4;
        this.momentInfo = momentInfo;
        this.editInfo = j;
        this.aigcInfo = aIGCInfo;
        this.templateInfo = templateInfo;
        this.stickerExtraInfo = str5;
        this.aiGeneratedMusic = str6;
    }
}
