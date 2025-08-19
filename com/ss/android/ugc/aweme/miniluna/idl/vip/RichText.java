package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RichText {

    @SerializedName("is_auto_renew_tip")
    public final Boolean isAutoRenewTip;

    @SerializedName("is_download_quota_tip")
    public final Boolean isDownloadQuotaTip;

    @SerializedName("is_line_break")
    public final Boolean isLineBreak;

    @SerializedName("link")
    public final String link;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final RichText copy(String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3) {
        return new RichText(str, str2, str3, bool, bool2, bool3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RichText)) {
            return false;
        }
        RichText richText = (RichText) obj;
        return Intrinsics.areEqual(this.link, richText.link) && Intrinsics.areEqual(this.text, richText.text) && Intrinsics.areEqual(this.textColor, richText.textColor) && Intrinsics.areEqual(this.isLineBreak, richText.isLineBreak) && Intrinsics.areEqual(this.isAutoRenewTip, richText.isAutoRenewTip) && Intrinsics.areEqual(this.isDownloadQuotaTip, richText.isDownloadQuotaTip);
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isLineBreak;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isAutoRenewTip;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isDownloadQuotaTip;
        return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichText(link=");
        sb.append(this.link);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", isLineBreak=");
        sb.append(this.isLineBreak);
        sb.append(", isAutoRenewTip=");
        sb.append(this.isAutoRenewTip);
        sb.append(", isDownloadQuotaTip=");
        sb.append(this.isDownloadQuotaTip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLink() {
        return this.link;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Boolean isAutoRenewTip() {
        return this.isAutoRenewTip;
    }

    public final Boolean isDownloadQuotaTip() {
        return this.isDownloadQuotaTip;
    }

    public final Boolean isLineBreak() {
        return this.isLineBreak;
    }

    public RichText() {
        this(null, null, null, null, null, null);
    }

    public RichText(String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3) {
        this.link = str;
        this.text = str2;
        this.textColor = str3;
        this.isLineBreak = bool;
        this.isAutoRenewTip = bool2;
        this.isDownloadQuotaTip = bool3;
    }
}
