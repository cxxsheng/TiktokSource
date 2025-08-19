package com.bytedance.im.core.report;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MonitorInfoAll {
    public MonitorInfo LIZ;
    public MonitorInfo LIZIZ;
    public long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MonitorInfoAll)) {
            return false;
        }
        MonitorInfoAll monitorInfoAll = (MonitorInfoAll) obj;
        return Intrinsics.areEqual(this.LIZ, monitorInfoAll.LIZ) && Intrinsics.areEqual(this.LIZIZ, monitorInfoAll.LIZIZ) && this.LIZJ == monitorInfoAll.LIZJ;
    }

    public final int hashCode() {
        MonitorInfo monitorInfo = this.LIZ;
        int iHashCode = (monitorInfo == null ? 0 : monitorInfo.hashCode()) * 31;
        MonitorInfo monitorInfo2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (monitorInfo2 != null ? monitorInfo2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorInfoAll(recentInfo=");
        sb.append(this.LIZ);
        sb.append(", cmdInfo=");
        sb.append(this.LIZIZ);
        sb.append(", realAllDuration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MonitorInfoAll() {
        this(null, null, 0L);
    }

    public MonitorInfoAll(MonitorInfo monitorInfo, MonitorInfo monitorInfo2, long j) {
        this.LIZ = monitorInfo;
        this.LIZIZ = monitorInfo2;
        this.LIZJ = j;
    }
}
