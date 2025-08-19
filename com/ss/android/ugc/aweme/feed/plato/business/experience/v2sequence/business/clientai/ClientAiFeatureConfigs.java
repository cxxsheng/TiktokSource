package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.clientai;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClientAiFeatureConfigs {
    public final Map<String, ClientAiFeatureConfig> configMap;

    public final ClientAiFeatureConfigs copy(Map<String, ClientAiFeatureConfig> map) {
        return new ClientAiFeatureConfigs(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClientAiFeatureConfigs) && Intrinsics.areEqual(this.configMap, ((ClientAiFeatureConfigs) obj).configMap);
    }

    public int hashCode() {
        Map<String, ClientAiFeatureConfig> map = this.configMap;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientAiFeatureConfigs(configMap=");
        sb.append(this.configMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, ClientAiFeatureConfig> getConfigMap() {
        return this.configMap;
    }

    public ClientAiFeatureConfigs() {
        this(null);
    }

    public ClientAiFeatureConfigs(Map<String, ClientAiFeatureConfig> map) {
        this.configMap = map;
    }
}
