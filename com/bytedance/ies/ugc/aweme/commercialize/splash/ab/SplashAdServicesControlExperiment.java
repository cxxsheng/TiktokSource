package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("splash_ad_services_control")
/* loaded from: classes21.dex */
public final class SplashAdServicesControlExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(86));

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("splash_ad_services_control", ABManager.getInstance().getBooleanValue(true, "splash_ad_services_control", 31744, false));
    }
}
