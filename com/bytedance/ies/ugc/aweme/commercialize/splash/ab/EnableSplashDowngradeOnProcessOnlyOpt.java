package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_splash_downgrade_on_process_only")
/* loaded from: classes21.dex */
public final class EnableSplashDowngradeOnProcessOnlyOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(69));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(68));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeInt("key_enable_splash_downgrade_on_process_only", ABManager.getInstance().getIntValue(true, "enable_splash_downgrade_on_process_only", 31744, 0));
    }
}
