package com.ss.android.ugc.aweme.search.performance;

import X.C0PHQ;
import X.C1166040gL9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_performance_degradation")
/* loaded from: classes20.dex */
public final class SearchPerformanceDegradationAB {

    @Group(isDefault = true, value = "无劣化")
    public static final C1166040gL9 LIZ = new C1166040gL9();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(784));

    public static C1166040gL9 LIZIZ() {
        return (C1166040gL9) LIZIZ.getValue();
    }

    public static boolean LIZ(String module, String timing) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(timing, "timing");
        if (Intrinsics.areEqual(LIZIZ().LIZIZ(), module) && Intrinsics.areEqual(LIZIZ().LIZLLL(), timing)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String module, String timing, Runnable runnable) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LIZ(module, timing)) {
            TransmitHandler transmitHandler = C0PHQ.LIZ;
            long jLIZJ = LIZIZ().LIZJ();
            String strLIZ = LIZIZ().LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            C0PHQ.LIZ(jLIZJ, runnable, strLIZ);
            return;
        }
        runnable.run();
    }
}
