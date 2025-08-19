package com.ss.android.ugc.aweme.feed.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("gone_view_on_demand_add_view_enable_x2c")
/* loaded from: classes13.dex */
public final class GoneViewOnDemandX2CExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(557));
    public static boolean LIZIZ;

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean("gone_view_on_demand_add_view_enable_x2c_ab", ABManager.getInstance().getBooleanValue(true, "gone_view_on_demand_add_view_enable_x2c", 31744, false));
    }
}
