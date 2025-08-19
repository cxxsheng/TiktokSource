package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Banner implements Serializable {

    @SerializedName("id")
    public final long bannerId;

    @SerializedName("id_str")
    public final String bannerIdStr;

    @SerializedName("button_text")
    public final String buttonText;

    @SerializedName("label")
    public final String label;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("sub_title")
    public final List<RichText> subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final RichText title;

    public final Banner copy(long j, String str, String str2, RichText richText, List<RichText> list, String str3, String str4) {
        return new Banner(j, str, str2, richText, list, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) obj;
        return this.bannerId == banner.bannerId && Intrinsics.areEqual(this.bannerIdStr, banner.bannerIdStr) && Intrinsics.areEqual(this.schema, banner.schema) && Intrinsics.areEqual(this.title, banner.title) && Intrinsics.areEqual(this.subTitle, banner.subTitle) && Intrinsics.areEqual(this.label, banner.label) && Intrinsics.areEqual(this.buttonText, banner.buttonText);
    }

    public int hashCode() {
        long j = this.bannerId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.bannerIdStr;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RichText richText = this.title;
        int iHashCode3 = (iHashCode2 + (richText == null ? 0 : richText.hashCode())) * 31;
        List<RichText> list = this.subTitle;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonText;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Banner(bannerId=");
        sb.append(this.bannerId);
        sb.append(", bannerIdStr=");
        sb.append(this.bannerIdStr);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", buttonText=");
        sb.append(this.buttonText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getBannerId() {
        return this.bannerId;
    }

    public final String getBannerIdStr() {
        return this.bannerIdStr;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final List<RichText> getSubTitle() {
        return this.subTitle;
    }

    public final RichText getTitle() {
        return this.title;
    }

    public Banner() {
        this(0L, null, null, null, null, null, null);
    }

    public Banner(long j, String str, String str2, RichText richText, List<RichText> list, String str3, String str4) {
        this.bannerId = j;
        this.bannerIdStr = str;
        this.schema = str2;
        this.title = richText;
        this.subTitle = list;
        this.label = str3;
        this.buttonText = str4;
    }
}
