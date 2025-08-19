package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiPageInfo implements Serializable {

    @SerializedName("default_route_url")
    public String defaultRouteUrl;

    @SerializedName("toast_content")
    public String toastContent;

    public final PoiPageInfo copy(String str, String str2) {
        return new PoiPageInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiPageInfo)) {
            return false;
        }
        PoiPageInfo poiPageInfo = (PoiPageInfo) obj;
        return Intrinsics.areEqual(this.toastContent, poiPageInfo.toastContent) && Intrinsics.areEqual(this.defaultRouteUrl, poiPageInfo.defaultRouteUrl);
    }

    public int hashCode() {
        String str = this.toastContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.defaultRouteUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiPageInfo(toastContent=");
        sb.append(this.toastContent);
        sb.append(", defaultRouteUrl=");
        sb.append(this.defaultRouteUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultRouteUrl() {
        return this.defaultRouteUrl;
    }

    public final String getToastContent() {
        return this.toastContent;
    }

    public PoiPageInfo() {
        this("", "");
    }

    public final void setDefaultRouteUrl(String str) {
        this.defaultRouteUrl = str;
    }

    public final void setToastContent(String str) {
        this.toastContent = str;
    }

    public PoiPageInfo(String str, String str2) {
        this.toastContent = str;
        this.defaultRouteUrl = str2;
    }
}
