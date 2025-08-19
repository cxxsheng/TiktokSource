package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlStruct implements Serializable {

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    public final UrlStruct copy(String str, List<String> list) {
        return new UrlStruct(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlStruct)) {
            return false;
        }
        UrlStruct urlStruct = (UrlStruct) obj;
        return Intrinsics.areEqual(this.uri, urlStruct.uri) && Intrinsics.areEqual(this.urlList, urlStruct.urlList);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlStruct(uri=");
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

    public UrlStruct() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public UrlStruct(String str, List<String> list) {
        this.uri = str;
        this.urlList = list;
    }
}
