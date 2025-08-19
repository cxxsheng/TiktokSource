package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImShootShowDuoShanSetting;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StyleInfo implements Serializable {

    @SerializedName("back_image_url")
    public String backImageUrl;

    @SerializedName("cover_image_preview_url")
    public EncryptUrlModel coverImagePreviewUrl;

    @SerializedName("cover_image_url")
    public String coverImageUrl;

    @SerializedName("cover_image_url_map")
    public EncryptUrlModel coverImageUrlNew;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("show_tag")
    public String showTag;

    @SerializedName("style_id")
    public String styleId;

    @SerializedName("mix_photo_template_type")
    public String styleType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final StyleInfo copy(String str, String str2, String str3, String str4, String str5, EncryptUrlModel encryptUrlModel, EncryptUrlModel encryptUrlModel2, String str6, String str7) {
        return new StyleInfo(str, str2, str3, str4, str5, encryptUrlModel, encryptUrlModel2, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StyleInfo)) {
            return false;
        }
        StyleInfo styleInfo = (StyleInfo) obj;
        return Intrinsics.areEqual(this.title, styleInfo.title) && Intrinsics.areEqual(this.styleId, styleInfo.styleId) && Intrinsics.areEqual(this.backImageUrl, styleInfo.backImageUrl) && Intrinsics.areEqual(this.styleType, styleInfo.styleType) && Intrinsics.areEqual(this.coverImageUrl, styleInfo.coverImageUrl) && Intrinsics.areEqual(this.coverImageUrlNew, styleInfo.coverImageUrlNew) && Intrinsics.areEqual(this.coverImagePreviewUrl, styleInfo.coverImagePreviewUrl) && Intrinsics.areEqual(this.showTag, styleInfo.showTag) && Intrinsics.areEqual(this.jumpSchema, styleInfo.jumpSchema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.styleId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backImageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.styleType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverImageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EncryptUrlModel encryptUrlModel = this.coverImageUrlNew;
        int iHashCode6 = (iHashCode5 + (encryptUrlModel == null ? 0 : encryptUrlModel.hashCode())) * 31;
        EncryptUrlModel encryptUrlModel2 = this.coverImagePreviewUrl;
        int iHashCode7 = (iHashCode6 + (encryptUrlModel2 == null ? 0 : encryptUrlModel2.hashCode())) * 31;
        String str6 = this.showTag;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.jumpSchema;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StyleInfo(title=");
        sb.append(this.title);
        sb.append(", styleId=");
        sb.append(this.styleId);
        sb.append(", backImageUrl=");
        sb.append(this.backImageUrl);
        sb.append(", styleType=");
        sb.append(this.styleType);
        sb.append(", coverImageUrl=");
        sb.append(this.coverImageUrl);
        sb.append(", coverImageUrlNew=");
        sb.append(this.coverImageUrlNew);
        sb.append(", coverImagePreviewUrl=");
        sb.append(this.coverImagePreviewUrl);
        sb.append(", showTag=");
        sb.append(this.showTag);
        sb.append(", jumpSchema=");
        sb.append(this.jumpSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackImageUrl() {
        return this.backImageUrl;
    }

    public final EncryptUrlModel getCoverImagePreviewUrl() {
        return this.coverImagePreviewUrl;
    }

    public final String getCoverImageUrl() {
        return this.coverImageUrl;
    }

    public final EncryptUrlModel getCoverImageUrlNew() {
        return this.coverImageUrlNew;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getShowTag() {
        return this.showTag;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public final String getStyleType() {
        return this.styleType;
    }

    public final String getTitle() {
        return this.title;
    }

    public StyleInfo() {
        this(null, null, null, "0", null, null, null, null, null);
    }

    public final boolean showDuoShan() {
        String str;
        if (((Number) ImShootShowDuoShanSetting.LIZ.getValue()).intValue() != 1 || (str = this.showTag) == null || !Intrinsics.areEqual(str, "duoshan")) {
            return false;
        }
        return true;
    }

    public final void setBackImageUrl(String str) {
        this.backImageUrl = str;
    }

    public final void setCoverImagePreviewUrl(EncryptUrlModel encryptUrlModel) {
        this.coverImagePreviewUrl = encryptUrlModel;
    }

    public final void setCoverImageUrl(String str) {
        this.coverImageUrl = str;
    }

    public final void setCoverImageUrlNew(EncryptUrlModel encryptUrlModel) {
        this.coverImageUrlNew = encryptUrlModel;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setShowTag(String str) {
        this.showTag = str;
    }

    public final void setStyleId(String str) {
        this.styleId = str;
    }

    public final void setStyleType(String str) {
        this.styleType = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public StyleInfo(String str, String str2, String str3, String str4, String str5, EncryptUrlModel encryptUrlModel, EncryptUrlModel encryptUrlModel2, String str6, String str7) {
        this.title = str;
        this.styleId = str2;
        this.backImageUrl = str3;
        this.styleType = str4;
        this.coverImageUrl = str5;
        this.coverImageUrlNew = encryptUrlModel;
        this.coverImagePreviewUrl = encryptUrlModel2;
        this.showTag = str6;
        this.jumpSchema = str7;
    }
}
