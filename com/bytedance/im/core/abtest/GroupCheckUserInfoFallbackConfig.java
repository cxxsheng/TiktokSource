package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class GroupCheckUserInfoFallbackConfig {

    @SerializedName("enable_fallback")
    public boolean LIZ;

    @SerializedName("commit_limit")
    public int LIZIZ = 20;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SdkOptionsDBReconstructConfig(enableFallback=");
        sb.append(this.LIZ);
        sb.append(", commitLimit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
