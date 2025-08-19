package com.bytedance.helios.common.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public final class CostTimeLog {
    public long cost;
    public long end;
    public String label;
    public String message;
    public Long start;

    public final CostTimeLog copy(String str, Long l, long j, String str2) {
        return new CostTimeLog(str, l, j, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CostTimeLog)) {
            return false;
        }
        CostTimeLog costTimeLog = (CostTimeLog) obj;
        return Intrinsics.areEqual(this.label, costTimeLog.label) && Intrinsics.areEqual(this.start, costTimeLog.start) && this.end == costTimeLog.end && Intrinsics.areEqual(this.message, costTimeLog.message);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Long l = this.start;
        int iHashCode2 = l != null ? l.hashCode() : 0;
        long j = this.end;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.message;
        return i + (str2 != null ? str2.hashCode() : 0);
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

    public final String getMessage() {
        return this.message;
    }

    public final Long getStart() {
        return this.start;
    }

    public String toString() {
        String strRelease;
        StringBuilder sb = new StringBuilder("(label=");
        sb.append(this.label);
        sb.append(", cost=");
        sb.append(this.cost);
        String str = this.message;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" microsecond, message=");
            sb2.append(this.message);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append(')');
        return sb.toString();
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

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStart(Long l) {
        this.start = l;
    }

    public CostTimeLog(String str, Long l, long j, String str2) {
        this.label = str;
        this.start = l;
        this.end = j;
        this.message = str2;
        if (l != null) {
            this.cost = (this.end - l.longValue()) / 1000;
        }
    }
}
