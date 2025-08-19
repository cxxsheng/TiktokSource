package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("remove_splash_ad_bridge_create")
/* loaded from: classes21.dex */
public final class RemoveSplashAdBridgeCreateAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(72));

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("remove_splash_ad_bridge_create", ABManager.getInstance().getBooleanValue(true, "remove_splash_ad_bridge_create", 31744, false));
    }
}
