package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiDetailBottomDrawer implements Serializable {

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PoiDetailBottomDrawer copy(UrlModel urlModel, String str, String str2, String str3) {
        return new PoiDetailBottomDrawer(urlModel, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDetailBottomDrawer)) {
            return false;
        }
        PoiDetailBottomDrawer poiDetailBottomDrawer = (PoiDetailBottomDrawer) obj;
        return Intrinsics.areEqual(this.iconUrl, poiDetailBottomDrawer.iconUrl) && Intrinsics.areEqual(this.title, poiDetailBottomDrawer.title) && Intrinsics.areEqual(this.subTitle, poiDetailBottomDrawer.subTitle) && Intrinsics.areEqual(this.lynxUrl, poiDetailBottomDrawer.lynxUrl);
    }

    public int hashCode() {
        UrlModel urlModel = this.iconUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lynxUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailBottomDrawer(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiDetailBottomDrawer() {
        this(null, null, null, null);
    }

    public PoiDetailBottomDrawer(UrlModel urlModel, String str, String str2, String str3) {
        this.iconUrl = urlModel;
        this.title = str;
        this.subTitle = str2;
        this.lynxUrl = str3;
    }
}
