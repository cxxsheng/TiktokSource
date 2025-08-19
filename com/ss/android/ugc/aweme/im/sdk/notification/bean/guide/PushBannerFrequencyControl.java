package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C20536215Hh;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public final class PushBannerFrequencyControl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(626));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(163));

    public static boolean LIZ() {
        if (C20536215Hh.LIZ()) {
            if (C20536215Hh.LIZ() && OptExitPeriodShortBeat.LJ.LIZIZ() && OptExitPeriodLongBeat.LJ.LIZIZ()) {
                return true;
            }
            return false;
        }
        if (System.currentTimeMillis() - ((Keva) LIZIZ.getValue()).getLong("banner_frequency_control", 0L) > ((Number) LIZ.getValue()).longValue()) {
            return true;
        }
        return false;
    }
}
