package com.ss.android.ugc.aweme.player.ab.abs;

import X.C20041013Mv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@NoCache
@ABKey("super_resolution_strategy_v2")
/* loaded from: classes36.dex */
public final class SuperResolutionStrategyExperimentV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(744));
    public static final String LIZIZ = "First_COLD_BOOT";
    public static final int LIZJ = -1;
    public static final int LIZLLL = 1;
    public static int LJ = -1;
    public static C20041013Mv LJFF;

    public static int LIZ() {
        C20041013Mv c20041013MvLIZIZ = LIZIZ();
        if (c20041013MvLIZIZ == null) {
            return 0;
        }
        return c20041013MvLIZIZ.LJIIL;
    }

    public static C20041013Mv LIZIZ() {
        if (LJ == LIZLLL && LIZ.getValue() == null) {
            return LJFF;
        }
        return (C20041013Mv) LIZ.getValue();
    }
}
