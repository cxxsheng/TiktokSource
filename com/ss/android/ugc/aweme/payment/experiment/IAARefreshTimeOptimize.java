package com.ss.android.ugc.aweme.payment.experiment;

import X.C1694250u56;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("iaa_refresh_time_optimize")
/* loaded from: classes28.dex */
public final class IAARefreshTimeOptimize {

    @Group(isDefault = true, value = "线上对照")
    public static final C1694250u56 LIZ = new C1694250u56();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(621));

    public static C1694250u56 LIZ() {
        return (C1694250u56) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        C1694250u56 c1694250u56LIZ = LIZ();
        if (c1694250u56LIZ != null && c1694250u56LIZ.LIZJ()) {
            return true;
        }
        C1694250u56 c1694250u56LIZ2 = LIZ();
        if (c1694250u56LIZ2 != null && c1694250u56LIZ2.LIZIZ()) {
            return true;
        }
        C1694250u56 c1694250u56LIZ3 = LIZ();
        if (c1694250u56LIZ3 != null && c1694250u56LIZ3.LIZLLL()) {
            return true;
        }
        C1694250u56 c1694250u56LIZ4 = LIZ();
        if (c1694250u56LIZ4 != null && c1694250u56LIZ4.LIZ()) {
            return true;
        }
        return false;
    }
}
