package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.mlvideo.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedStoreConfigConfig {
    public final Map<String, SceneStoreConfig> configMap;

    public final FeedStoreConfigConfig copy(Map<String, SceneStoreConfig> map) {
        return new FeedStoreConfigConfig(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedStoreConfigConfig) && Intrinsics.areEqual(this.configMap, ((FeedStoreConfigConfig) obj).configMap);
    }

    public int hashCode() {
        Map<String, SceneStoreConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedStoreConfigConfig(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, SceneStoreConfig> getConfigMap() {
        return this.configMap;
    }

    public FeedStoreConfigConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public FeedStoreConfigConfig(Map<String, SceneStoreConfig> map) {
        this.configMap = map;
    }
}
