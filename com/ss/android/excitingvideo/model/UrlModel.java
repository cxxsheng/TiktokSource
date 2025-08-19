package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlModel {

    @SerializedName("uri")
    public final String uri;

    @SerializedName("url_list")
    public final List<String> urlList;

    public final UrlModel copy(List<String> list, String str) {
        return new UrlModel(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlModel)) {
            return false;
        }
        UrlModel urlModel = (UrlModel) obj;
        return Intrinsics.areEqual(this.urlList, urlModel.urlList) && Intrinsics.areEqual(this.uri, urlModel.uri);
    }

    public int hashCode() {
        List<String> list = this.urlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.uri;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlModel(urlList=");
        sb.append(this.urlList);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public UrlModel() {
        this(null, null);
    }

    public UrlModel(List<String> list, String str) {
        this.urlList = list;
        this.uri = str;
    }
}
