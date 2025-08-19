package com.bytedance.novel.open_novel_impl.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NovelChannelTabPreloadConfig {

    @SerializedName("enable_preload")
    public final Boolean LIZ;

    @SerializedName("enable_preload_request")
    public final Boolean LIZIZ;

    @SerializedName("enable_preload_plugin")
    public final Boolean LIZJ;

    @SerializedName("enable_preload_web")
    public final Boolean LIZLLL;

    @SerializedName("enable_preload_gecko")
    public final Boolean LJ;

    @SerializedName("enable_direct_fragment")
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelChannelTabPreloadConfig)) {
            return false;
        }
        NovelChannelTabPreloadConfig novelChannelTabPreloadConfig = (NovelChannelTabPreloadConfig) obj;
        return Intrinsics.areEqual(this.LIZ, novelChannelTabPreloadConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, novelChannelTabPreloadConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, novelChannelTabPreloadConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, novelChannelTabPreloadConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, novelChannelTabPreloadConfig.LJ) && Intrinsics.areEqual(this.LJFF, novelChannelTabPreloadConfig.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJFF;
        return iHashCode5 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelChannelTabPreloadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enablePreloadRequest=");
        sb.append(this.LIZIZ);
        sb.append(", enablePreloadPlugin=");
        sb.append(this.LIZJ);
        sb.append(", enablePreloadWeb=");
        sb.append(this.LIZLLL);
        sb.append(", enablePreloadGecko=");
        sb.append(this.LJ);
        sb.append(", enableDirectFragment=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public final Boolean LJFF() {
        return this.LIZLLL;
    }

    public NovelChannelTabPreloadConfig() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    public NovelChannelTabPreloadConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = bool5;
        this.LJFF = bool6;
    }
}
