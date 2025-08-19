package com.bytedance.ug.sdk.luckydog.api.task.pendant;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes24.dex */
public final class PendantContent {

    @SerializedName("status")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("short_text")
    public final String LIZJ;

    public final String getShortText() {
        return this.LIZJ;
    }

    public final String getStatus() {
        return this.LIZ;
    }

    public final String getText() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantContent(status=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", shortText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
