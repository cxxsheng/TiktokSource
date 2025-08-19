package com.bytedance.im.core.model.metrics;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SingleNetworkMetric {
    public volatile int LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;
    public final Set<Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleNetworkMetric)) {
            return false;
        }
        SingleNetworkMetric singleNetworkMetric = (SingleNetworkMetric) obj;
        return this.LIZ == singleNetworkMetric.LIZ && this.LIZIZ == singleNetworkMetric.LIZIZ && this.LIZJ == singleNetworkMetric.LIZJ && this.LIZLLL == singleNetworkMetric.LIZLLL && Intrinsics.areEqual(this.LJ, singleNetworkMetric.LJ);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Set<Integer> set = this.LJ;
        return i + (set == null ? 0 : set.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleNetworkMetric(total=");
        sb.append(this.LIZ);
        sb.append(", success=");
        sb.append(this.LIZIZ);
        sb.append(", fail=");
        sb.append(this.LIZJ);
        sb.append(", wait=");
        sb.append(this.LIZLLL);
        sb.append(", cmdList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SingleNetworkMetric() {
        this(0, 0, 0, 0, null);
    }

    public SingleNetworkMetric(int i, int i2, int i3, int i4, Set<Integer> set) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = set;
    }
}
