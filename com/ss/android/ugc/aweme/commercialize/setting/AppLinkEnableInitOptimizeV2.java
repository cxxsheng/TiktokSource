package com.ss.android.ugc.aweme.commercialize.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("applink_enable_init_optimize_v2")
/* loaded from: classes21.dex */
public final class AppLinkEnableInitOptimizeV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(497));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(496));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeInt("applink_enable_init_optimize_v2", ABManager.getInstance().getIntValue(true, "applink_enable_init_optimize_v2", 31744, 0));
    }
}
