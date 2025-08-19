package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiImageUrlModel implements Serializable {

    @SerializedName("height")
    public int height;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final String url;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("width")
    public int width;

    public final PoiImageUrlModel copy(String str, String str2, List<String> list, int i, int i2) {
        return new PoiImageUrlModel(str, str2, list, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiImageUrlModel)) {
            return false;
        }
        PoiImageUrlModel poiImageUrlModel = (PoiImageUrlModel) obj;
        return Intrinsics.areEqual(this.url, poiImageUrlModel.url) && Intrinsics.areEqual(this.uri, poiImageUrlModel.uri) && Intrinsics.areEqual(this.urlList, poiImageUrlModel.urlList) && this.width == poiImageUrlModel.width && this.height == poiImageUrlModel.height;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.uri;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.urlList;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiImageUrlModel(url=");
        sb.append(this.url);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public PoiImageUrlModel() {
        this(null, null, null, 0, 0);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public PoiImageUrlModel(String str, String str2, List<String> list, int i, int i2) {
        this.url = str;
        this.uri = str2;
        this.urlList = list;
        this.width = i;
        this.height = i2;
    }
}
