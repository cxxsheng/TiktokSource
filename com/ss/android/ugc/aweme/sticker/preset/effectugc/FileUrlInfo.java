package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FileUrlInfo implements Serializable {

    @SerializedName("md5")
    public final String md5;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("url_type")
    public final Integer urlType;

    public final FileUrlInfo copy(String str, List<String> list, Integer num, String str2) {
        return new FileUrlInfo(str, list, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileUrlInfo)) {
            return false;
        }
        FileUrlInfo fileUrlInfo = (FileUrlInfo) obj;
        return Intrinsics.areEqual(this.uri, fileUrlInfo.uri) && Intrinsics.areEqual(this.urlList, fileUrlInfo.urlList) && Intrinsics.areEqual(this.urlType, fileUrlInfo.urlType) && Intrinsics.areEqual(this.md5, fileUrlInfo.md5);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.urlType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.md5;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileUrlInfo(uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(", urlType=");
        sb.append(this.urlType);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final Integer getUrlType() {
        return this.urlType;
    }

    public FileUrlInfo() {
        this(null, null, null, null);
    }

    public FileUrlInfo(String str, List<String> list, Integer num, String str2) {
        this.uri = str;
        this.urlList = list;
        this.urlType = num;
        this.md5 = str2;
    }
}
