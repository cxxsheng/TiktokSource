package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("opt_apm_traffic_opt_ab")
/* loaded from: classes14.dex */
public final class ApmTrafficOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(210));

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static void LIZIZ() {
        int iRandom;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        int i = 0;
        int intValue = ABManager.getInstance().getIntValue(true, "opt_apm_traffic_opt_ab", 31744, 0);
        int i2 = intValue >> 2;
        if (i2 == 0) {
            iRandom = 1;
        } else {
            iRandom = RangesKt___RangesKt.random(new IntRange(0, i2), Random.Default);
        }
        int i3 = intValue & 3;
        if (iRandom != 1) {
            i = 4;
        }
        int i4 = i3 + i;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("opt_apm_traffic_opt_ab", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("opt_key", i4);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("time", ABManager.getInstance().getLongValue(true, "delay_apm_traffic_time_ab", 31744, 30000L));
    }

    public static boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
