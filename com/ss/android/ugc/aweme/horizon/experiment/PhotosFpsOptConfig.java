package com.ss.android.ugc.aweme.horizon.experiment;

import X.C1665100tK5;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosFpsOptConfig {

    @SerializedName("jato")
    public final boolean jatoOpt;

    @SerializedName("nita_view_config")
    public final C1665100tK5 nitaViewConfig;

    @SerializedName("page_scroll_min_gap_ms")
    public final long pageScrollMinGapMs;

    public final PhotosFpsOptConfig copy(boolean z, C1665100tK5 c1665100tK5, long j) {
        return new PhotosFpsOptConfig(z, c1665100tK5, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotosFpsOptConfig)) {
            return false;
        }
        PhotosFpsOptConfig photosFpsOptConfig = (PhotosFpsOptConfig) obj;
        return this.jatoOpt == photosFpsOptConfig.jatoOpt && Intrinsics.areEqual(this.nitaViewConfig, photosFpsOptConfig.nitaViewConfig) && this.pageScrollMinGapMs == photosFpsOptConfig.pageScrollMinGapMs;
    }

    public int hashCode() {
        int i = (this.jatoOpt ? 1231 : 1237) * 31;
        C1665100tK5 c1665100tK5 = this.nitaViewConfig;
        int iHashCode = c1665100tK5 == null ? 0 : c1665100tK5.hashCode();
        long j = this.pageScrollMinGapMs;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotosFpsOptConfig(jatoOpt=");
        sb.append(this.jatoOpt);
        sb.append(", nitaViewConfig=");
        sb.append(this.nitaViewConfig);
        sb.append(", pageScrollMinGapMs=");
        sb.append(this.pageScrollMinGapMs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getJatoOpt() {
        return this.jatoOpt;
    }

    public final C1665100tK5 getNitaViewConfig() {
        return this.nitaViewConfig;
    }

    public final long getPageScrollMinGapMs() {
        return this.pageScrollMinGapMs;
    }

    public PhotosFpsOptConfig() {
        this(false, null, -1L);
    }

    public PhotosFpsOptConfig(boolean z, C1665100tK5 c1665100tK5, long j) {
        this.jatoOpt = z;
        this.nitaViewConfig = c1665100tK5;
        this.pageScrollMinGapMs = j;
    }
}
