package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C780310UcU;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("splash_ad_anr_detect_opt")
/* loaded from: classes21.dex */
public final class SplashAdANRDetectOpt {

    @Group(isDefault = true, value = "线上")
    public static final C780310UcU LIZ = new C780310UcU(0, 5);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(74));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(75));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(73));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        C780310UcU c780310UcU = (C780310UcU) ABManager.getInstance().getValueSafely(true, "splash_ad_anr_detect_opt", 31744, C780310UcU.class, LIZ);
        if (c780310UcU != null) {
            Lazy lazy = LIZIZ;
            ((Keva) lazy.getValue()).storeInt("key_splash_ad_anr_detect_type", c780310UcU.LIZJ());
            ((Keva) lazy.getValue()).storeInt("key_splash_ad_anr_detect_level", c780310UcU.LIZ());
        }
    }
}
