package com.ss.android.ugc.aweme.basic.experiment;

import X.C547560LSt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_half_screen_tti_opt")
/* loaded from: classes17.dex */
public final class NearbyCommonHalfTTIOpt {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final TtiOPtConfig LIZ = new TtiOPtConfig(false, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(BalanceExecutionNormalLow.ID));

    public static TtiOPtConfig LIZIZ() {
        return (TtiOPtConfig) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (!C547560LSt.LIZLLL(LIZIZ().getDelayDiamondEnable(), false) && !C547560LSt.LIZLLL(LIZIZ().getDefaultDelay(), false)) {
            return false;
        }
        return true;
    }
}
