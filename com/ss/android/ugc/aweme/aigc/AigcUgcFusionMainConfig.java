package com.ss.android.ugc.aweme.aigc;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("tools_aigc_ugc_fusion_main_config")
/* loaded from: classes24.dex */
public final class AigcUgcFusionMainConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(BalanceExecutionNormalLow.ID));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
