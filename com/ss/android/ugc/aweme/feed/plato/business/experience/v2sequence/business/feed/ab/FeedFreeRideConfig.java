package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedFreeRideConfig {
    public final Map<String, FreeRideConfig> configMap;

    public final FeedFreeRideConfig copy(Map<String, FreeRideConfig> map) {
        return new FeedFreeRideConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedFreeRideConfig) && Intrinsics.areEqual(this.configMap, ((FeedFreeRideConfig) obj).configMap);
    }

    public int hashCode() {
        Map<String, FreeRideConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFreeRideConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, FreeRideConfig> getConfigMap() {
        return this.configMap;
    }

    public FeedFreeRideConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public FeedFreeRideConfig(Map<String, FreeRideConfig> map) {
        this.configMap = map;
    }
}
