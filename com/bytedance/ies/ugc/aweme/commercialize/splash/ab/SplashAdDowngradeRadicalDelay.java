package com.bytedance.ies.ugc.aweme.commercialize.splash.ab;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("splash_brand_downgrade_radical_delay")
/* loaded from: classes.dex */
public final class SplashAdDowngradeRadicalDelay {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplashAdDowngradeRadicalDelay$delayTime$2) new Function0<Long>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalDelay$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getLong("splash_brand_downgrade_radical_delay", 5000L));
        }
    });

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeLong("splash_brand_downgrade_radical_delay", ABManager.getInstance().getLongValue(true, "splash_brand_downgrade_radical_delay", 31744, 5000L));
    }
}
