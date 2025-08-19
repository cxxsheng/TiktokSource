package com.bytedance.ies.ezlist;

import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EzListPerformanceConfig {
    public final Integer LIZ;
    public final Map<Class<? extends EzViewHolder<?>>, Integer> LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public EzListPerformanceConfig() {
        this(null, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EzListPerformanceConfig)) {
            return false;
        }
        EzListPerformanceConfig ezListPerformanceConfig = (EzListPerformanceConfig) obj;
        return Intrinsics.areEqual(this.LIZ, ezListPerformanceConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, ezListPerformanceConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ezListPerformanceConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, ezListPerformanceConfig.LIZLLL) && this.LJ == ezListPerformanceConfig.LJ && this.LJFF == ezListPerformanceConfig.LJFF;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<Class<? extends EzViewHolder<?>>, Integer> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return ((((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzListPerformanceConfig(cacheViewItemCount=");
        sb.append(this.LIZ);
        sb.append(", viewPoolItemCount=");
        sb.append(this.LIZIZ);
        sb.append(", isSizeFixed=");
        sb.append(this.LIZJ);
        sb.append(", preloadCount=");
        sb.append(this.LIZLLL);
        sb.append(", enableScrollPreload=");
        sb.append(this.LJ);
        sb.append(", calculateDiffInBackground=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EzListPerformanceConfig(Boolean bool, boolean z, int i) {
        bool = (i & 4) != 0 ? null : bool;
        z = (i & 32) != 0 ? false : z;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = bool;
        this.LIZLLL = null;
        this.LJ = false;
        this.LJFF = z;
    }
}
