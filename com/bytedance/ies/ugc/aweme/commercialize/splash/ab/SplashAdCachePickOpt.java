package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import X.C0UOW;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("splash_ad_cache_pick_opt")
/* loaded from: classes13.dex */
public final class SplashAdCachePickOpt {

    @Group(isDefault = true, value = "默认")
    public static final C0UOW LIZ = new C0UOW(SplashAdCachePickOptType.NONE.ordinal(), SplashAdCachePickWorkerType.BACKGROUND.ordinal());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(130));

    @JvmStatic
    public static final void LIZ() {
        C0UOW c0uow = (C0UOW) ABManager.getInstance().getValueSafely(true, "splash_ad_cache_pick_opt", 31744, C0UOW.class, LIZ);
        if (c0uow != null) {
            Lazy lazy = LIZIZ;
            ((Keva) lazy.getValue()).storeInt("key_cache_pick_opt_type", c0uow.LIZIZ());
            ((Keva) lazy.getValue()).storeInt("key_cache_pick_worker_type", c0uow.LIZJ());
        }
    }
}
