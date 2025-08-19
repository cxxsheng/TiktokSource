package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlConfig implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("width")
    public final Integer width;

    public final UrlConfig copy(List<String> list, Integer num, Integer num2) {
        return new UrlConfig(list, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlConfig)) {
            return false;
        }
        UrlConfig urlConfig = (UrlConfig) obj;
        return Intrinsics.areEqual(this.urlList, urlConfig.urlList) && Intrinsics.areEqual(this.width, urlConfig.width) && Intrinsics.areEqual(this.height, urlConfig.height);
    }

    public int hashCode() {
        List<String> list = this.urlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlConfig(urlList=");
        sb.append(this.urlList);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public UrlConfig() {
        this(null, null, null);
    }

    public UrlConfig(List<String> list, Integer num, Integer num2) {
        this.urlList = list;
        this.width = num;
        this.height = num2;
    }
}
