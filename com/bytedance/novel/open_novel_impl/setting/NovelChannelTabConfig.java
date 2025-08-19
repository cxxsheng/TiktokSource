package com.bytedance.novel.open_novel_impl.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NovelChannelTabConfig {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("page_out_time_threshold")
    public final Long LIZJ;

    @SerializedName("enable_xtab")
    public final Boolean LIZLLL;

    @SerializedName("xtab")
    public final XTabConfig LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelChannelTabConfig)) {
            return false;
        }
        NovelChannelTabConfig novelChannelTabConfig = (NovelChannelTabConfig) obj;
        return Intrinsics.areEqual(this.LIZ, novelChannelTabConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, novelChannelTabConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, novelChannelTabConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, novelChannelTabConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, novelChannelTabConfig.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        XTabConfig xTabConfig = this.LJ;
        return iHashCode4 + (xTabConfig != null ? xTabConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NovelChannelTabConfig(tabSchema=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", pageOutTimeThreshold=");
        sb.append(this.LIZJ);
        sb.append(", enableXTab=");
        sb.append(this.LIZLLL);
        sb.append(", xtabConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final XTabConfig LJ() {
        return this.LJ;
    }

    public NovelChannelTabConfig() {
        this("", "小说", Long.valueOf(PageSessionHandleDelay.DEFAULT), Boolean.FALSE, new XTabConfig());
    }

    public NovelChannelTabConfig(String str, String str2, Long l, Boolean bool, XTabConfig xTabConfig) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = bool;
        this.LJ = xTabConfig;
    }
}
