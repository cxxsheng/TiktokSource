package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MallCategoryTaIconUrl {

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    public final MallCategoryTaIconUrl copy(String str, List<String> list) {
        return new MallCategoryTaIconUrl(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTaIconUrl)) {
            return false;
        }
        MallCategoryTaIconUrl mallCategoryTaIconUrl = (MallCategoryTaIconUrl) obj;
        return Intrinsics.areEqual(this.uri, mallCategoryTaIconUrl.uri) && Intrinsics.areEqual(this.urlList, mallCategoryTaIconUrl.urlList);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTaIconUrl(uri=");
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

    public MallCategoryTaIconUrl() {
        this(null, null);
    }

    public MallCategoryTaIconUrl(String str, List<String> list) {
        this.uri = str;
        this.urlList = list;
    }
}
