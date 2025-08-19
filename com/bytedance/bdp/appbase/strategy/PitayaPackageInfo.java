package com.bytedance.bdp.appbase.strategy;

import X.C912470ZkA;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PitayaPackageInfo {
    public final StrategyManager.Strategy LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final List<C912470ZkA> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PitayaPackageInfo)) {
            return false;
        }
        PitayaPackageInfo pitayaPackageInfo = (PitayaPackageInfo) obj;
        return Intrinsics.areEqual(this.LIZ, pitayaPackageInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, pitayaPackageInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, pitayaPackageInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, pitayaPackageInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, pitayaPackageInfo.LJ) && Intrinsics.areEqual(this.LJFF, pitayaPackageInfo.LJFF) && Intrinsics.areEqual(this.LJI, pitayaPackageInfo.LJI) && Intrinsics.areEqual(this.LJII, pitayaPackageInfo.LJII);
    }

    public final int hashCode() {
        StrategyManager.Strategy strategy = this.LIZ;
        int iHashCode = (strategy == null ? 0 : strategy.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C912470ZkA> list = this.LJII;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final StrategyManager.Strategy getStrategy() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaPackageInfo(strategy=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PitayaPackageInfo(StrategyManager.Strategy strategy, String str, String str2, String str3, Integer num, Integer num2, String str4, List<C912470ZkA> list) {
        this.LIZ = strategy;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str4;
        this.LJII = list;
    }
}
