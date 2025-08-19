package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LocalLifeGeckoSettings {

    @SerializedName("prefetch_lynx_schemas")
    public final PrefetchConfig prefetchConfig;

    public final LocalLifeGeckoSettings copy(PrefetchConfig prefetchConfig) {
        return new LocalLifeGeckoSettings(prefetchConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalLifeGeckoSettings) && Intrinsics.areEqual(this.prefetchConfig, ((LocalLifeGeckoSettings) obj).prefetchConfig);
    }

    public int hashCode() {
        PrefetchConfig prefetchConfig = this.prefetchConfig;
        if (prefetchConfig == null) {
            return 0;
        }
        return prefetchConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLifeGeckoSettings(prefetchConfig=");
        sb.append(this.prefetchConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PrefetchConfig getPrefetchConfig() {
        return this.prefetchConfig;
    }

    public LocalLifeGeckoSettings() {
        this(null);
    }

    public LocalLifeGeckoSettings(PrefetchConfig prefetchConfig) {
        this.prefetchConfig = prefetchConfig;
    }
}
