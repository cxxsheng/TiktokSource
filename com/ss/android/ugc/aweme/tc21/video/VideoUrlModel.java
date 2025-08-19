package com.ss.android.ugc.aweme.tc21.video;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoUrlModel {

    @SerializedName("height")
    public int height;

    @SerializedName("poster_url")
    public String poster_url;

    @SerializedName("data_size")
    public long size;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_key")
    public String urlKey;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("width")
    public int width;

    public final VideoUrlModel copy(String str, List<String> list, int i, int i2, String str2, long j, String str3) {
        return new VideoUrlModel(str, list, i, i2, str2, j, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoUrlModel)) {
            return false;
        }
        VideoUrlModel videoUrlModel = (VideoUrlModel) obj;
        return Intrinsics.areEqual(this.uri, videoUrlModel.uri) && Intrinsics.areEqual(this.urlList, videoUrlModel.urlList) && this.width == videoUrlModel.width && this.height == videoUrlModel.height && Intrinsics.areEqual(this.urlKey, videoUrlModel.urlKey) && this.size == videoUrlModel.size && Intrinsics.areEqual(this.poster_url, videoUrlModel.poster_url);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.width) * 31) + this.height) * 31;
        String str2 = this.urlKey;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.size;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.poster_url;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUrlModel(uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", urlKey=");
        sb.append(this.urlKey);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", poster_url=");
        sb.append(this.poster_url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getPoster_url() {
        return this.poster_url;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrlKey() {
        return this.urlKey;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public VideoUrlModel() {
        this(null, null, 0, 0, null, 0L, null);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setPoster_url(String str) {
        this.poster_url = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrlKey(String str) {
        this.urlKey = str;
    }

    public final void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public VideoUrlModel(String str, List<String> list, int i, int i2, String str2, long j, String str3) {
        this.uri = str;
        this.urlList = list;
        this.width = i;
        this.height = i2;
        this.urlKey = str2;
        this.size = j;
        this.poster_url = str3;
    }
}
