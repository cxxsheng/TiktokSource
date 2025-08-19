package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Benefit {

    @SerializedName("icon_url")
    public final UrlInfo iconUrl;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Benefit copy(UrlInfo urlInfo, String str, String str2) {
        return new Benefit(urlInfo, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Benefit)) {
            return false;
        }
        Benefit benefit = (Benefit) obj;
        return Intrinsics.areEqual(this.iconUrl, benefit.iconUrl) && Intrinsics.areEqual(this.title, benefit.title) && Intrinsics.areEqual(this.subTitle, benefit.subTitle);
    }

    public int hashCode() {
        UrlInfo urlInfo = this.iconUrl;
        int iHashCode = (urlInfo == null ? 0 : urlInfo.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Benefit(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlInfo getIconUrl() {
        return this.iconUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public Benefit() {
        this(null, null, null);
    }

    public Benefit(UrlInfo urlInfo, String str, String str2) {
        this.iconUrl = urlInfo;
        this.title = str;
        this.subTitle = str2;
    }
}
