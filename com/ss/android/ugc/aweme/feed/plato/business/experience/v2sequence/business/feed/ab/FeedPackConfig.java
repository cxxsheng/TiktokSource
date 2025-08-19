package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPackConfig {
    public final Map<String, SequenceConfig> configMap;

    public final FeedPackConfig copy(Map<String, SequenceConfig> map) {
        return new FeedPackConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedPackConfig) && Intrinsics.areEqual(this.configMap, ((FeedPackConfig) obj).configMap);
    }

    public int hashCode() {
        Map<String, SequenceConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPackConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, SequenceConfig> getConfigMap() {
        return this.configMap;
    }

    public FeedPackConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public FeedPackConfig(Map<String, SequenceConfig> map) {
        this.configMap = map;
    }
}
