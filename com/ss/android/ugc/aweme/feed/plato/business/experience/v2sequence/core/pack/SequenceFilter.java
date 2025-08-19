package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceFilter {
    public final Set<String> containAnyFilter;
    public final Set<String> containFilter;
    public final Map<String, Set<String>> valueFilter;

    public final SequenceFilter copy(Set<String> set, Map<String, ? extends Set<String>> map, Set<String> set2) {
        return new SequenceFilter(set, map, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceFilter)) {
            return false;
        }
        SequenceFilter sequenceFilter = (SequenceFilter) obj;
        return Intrinsics.areEqual(this.containFilter, sequenceFilter.containFilter) && Intrinsics.areEqual(this.valueFilter, sequenceFilter.valueFilter) && Intrinsics.areEqual(this.containAnyFilter, sequenceFilter.containAnyFilter);
    }

    public int hashCode() {
        Set<String> set = this.containFilter;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Map<String, Set<String>> map = this.valueFilter;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Set<String> set2 = this.containAnyFilter;
        return iHashCode2 + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceFilter(containFilter=");
        sb.append(this.containFilter);
        sb.append(", valueFilter=");
        sb.append(this.valueFilter);
        sb.append(", containAnyFilter=");
        sb.append(this.containAnyFilter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getContainAnyFilter() {
        return this.containAnyFilter;
    }

    public final Set<String> getContainFilter() {
        return this.containFilter;
    }

    public final Map<String, Set<String>> getValueFilter() {
        return this.valueFilter;
    }

    public SequenceFilter() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SequenceFilter(Set<String> set, Map<String, ? extends Set<String>> map, Set<String> set2) {
        this.containFilter = set;
        this.valueFilter = map;
        this.containAnyFilter = set2;
    }
}
