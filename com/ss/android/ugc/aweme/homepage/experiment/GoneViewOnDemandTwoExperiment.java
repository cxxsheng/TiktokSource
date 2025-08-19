package com.ss.android.ugc.aweme.homepage.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("gone_view_on_demand_add_view_enable_two")
/* loaded from: classes.dex */
public final class GoneViewOnDemandTwoExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.GoneViewOnDemandTwoExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getBoolean("gone_view_on_demand_add_view_enable_two_ab", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean("gone_view_on_demand_add_view_enable_two_ab", ABManager.getInstance().getBooleanValue(true, "gone_view_on_demand_add_view_enable_two", 31744, false));
    }
}
