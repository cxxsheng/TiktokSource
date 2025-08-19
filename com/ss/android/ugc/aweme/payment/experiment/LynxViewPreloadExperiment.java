package com.ss.android.ugc.aweme.payment.experiment;

import X.C1694690u5o;
import X.C1694800u5z;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lynx_view_preload_experiment")
/* loaded from: classes28.dex */
public final class LynxViewPreloadExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C1694690u5o LIZ = new C1694690u5o(false, "async_bind", 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(631));

    public static boolean LIZ() {
        return ((C1694690u5o) LIZIZ.getValue()).LIZIZ();
    }

    public static WorkType LIZIZ() {
        C1694800u5z c1694800u5z = WorkType.Companion;
        String value = ((C1694690u5o) LIZIZ.getValue()).LJ();
        if (value == null) {
            value = WorkType.ASYNC_BIND.getValue();
        }
        c1694800u5z.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        int iHashCode = value.hashCode();
        if (iHashCode != -1387919328) {
            if (iHashCode != 3227604) {
                if (iHashCode == 95467907 && value.equals("delay")) {
                    return WorkType.DELAY;
                }
            } else if (value.equals("idle")) {
                return WorkType.IDLE;
            }
        } else if (value.equals("async_bind")) {
            return WorkType.ASYNC_BIND;
        }
        return WorkType.DELAY;
    }
}
