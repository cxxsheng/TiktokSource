package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IconStruct implements Serializable {

    @SerializedName("url_list")
    public final List<String> urls;

    public final IconStruct copy(List<String> list) {
        return new IconStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IconStruct) && Intrinsics.areEqual(this.urls, ((IconStruct) obj).urls);
    }

    public int hashCode() {
        List<String> list = this.urls;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconStruct(urls=");
        sb.append(this.urls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    public IconStruct() {
        this(null);
    }

    public IconStruct(List<String> list) {
        this.urls = list;
    }
}
