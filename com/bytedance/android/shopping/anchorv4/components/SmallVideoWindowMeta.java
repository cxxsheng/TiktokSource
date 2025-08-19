package com.bytedance.android.shopping.anchorv4.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SmallVideoWindowMeta implements Serializable {

    @SerializedName("video_link_url")
    public final String videoLinkUrl;

    public final SmallVideoWindowMeta copy(String str) {
        return new SmallVideoWindowMeta(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SmallVideoWindowMeta) && Intrinsics.areEqual(this.videoLinkUrl, ((SmallVideoWindowMeta) obj).videoLinkUrl);
    }

    public int hashCode() {
        String str = this.videoLinkUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallVideoWindowMeta(videoLinkUrl=");
        sb.append(this.videoLinkUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getVideoLinkUrl() {
        return this.videoLinkUrl;
    }

    public SmallVideoWindowMeta() {
        this(null);
    }

    public SmallVideoWindowMeta(String str) {
        this.videoLinkUrl = str;
    }
}
