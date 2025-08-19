package com.ss.android.ugc.aweme.longervideo.landscape.home.experiment;

import X.C2294708sA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("landscape_layout_strategy_exp")
/* loaded from: classes45.dex */
public final class LandscapeLayoutStrategyExp {

    @Group(isDefault = true, value = "更多入口位置调整+面板分区调整")
    public static final C2294708sA LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        return ((C2294708sA) LIZIZ.getValue()).LJ();
    }

    static {
        new C2294708sA(false, false, false, false, false);
        LIZ = new C2294708sA(true, false, false, true, false);
        new C2294708sA(false, false, false, true, false);
        new C2294708sA(false, true, false, true, false);
        new C2294708sA(true, true, true, true, true);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(678));
    }
}
