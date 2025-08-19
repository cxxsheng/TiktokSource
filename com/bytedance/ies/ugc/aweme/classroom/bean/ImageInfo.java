package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImageInfo implements Serializable {

    @SerializedName("download_list")
    public final List<ImageUrl> downloadList;

    @SerializedName("height")
    public final int height;

    @SerializedName("is_gif")
    public final boolean isGif;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<ImageUrl> urlList;

    @SerializedName("width")
    public final int width;

    public final ImageInfo copy(int i, int i2, String str, List<ImageUrl> list, boolean z, List<ImageUrl> list2) {
        return new ImageInfo(i, i2, str, list, z, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        return this.width == imageInfo.width && this.height == imageInfo.height && Intrinsics.areEqual(this.uri, imageInfo.uri) && Intrinsics.areEqual(this.urlList, imageInfo.urlList) && this.isGif == imageInfo.isGif && Intrinsics.areEqual(this.downloadList, imageInfo.downloadList);
    }

    public int hashCode() {
        int i = ((this.width * 31) + this.height) * 31;
        String str = this.uri;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<ImageUrl> list = this.urlList;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.isGif ? 1231 : 1237)) * 31;
        List<ImageUrl> list2 = this.downloadList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageInfo(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(", isGif=");
        sb.append(this.isGif);
        sb.append(", downloadList=");
        sb.append(this.downloadList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ImageUrl> getDownloadList() {
        return this.downloadList;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<ImageUrl> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isGif() {
        return this.isGif;
    }

    public ImageInfo() {
        this(0, 0, null, null, false, null);
    }

    public ImageInfo(int i, int i2, String str, List<ImageUrl> list, boolean z, List<ImageUrl> list2) {
        this.width = i;
        this.height = i2;
        this.uri = str;
        this.urlList = list;
        this.isGif = z;
        this.downloadList = list2;
    }
}
