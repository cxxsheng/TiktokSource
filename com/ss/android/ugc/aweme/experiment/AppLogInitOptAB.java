package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultPerformanceOptFlavorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("applog_init_opt_ab")
/* loaded from: classes21.dex */
public final class AppLogInitOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(600));

    @JvmStatic
    public static final void LIZJ() {
        DefaultPerformanceOptFlavorService.LJII().LIZLLL();
    }

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if ((LIZ() & 3) > 0) {
            return true;
        }
        return false;
    }
}
