package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImageUrl implements Serializable {

    @SerializedName("url")
    public final String url;

    public final ImageUrl copy(String str) {
        return new ImageUrl(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageUrl) && Intrinsics.areEqual(this.url, ((ImageUrl) obj).url);
    }

    public int hashCode() {
        String str = this.url;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageUrl(url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getUrl() {
        return this.url;
    }

    public ImageUrl() {
        this("");
    }

    public ImageUrl(String str) {
        this.url = str;
    }
}
