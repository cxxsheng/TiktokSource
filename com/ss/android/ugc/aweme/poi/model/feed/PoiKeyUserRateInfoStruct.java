package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiKeyUserRateInfoStruct implements Serializable {

    @SerializedName("backend_url")
    public final UrlModel backendUrl;

    @SerializedName("key_user_rate_list")
    public final List<Object> rateList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    @SerializedName("url_title")
    public final String urlTitle;

    public final PoiKeyUserRateInfoStruct copy(String str, List<Object> list, UrlModel urlModel, String str2, String str3) {
        return new PoiKeyUserRateInfoStruct(str, list, urlModel, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiKeyUserRateInfoStruct)) {
            return false;
        }
        PoiKeyUserRateInfoStruct poiKeyUserRateInfoStruct = (PoiKeyUserRateInfoStruct) obj;
        return Intrinsics.areEqual(this.title, poiKeyUserRateInfoStruct.title) && Intrinsics.areEqual(this.rateList, poiKeyUserRateInfoStruct.rateList) && Intrinsics.areEqual(this.backendUrl, poiKeyUserRateInfoStruct.backendUrl) && Intrinsics.areEqual(this.urlTitle, poiKeyUserRateInfoStruct.urlTitle) && Intrinsics.areEqual(this.url, poiKeyUserRateInfoStruct.url);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Object> list = this.rateList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        UrlModel urlModel = this.backendUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.urlTitle;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiKeyUserRateInfoStruct(title=");
        sb.append(this.title);
        sb.append(", rateList=");
        sb.append(this.rateList);
        sb.append(", backendUrl=");
        sb.append(this.backendUrl);
        sb.append(", urlTitle=");
        sb.append(this.urlTitle);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBackendUrl() {
        return this.backendUrl;
    }

    public final List<Object> getRateList() {
        return this.rateList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlTitle() {
        return this.urlTitle;
    }

    public PoiKeyUserRateInfoStruct() {
        this(null, null, null, null, null);
    }

    public PoiKeyUserRateInfoStruct(String str, List<Object> list, UrlModel urlModel, String str2, String str3) {
        this.title = str;
        this.rateList = list;
        this.backendUrl = urlModel;
        this.urlTitle = str2;
        this.url = str3;
    }
}
