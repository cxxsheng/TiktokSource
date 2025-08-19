package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FreeRideCombineConfig {
    public final FreeRideApiConfig freeRideApiConfig;
    public final Map<String, FreeRideConfig> freeRideConfigs;

    public final FreeRideCombineConfig copy(FreeRideApiConfig freeRideApiConfig, Map<String, FreeRideConfig> map) {
        return new FreeRideCombineConfig(freeRideApiConfig, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeRideCombineConfig)) {
            return false;
        }
        FreeRideCombineConfig freeRideCombineConfig = (FreeRideCombineConfig) obj;
        return Intrinsics.areEqual(this.freeRideApiConfig, freeRideCombineConfig.freeRideApiConfig) && Intrinsics.areEqual(this.freeRideConfigs, freeRideCombineConfig.freeRideConfigs);
    }

    public int hashCode() {
        FreeRideApiConfig freeRideApiConfig = this.freeRideApiConfig;
        int iHashCode = (freeRideApiConfig == null ? 0 : freeRideApiConfig.hashCode()) * 31;
        Map<String, FreeRideConfig> map = this.freeRideConfigs;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreeRideCombineConfig(freeRideApiConfig=");
        sb.append(this.freeRideApiConfig);
        sb.append(", freeRideConfigs=");
        sb.append(this.freeRideConfigs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FreeRideApiConfig getFreeRideApiConfig() {
        return this.freeRideApiConfig;
    }

    public final Map<String, FreeRideConfig> getFreeRideConfigs() {
        return this.freeRideConfigs;
    }

    public FreeRideCombineConfig() {
        this(null, null);
    }

    public FreeRideCombineConfig(FreeRideApiConfig freeRideApiConfig, Map<String, FreeRideConfig> map) {
        this.freeRideApiConfig = freeRideApiConfig;
        this.freeRideConfigs = map;
    }
}
