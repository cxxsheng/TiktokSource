package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_splash_trace_params_log_extra_opt")
/* loaded from: classes21.dex */
public final class SplashTraceParamsLogExtraOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(90));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(89));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("enable_splash_trace_params_log_extra_opt", ABManager.getInstance().getBooleanValue(true, "enable_splash_trace_params_log_extra_opt", 31744, false));
    }
}
