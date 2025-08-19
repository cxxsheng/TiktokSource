package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FreeRideConfig {
    public final FilterConfig inFilter;
    public final FilterConfig notInFilter;
    public final List<ParamsInside> paramsInside;
    public final Map<String, SequenceFilter> sequenceFilter;
    public final List<String> sequenceList;
    public final Map<String, SequenceNameAlias> sequenceNameAlias;
    public final Set<String> shadowSequenceList;
    public final String url;

    public final FreeRideConfig copy(String str, List<String> list, Set<String> set, Map<String, SequenceNameAlias> map, FilterConfig filterConfig, FilterConfig filterConfig2, Map<String, SequenceFilter> map2, List<ParamsInside> list2) {
        return new FreeRideConfig(str, list, set, map, filterConfig, filterConfig2, map2, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeRideConfig)) {
            return false;
        }
        FreeRideConfig freeRideConfig = (FreeRideConfig) obj;
        return Intrinsics.areEqual(this.url, freeRideConfig.url) && Intrinsics.areEqual(this.sequenceList, freeRideConfig.sequenceList) && Intrinsics.areEqual(this.shadowSequenceList, freeRideConfig.shadowSequenceList) && Intrinsics.areEqual(this.sequenceNameAlias, freeRideConfig.sequenceNameAlias) && Intrinsics.areEqual(this.inFilter, freeRideConfig.inFilter) && Intrinsics.areEqual(this.notInFilter, freeRideConfig.notInFilter) && Intrinsics.areEqual(this.sequenceFilter, freeRideConfig.sequenceFilter) && Intrinsics.areEqual(this.paramsInside, freeRideConfig.paramsInside);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.sequenceList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Set<String> set = this.shadowSequenceList;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        Map<String, SequenceNameAlias> map = this.sequenceNameAlias;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        FilterConfig filterConfig = this.inFilter;
        int iHashCode5 = (iHashCode4 + (filterConfig == null ? 0 : filterConfig.hashCode())) * 31;
        FilterConfig filterConfig2 = this.notInFilter;
        int iHashCode6 = (iHashCode5 + (filterConfig2 == null ? 0 : filterConfig2.hashCode())) * 31;
        Map<String, SequenceFilter> map2 = this.sequenceFilter;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        List<ParamsInside> list2 = this.paramsInside;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreeRideConfig(url=");
        sb.append(this.url);
        sb.append(", sequenceList=");
        sb.append(this.sequenceList);
        sb.append(", shadowSequenceList=");
        sb.append(this.shadowSequenceList);
        sb.append(", sequenceNameAlias=");
        sb.append(this.sequenceNameAlias);
        sb.append(", inFilter=");
        sb.append(this.inFilter);
        sb.append(", notInFilter=");
        sb.append(this.notInFilter);
        sb.append(", sequenceFilter=");
        sb.append(this.sequenceFilter);
        sb.append(", paramsInside=");
        sb.append(this.paramsInside);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FilterConfig getInFilter() {
        return this.inFilter;
    }

    public final FilterConfig getNotInFilter() {
        return this.notInFilter;
    }

    public final List<ParamsInside> getParamsInside() {
        return this.paramsInside;
    }

    public final Map<String, SequenceFilter> getSequenceFilter() {
        return this.sequenceFilter;
    }

    public final List<String> getSequenceList() {
        return this.sequenceList;
    }

    public final Map<String, SequenceNameAlias> getSequenceNameAlias() {
        return this.sequenceNameAlias;
    }

    public final Set<String> getShadowSequenceList() {
        return this.shadowSequenceList;
    }

    public final String getUrl() {
        return this.url;
    }

    public FreeRideConfig() {
        this(null, null, null, null, null, null, null, null);
    }

    public FreeRideConfig(String str, List<String> list, Set<String> set, Map<String, SequenceNameAlias> map, FilterConfig filterConfig, FilterConfig filterConfig2, Map<String, SequenceFilter> map2, List<ParamsInside> list2) {
        this.url = str;
        this.sequenceList = list;
        this.shadowSequenceList = set;
        this.sequenceNameAlias = map;
        this.inFilter = filterConfig;
        this.notInFilter = filterConfig2;
        this.sequenceFilter = map2;
        this.paramsInside = list2;
    }
}
