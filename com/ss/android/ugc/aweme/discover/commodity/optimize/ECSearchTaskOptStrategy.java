package com.ss.android.ugc.aweme.discover.commodity.optimize;

import X.C962500b2r;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ec_search_task_opt_config")
/* loaded from: classes17.dex */
public final class ECSearchTaskOptStrategy {
    public static final ECSearchTaskOptStrategy LIZ = new ECSearchTaskOptStrategy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(443));

    @Group(isDefault = true, value = "Default value")
    public static final C962500b2r LIZJ = new C962500b2r(0, 0, 0);

    public static boolean LIZ() {
        Integer numLIZIZ = ((C962500b2r) LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numLIZJ = ((C962500b2r) LIZIZ.getValue()).LIZJ();
        if (numLIZJ != null && numLIZJ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
