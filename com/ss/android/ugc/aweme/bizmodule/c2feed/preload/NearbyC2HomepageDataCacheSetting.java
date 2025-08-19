package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyC2HomepageDataCacheSetting {

    @SerializedName("groupon_cache_valid_time_in_hour")
    public final Long cacheValidTimeInHour;

    @SerializedName("groupon_cache_card_filter_config")
    public final NearbyC2CacheCardFilterConfig filterConfig;

    @SerializedName("groupon_transformer_cache_directly")
    public final Boolean transformerCacheDirectly;

    public final NearbyC2HomepageDataCacheSetting copy(Boolean bool, Long l, NearbyC2CacheCardFilterConfig nearbyC2CacheCardFilterConfig) {
        return new NearbyC2HomepageDataCacheSetting(bool, l, nearbyC2CacheCardFilterConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyC2HomepageDataCacheSetting)) {
            return false;
        }
        NearbyC2HomepageDataCacheSetting nearbyC2HomepageDataCacheSetting = (NearbyC2HomepageDataCacheSetting) obj;
        return Intrinsics.areEqual(this.transformerCacheDirectly, nearbyC2HomepageDataCacheSetting.transformerCacheDirectly) && Intrinsics.areEqual(this.cacheValidTimeInHour, nearbyC2HomepageDataCacheSetting.cacheValidTimeInHour) && Intrinsics.areEqual(this.filterConfig, nearbyC2HomepageDataCacheSetting.filterConfig);
    }

    public int hashCode() {
        Boolean bool = this.transformerCacheDirectly;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.cacheValidTimeInHour;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        NearbyC2CacheCardFilterConfig nearbyC2CacheCardFilterConfig = this.filterConfig;
        return iHashCode2 + (nearbyC2CacheCardFilterConfig != null ? nearbyC2CacheCardFilterConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2HomepageDataCacheSetting(transformerCacheDirectly=");
        sb.append(this.transformerCacheDirectly);
        sb.append(", cacheValidTimeInHour=");
        sb.append(this.cacheValidTimeInHour);
        sb.append(", filterConfig=");
        sb.append(this.filterConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCacheValidTimeInHour() {
        return this.cacheValidTimeInHour;
    }

    public final NearbyC2CacheCardFilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final Boolean getTransformerCacheDirectly() {
        return this.transformerCacheDirectly;
    }

    public NearbyC2HomepageDataCacheSetting() {
        this(Boolean.FALSE, 0L, null);
    }

    public NearbyC2HomepageDataCacheSetting(Boolean bool, Long l, NearbyC2CacheCardFilterConfig nearbyC2CacheCardFilterConfig) {
        this.transformerCacheDirectly = bool;
        this.cacheValidTimeInHour = l;
        this.filterConfig = nearbyC2CacheCardFilterConfig;
    }
}
