package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLogFeatureConfig {
    public final Map<String, LogFeatureProviderConfig> configMap;

    public final FeedLogFeatureConfig copy(Map<String, LogFeatureProviderConfig> map) {
        return new FeedLogFeatureConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedLogFeatureConfig) && Intrinsics.areEqual(this.configMap, ((FeedLogFeatureConfig) obj).configMap);
    }

    public int hashCode() {
        Map<String, LogFeatureProviderConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLogFeatureConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, LogFeatureProviderConfig> getConfigMap() {
        return this.configMap;
    }

    public FeedLogFeatureConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public FeedLogFeatureConfig(Map<String, LogFeatureProviderConfig> map) {
        this.configMap = map;
    }
}
