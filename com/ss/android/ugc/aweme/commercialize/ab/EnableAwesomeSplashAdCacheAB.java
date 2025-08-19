package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_awesome_splash_ad_cache")
/* loaded from: classes21.dex */
public final class EnableAwesomeSplashAdCacheAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(488));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(487));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        ((Keva) LIZ.getValue()).storeInt("key_enable_awesome_splash_ad_cache", ABManager.getInstance().getIntValue(true, "enable_awesome_splash_ad_cache", 31744, 0));
    }
}
