package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("splash_ad_data_decode_opt")
/* loaded from: classes21.dex */
public final class SplashAdDataDecodeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(79));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(78));

    public static int LIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        ((Keva) LIZ.getValue()).storeInt("key_splash_ad_data_decode_opt", ABManager.getInstance().getIntValue(true, "splash_ad_data_decode_opt", 31744, 0));
    }
}
