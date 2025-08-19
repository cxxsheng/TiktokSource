package com.ss.android.ugc.aweme.miniapp.share.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class PublishTitleMarker {

    @SerializedName("start")
    public int LIZ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTitleMarker{start=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
