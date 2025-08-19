package com.bytedance.timon.network.hook.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CostTimeLog {
    public long cost;
    public long end;
    public String label;
    public Long start;

    public final CostTimeLog copy(String str, Long l, long j) {
        return new CostTimeLog(str, l, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CostTimeLog)) {
            return false;
        }
        CostTimeLog costTimeLog = (CostTimeLog) obj;
        return Intrinsics.areEqual(this.label, costTimeLog.label) && Intrinsics.areEqual(this.start, costTimeLog.start) && this.end == costTimeLog.end;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Long l = this.start;
        int iHashCode2 = (iHashCode + (l != null ? l.hashCode() : 0)) * 31;
        long j = this.end;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final long getCost() {
        return this.cost;
    }

    public final long getEnd() {
        return this.end;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Long getStart() {
        return this.start;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(label=");
        sb.append(this.label);
        sb.append(", cost=");
        sb.append(this.cost);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCost(long j) {
        this.cost = j;
    }

    public final void setEnd(long j) {
        this.end = j;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setStart(Long l) {
        this.start = l;
    }

    public CostTimeLog(String str, Long l, long j) {
        this.label = str;
        this.start = l;
        this.end = j;
        if (l != null) {
            this.cost = (this.end - l.longValue()) / 1000;
        }
    }
}
