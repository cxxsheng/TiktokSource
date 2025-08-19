package com.ss.android.ugc.aweme.c2recommend.landing.optimize;

import X.C1BK5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_landing_optimize_ab")
/* loaded from: classes42.dex */
public final class C2LandingOptimizeExp {

    @Group(isDefault = true, value = "线上")
    public static final C1BK5 LIZ = new C1BK5(0, 7, 5, 3, 10, 14, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(BuildConfig.VERSION_CODE));

    public static boolean LIZ() {
        if (LIZIZ().LIZLLL() > 0) {
            return true;
        }
        return false;
    }

    public static C1BK5 LIZIZ() {
        return (C1BK5) LIZIZ.getValue();
    }
}
