package com.ss.android.ugc.aweme.main.experiment;

import X.AbstractC837770Wmy;
import X.C1918840zvL;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("enable_screen_in_burn_strategy_v6_simulate_color_change")
/* loaded from: classes33.dex */
public final class SimulateColorChangeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(413));

    public static boolean LIZ() {
        AbstractC837770Wmy abstractC837770WmyLIZ;
        if (!((Boolean) LIZ.getValue()).booleanValue() || !ScreenInBurnStrategyV6Experiment.LIZ() || ((abstractC837770WmyLIZ = C1918840zvL.LIZ()) != null && !abstractC837770WmyLIZ.LIZIZ())) {
            return false;
        }
        return true;
    }
}
