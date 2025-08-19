package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("enable_splash_mask_hide_opt")
/* loaded from: classes24.dex */
public final class EnableSplashMaskHideOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(138));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(137));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        ((Keva) LIZ.getValue()).storeBoolean("key_enable_splash_mask_hide_opt", ABManager.getInstance().getBooleanValue(true, "enable_splash_mask_hide_opt", 31744, false));
    }
}
