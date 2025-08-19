package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedFreeRideApiConfig {
    public final Map<String, FreeRideApiConfig> configMap;

    public final FeedFreeRideApiConfig copy(Map<String, FreeRideApiConfig> map) {
        return new FeedFreeRideApiConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedFreeRideApiConfig) && Intrinsics.areEqual(this.configMap, ((FeedFreeRideApiConfig) obj).configMap);
    }

    public int hashCode() {
        Map<String, FreeRideApiConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFreeRideApiConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, FreeRideApiConfig> getConfigMap() {
        return this.configMap;
    }

    public FeedFreeRideApiConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public FeedFreeRideApiConfig(Map<String, FreeRideApiConfig> map) {
        this.configMap = map;
    }
}
