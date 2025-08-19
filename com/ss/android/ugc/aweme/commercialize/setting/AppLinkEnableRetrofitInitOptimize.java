package com.ss.android.ugc.aweme.commercialize.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("applink_enable_retrofit_init_optimize")
/* loaded from: classes21.dex */
public final class AppLinkEnableRetrofitInitOptimize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(499));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(498));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeInt("applink_enable_retrofit_init_optimize", ABManager.getInstance().getIntValue(true, "applink_enable_retrofit_init_optimize", 31744, 0));
    }
}
