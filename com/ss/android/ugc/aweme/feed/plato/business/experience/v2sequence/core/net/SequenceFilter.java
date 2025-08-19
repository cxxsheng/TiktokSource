package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceFilter {
    public final FilterConfig inFilter;
    public final FilterConfig notInFilter;

    public final SequenceFilter copy(FilterConfig filterConfig, FilterConfig filterConfig2) {
        return new SequenceFilter(filterConfig, filterConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SequenceFilter)) {
            return false;
        }
        SequenceFilter sequenceFilter = (SequenceFilter) obj;
        return Intrinsics.areEqual(this.inFilter, sequenceFilter.inFilter) && Intrinsics.areEqual(this.notInFilter, sequenceFilter.notInFilter);
    }

    public int hashCode() {
        FilterConfig filterConfig = this.inFilter;
        int iHashCode = (filterConfig == null ? 0 : filterConfig.hashCode()) * 31;
        FilterConfig filterConfig2 = this.notInFilter;
        return iHashCode + (filterConfig2 != null ? filterConfig2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SequenceFilter(inFilter=");
        sb.append(this.inFilter);
        sb.append(", notInFilter=");
        sb.append(this.notInFilter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FilterConfig getInFilter() {
        return this.inFilter;
    }

    public final FilterConfig getNotInFilter() {
        return this.notInFilter;
    }

    public SequenceFilter() {
        this(null, null);
    }

    public SequenceFilter(FilterConfig filterConfig, FilterConfig filterConfig2) {
        this.inFilter = filterConfig;
        this.notInFilter = filterConfig2;
    }
}
