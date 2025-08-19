package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_splash_npth_tag")
/* loaded from: classes21.dex */
public final class EnableSplashNpthTag {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(71));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(70));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("enable_splash_npth_tag", ABManager.getInstance().getBooleanValue(true, "enable_splash_npth_tag", 31744, true));
    }
}
