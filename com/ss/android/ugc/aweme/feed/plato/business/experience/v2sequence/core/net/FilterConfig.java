package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FilterConfig {
    public final Set<String> customFilter;
    public final Map<String, Set<String>> headerFilter;
    public final Set<Integer> indexFilter;
    public final Map<String, Set<String>> queryFilter;

    public final FilterConfig copy(Map<String, ? extends Set<String>> map, Map<String, ? extends Set<String>> map2, Set<Integer> set, Set<String> set2) {
        return new FilterConfig(map, map2, set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterConfig)) {
            return false;
        }
        FilterConfig filterConfig = (FilterConfig) obj;
        return Intrinsics.areEqual(this.headerFilter, filterConfig.headerFilter) && Intrinsics.areEqual(this.queryFilter, filterConfig.queryFilter) && Intrinsics.areEqual(this.indexFilter, filterConfig.indexFilter) && Intrinsics.areEqual(this.customFilter, filterConfig.customFilter);
    }

    public int hashCode() {
        Map<String, Set<String>> map = this.headerFilter;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Set<String>> map2 = this.queryFilter;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Set<Integer> set = this.indexFilter;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.customFilter;
        return iHashCode3 + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(headerFilter=");
        sb.append(this.headerFilter);
        sb.append(", queryFilter=");
        sb.append(this.queryFilter);
        sb.append(", indexFilter=");
        sb.append(this.indexFilter);
        sb.append(", customFilter=");
        sb.append(this.customFilter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getCustomFilter() {
        return this.customFilter;
    }

    public final Map<String, Set<String>> getHeaderFilter() {
        return this.headerFilter;
    }

    public final Set<Integer> getIndexFilter() {
        return this.indexFilter;
    }

    public final Map<String, Set<String>> getQueryFilter() {
        return this.queryFilter;
    }

    public FilterConfig() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterConfig(Map<String, ? extends Set<String>> map, Map<String, ? extends Set<String>> map2, Set<Integer> set, Set<String> set2) {
        this.headerFilter = map;
        this.queryFilter = map2;
        this.indexFilter = set;
        this.customFilter = set2;
    }
}
