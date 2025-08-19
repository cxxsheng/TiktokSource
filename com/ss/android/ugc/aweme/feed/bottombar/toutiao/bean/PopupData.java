package com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PopupData {

    @SerializedName("bar_image_url")
    public String barImageUrl;

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final PopupData copy(String str, String str2, String str3, String str4) {
        return new PopupData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupData)) {
            return false;
        }
        PopupData popupData = (PopupData) obj;
        return Intrinsics.areEqual(this.title, popupData.title) && Intrinsics.areEqual(this.subtitle, popupData.subtitle) && Intrinsics.areEqual(this.btnText, popupData.btnText) && Intrinsics.areEqual(this.barImageUrl, popupData.barImageUrl);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.barImageUrl;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupData(title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(", barImageUrl=");
        sb.append(this.barImageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBarImageUrl() {
        return this.barImageUrl;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public PopupData() {
        this(null, null, null, null);
    }

    public final void setBarImageUrl(String str) {
        this.barImageUrl = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public PopupData(String str, String str2, String str3, String str4) {
        this.title = str;
        this.subtitle = str2;
        this.btnText = str3;
        this.barImageUrl = str4;
    }
}
