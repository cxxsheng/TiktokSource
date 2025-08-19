package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HighLightStruct implements Serializable {

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName("subtitle_color")
    public String subtitleColor;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_color")
    public String titleColor;

    public final HighLightStruct copy(String str, String str2, String str3, String str4, String str5) {
        return new HighLightStruct(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighLightStruct)) {
            return false;
        }
        HighLightStruct highLightStruct = (HighLightStruct) obj;
        return Intrinsics.areEqual(this.title, highLightStruct.title) && Intrinsics.areEqual(this.subtitle, highLightStruct.subtitle) && Intrinsics.areEqual(this.titleColor, highLightStruct.titleColor) && Intrinsics.areEqual(this.subtitleColor, highLightStruct.subtitleColor) && Intrinsics.areEqual(this.tag, highLightStruct.tag);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tag;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighLightStruct(title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", titleColor=");
        sb.append(this.titleColor);
        sb.append(", subtitleColor=");
        sb.append(this.subtitleColor);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleColor() {
        return this.subtitleColor;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public HighLightStruct() {
        this(null, null, null, null, null);
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setSubtitleColor(String str) {
        this.subtitleColor = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleColor(String str) {
        this.titleColor = str;
    }

    public HighLightStruct(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.subtitle = str2;
        this.titleColor = str3;
        this.subtitleColor = str4;
        this.tag = str5;
    }
}
