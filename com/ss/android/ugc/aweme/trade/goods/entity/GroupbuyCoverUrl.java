package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GroupbuyCoverUrl implements Serializable {

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url")
    public final String url;

    @SerializedName("url_map_with_size")
    public final UrlMapWithSize urlMapWithSize;

    public final GroupbuyCoverUrl copy(String str, String str2, UrlMapWithSize urlMapWithSize) {
        return new GroupbuyCoverUrl(str, str2, urlMapWithSize);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupbuyCoverUrl)) {
            return false;
        }
        GroupbuyCoverUrl groupbuyCoverUrl = (GroupbuyCoverUrl) obj;
        return Intrinsics.areEqual(this.uri, groupbuyCoverUrl.uri) && Intrinsics.areEqual(this.url, groupbuyCoverUrl.url) && Intrinsics.areEqual(this.urlMapWithSize, groupbuyCoverUrl.urlMapWithSize);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlMapWithSize urlMapWithSize = this.urlMapWithSize;
        return iHashCode2 + (urlMapWithSize != null ? urlMapWithSize.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupbuyCoverUrl(uri=");
        sb.append(this.uri);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", urlMapWithSize=");
        sb.append(this.urlMapWithSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final UrlMapWithSize getUrlMapWithSize() {
        return this.urlMapWithSize;
    }

    public GroupbuyCoverUrl() {
        this(null, null, null);
    }

    public GroupbuyCoverUrl(String str, String str2, UrlMapWithSize urlMapWithSize) {
        this.uri = str;
        this.url = str2;
        this.urlMapWithSize = urlMapWithSize;
    }
}
