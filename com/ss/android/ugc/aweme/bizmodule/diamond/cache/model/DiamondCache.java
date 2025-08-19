package com.ss.android.ugc.aweme.bizmodule.diamond.cache.model;

import X.C993380bqf;
import X.C993390bqg;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondCache {

    @SerializedName("cache_group")
    public C993380bqf cacheGroup;

    @SerializedName("cache_key")
    public C993390bqg cacheKeys;

    @SerializedName("cache_value")
    public NearbySettingResponse cacheValue;

    public final DiamondCache copy(C993380bqf c993380bqf, C993390bqg c993390bqg, NearbySettingResponse nearbySettingResponse) {
        return new DiamondCache(c993380bqf, c993390bqg, nearbySettingResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiamondCache)) {
            return false;
        }
        DiamondCache diamondCache = (DiamondCache) obj;
        return Intrinsics.areEqual(this.cacheGroup, diamondCache.cacheGroup) && Intrinsics.areEqual(this.cacheKeys, diamondCache.cacheKeys) && Intrinsics.areEqual(this.cacheValue, diamondCache.cacheValue);
    }

    public int hashCode() {
        C993380bqf c993380bqf = this.cacheGroup;
        int iHashCode = (c993380bqf == null ? 0 : c993380bqf.hashCode()) * 31;
        C993390bqg c993390bqg = this.cacheKeys;
        int iHashCode2 = (iHashCode + (c993390bqg == null ? 0 : c993390bqg.hashCode())) * 31;
        NearbySettingResponse nearbySettingResponse = this.cacheValue;
        return iHashCode2 + (nearbySettingResponse != null ? nearbySettingResponse.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondCache(cacheGroup=");
        sb.append(this.cacheGroup);
        sb.append(", cacheKeys=");
        sb.append(this.cacheKeys);
        sb.append(", cacheValue=");
        sb.append(this.cacheValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C993380bqf getCacheGroup() {
        return this.cacheGroup;
    }

    public final C993390bqg getCacheKeys() {
        return this.cacheKeys;
    }

    public final NearbySettingResponse getCacheValue() {
        return this.cacheValue;
    }

    public DiamondCache() {
        this(null, null, null);
    }

    public final void setCacheGroup(C993380bqf c993380bqf) {
        this.cacheGroup = c993380bqf;
    }

    public final void setCacheKeys(C993390bqg c993390bqg) {
        this.cacheKeys = c993390bqg;
    }

    public final void setCacheValue(NearbySettingResponse nearbySettingResponse) {
        this.cacheValue = nearbySettingResponse;
    }

    public DiamondCache(C993380bqf c993380bqf, C993390bqg c993390bqg, NearbySettingResponse nearbySettingResponse) {
        this.cacheGroup = c993380bqf;
        this.cacheKeys = c993390bqg;
        this.cacheValue = nearbySettingResponse;
    }
}
