package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HistoryImageData {

    @SerializedName("image_url")
    public final String imageUrl;

    public final HistoryImageData copy(String str) {
        return new HistoryImageData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HistoryImageData) && Intrinsics.areEqual(this.imageUrl, ((HistoryImageData) obj).imageUrl);
    }

    public int hashCode() {
        String str = this.imageUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryImageData(imageUrl=");
        sb.append(this.imageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public HistoryImageData() {
        this(null);
    }

    public HistoryImageData(String str) {
        this.imageUrl = str;
    }
}
