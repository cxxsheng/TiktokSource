package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.mob;

import X.C972830bJW;
import X.C978470bSc;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TopToolEntranceFmpManager {
    public static final C972830bJW<TopToolEntranceFmpManager> LJIIIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(67));
    public final NearbyPageType LIZ;
    public volatile long LIZIZ;
    public volatile long LIZJ;
    public volatile long LIZLLL;
    public volatile long LJ;
    public volatile long LJFF;
    public volatile long LJI;
    public volatile long LJII;
    public final Lazy LJIIIIZZ;

    public TopToolEntranceFmpManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(87));
    }

    public static final void LIZ(C978470bSc c978470bSc, String str, long j, long j2) {
        if (j > 0 && j2 > 0 && j2 > j) {
            c978470bSc.LIZIZ(str, String.valueOf(j2 - j), NearbyMonitorParameterType.METRIC);
        }
    }
}
