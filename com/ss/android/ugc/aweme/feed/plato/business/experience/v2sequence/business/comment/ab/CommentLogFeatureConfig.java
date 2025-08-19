package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.comment.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentLogFeatureConfig {
    public final Map<String, LogFeatureProviderConfig> configMap;

    public final CommentLogFeatureConfig copy(Map<String, LogFeatureProviderConfig> map) {
        return new CommentLogFeatureConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommentLogFeatureConfig) && Intrinsics.areEqual(this.configMap, ((CommentLogFeatureConfig) obj).configMap);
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
        sb.append("CommentLogFeatureConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, LogFeatureProviderConfig> getConfigMap() {
        return this.configMap;
    }

    public CommentLogFeatureConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommentLogFeatureConfig(Map<String, LogFeatureProviderConfig> map) {
        this.configMap = map;
    }
}
