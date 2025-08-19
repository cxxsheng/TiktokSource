package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiStoreGuideInfo implements Serializable {

    @SerializedName("desc")
    public String desc;

    @SerializedName("direction_icon_url")
    public String directionIconUrl;

    @SerializedName("guide_image_url")
    public String guideImageUrl;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final PoiStoreGuideInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new PoiStoreGuideInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiStoreGuideInfo)) {
            return false;
        }
        PoiStoreGuideInfo poiStoreGuideInfo = (PoiStoreGuideInfo) obj;
        return Intrinsics.areEqual(this.title, poiStoreGuideInfo.title) && Intrinsics.areEqual(this.desc, poiStoreGuideInfo.desc) && Intrinsics.areEqual(this.iconUrl, poiStoreGuideInfo.iconUrl) && Intrinsics.areEqual(this.schema, poiStoreGuideInfo.schema) && Intrinsics.areEqual(this.guideImageUrl, poiStoreGuideInfo.guideImageUrl) && Intrinsics.areEqual(this.directionIconUrl, poiStoreGuideInfo.directionIconUrl);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.guideImageUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.directionIconUrl;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStoreGuideInfo(title=");
        sb.append(this.title);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", guideImageUrl=");
        sb.append(this.guideImageUrl);
        sb.append(", directionIconUrl=");
        sb.append(this.directionIconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDirectionIconUrl() {
        return this.directionIconUrl;
    }

    public final String getGuideImageUrl() {
        return this.guideImageUrl;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiStoreGuideInfo() {
        this("", "", "", "", "", "");
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDirectionIconUrl(String str) {
        this.directionIconUrl = str;
    }

    public final void setGuideImageUrl(String str) {
        this.guideImageUrl = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public PoiStoreGuideInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.title = str;
        this.desc = str2;
        this.iconUrl = str3;
        this.schema = str4;
        this.guideImageUrl = str5;
        this.directionIconUrl = str6;
    }
}
