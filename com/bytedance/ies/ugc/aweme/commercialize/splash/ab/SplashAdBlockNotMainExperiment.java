package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("splash_ad_block_not_main")
/* loaded from: classes21.dex */
public final class SplashAdBlockNotMainExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(77));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(76));

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeInt("splash_ad_block_not_main", ABManager.getInstance().getIntValue(true, "splash_ad_block_not_main", 31744, 0));
    }
}
