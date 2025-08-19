package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MarkwonPerformance {
    public final Long markwonCreateDuration;
    public final Long markwonParseDuration;
    public final Long markwonRenderDuration;

    /* JADX WARN: Illegal instructions before constructor call */
    public MarkwonPerformance() {
        Long l = null;
        this(l, l, l, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarkwonPerformance)) {
            return false;
        }
        MarkwonPerformance markwonPerformance = (MarkwonPerformance) obj;
        return Intrinsics.areEqual(this.markwonCreateDuration, markwonPerformance.markwonCreateDuration) && Intrinsics.areEqual(this.markwonParseDuration, markwonPerformance.markwonParseDuration) && Intrinsics.areEqual(this.markwonRenderDuration, markwonPerformance.markwonRenderDuration);
    }

    public final int hashCode() {
        Long l = this.markwonCreateDuration;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.markwonParseDuration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.markwonRenderDuration;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkwonPerformance(markwonCreateDuration=");
        sb.append(this.markwonCreateDuration);
        sb.append(", markwonParseDuration=");
        sb.append(this.markwonParseDuration);
        sb.append(", markwonRenderDuration=");
        sb.append(this.markwonRenderDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMarkwonCreateDuration() {
        return this.markwonCreateDuration;
    }

    public final Long getMarkwonParseDuration() {
        return this.markwonParseDuration;
    }

    public final Long getMarkwonRenderDuration() {
        return this.markwonRenderDuration;
    }

    public MarkwonPerformance(Long l, Long l2, Long l3) {
        this.markwonCreateDuration = l;
        this.markwonParseDuration = l2;
        this.markwonRenderDuration = l3;
    }

    public /* synthetic */ MarkwonPerformance(Long l, Long l2, Long l3, int i) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3);
    }
}
