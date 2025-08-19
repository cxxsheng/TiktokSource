package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyC2CacheCardFilterConfig {

    @SerializedName("filter_card_by_key")
    public final Map<String, String> filterCardByKey;

    @SerializedName("filter_card_type_list")
    public final List<Integer> filterCardTypeList;

    public final NearbyC2CacheCardFilterConfig copy(List<Integer> list, Map<String, String> map) {
        return new NearbyC2CacheCardFilterConfig(list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyC2CacheCardFilterConfig)) {
            return false;
        }
        NearbyC2CacheCardFilterConfig nearbyC2CacheCardFilterConfig = (NearbyC2CacheCardFilterConfig) obj;
        return Intrinsics.areEqual(this.filterCardTypeList, nearbyC2CacheCardFilterConfig.filterCardTypeList) && Intrinsics.areEqual(this.filterCardByKey, nearbyC2CacheCardFilterConfig.filterCardByKey);
    }

    public int hashCode() {
        List<Integer> list = this.filterCardTypeList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.filterCardByKey;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2CacheCardFilterConfig(filterCardTypeList=");
        sb.append(this.filterCardTypeList);
        sb.append(", filterCardByKey=");
        sb.append(this.filterCardByKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getFilterCardByKey() {
        return this.filterCardByKey;
    }

    public final List<Integer> getFilterCardTypeList() {
        return this.filterCardTypeList;
    }

    public NearbyC2CacheCardFilterConfig() {
        this(null, null);
    }

    public NearbyC2CacheCardFilterConfig(List<Integer> list, Map<String, String> map) {
        this.filterCardTypeList = list;
        this.filterCardByKey = map;
    }
}
