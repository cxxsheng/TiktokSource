package com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoverUrl implements Serializable {

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    public final CoverUrl copy(String str, List<String> list) {
        return new CoverUrl(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverUrl)) {
            return false;
        }
        CoverUrl coverUrl = (CoverUrl) obj;
        return Intrinsics.areEqual(this.uri, coverUrl.uri) && Intrinsics.areEqual(this.urlList, coverUrl.urlList);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverUrl(uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public CoverUrl() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public CoverUrl(String str, List<String> list) {
        this.uri = str;
        this.urlList = list;
    }
}
