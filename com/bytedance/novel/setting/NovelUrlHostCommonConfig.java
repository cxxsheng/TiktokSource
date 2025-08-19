package com.bytedance.novel.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NovelUrlHostCommonConfig {

    @SerializedName("url_host")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NovelUrlHostCommonConfig) && Intrinsics.areEqual(this.LIZ, ((NovelUrlHostCommonConfig) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelUrlHostCommonConfig(urlHost=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public NovelUrlHostCommonConfig() {
        this("api.fanqiesdk.com");
    }

    public NovelUrlHostCommonConfig(String str) {
        this.LIZ = str;
    }
}
