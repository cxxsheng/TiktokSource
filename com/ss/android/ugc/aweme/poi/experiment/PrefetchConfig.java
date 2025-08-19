package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrefetchConfig {

    @SerializedName("cold_start")
    public final List<String> coldStart;

    @SerializedName("enable_default_preload")
    public final int enableDefaultPreload;

    @SerializedName("local_life")
    public final List<String> localLife;

    public final PrefetchConfig copy(int i, List<String> list, List<String> list2) {
        return new PrefetchConfig(i, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrefetchConfig)) {
            return false;
        }
        PrefetchConfig prefetchConfig = (PrefetchConfig) obj;
        return this.enableDefaultPreload == prefetchConfig.enableDefaultPreload && Intrinsics.areEqual(this.coldStart, prefetchConfig.coldStart) && Intrinsics.areEqual(this.localLife, prefetchConfig.localLife);
    }

    public int hashCode() {
        int i = this.enableDefaultPreload * 31;
        List<String> list = this.coldStart;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.localLife;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchConfig(enableDefaultPreload=");
        sb.append(this.enableDefaultPreload);
        sb.append(", coldStart=");
        sb.append(this.coldStart);
        sb.append(", localLife=");
        sb.append(this.localLife);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getColdStart() {
        return this.coldStart;
    }

    public final int getEnableDefaultPreload() {
        return this.enableDefaultPreload;
    }

    public final List<String> getLocalLife() {
        return this.localLife;
    }

    public PrefetchConfig() {
        this(1, null, null);
    }

    public PrefetchConfig(int i, List<String> list, List<String> list2) {
        this.enableDefaultPreload = i;
        this.coldStart = list;
        this.localLife = list2;
    }
}
