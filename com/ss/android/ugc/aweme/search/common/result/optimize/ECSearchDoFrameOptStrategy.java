package com.ss.android.ugc.aweme.search.common.result.optimize;

import X.C2069707wy;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ec_search_doframe_config")
/* loaded from: classes20.dex */
public final class ECSearchDoFrameOptStrategy {
    public static final ECSearchDoFrameOptStrategy LIZ = new ECSearchDoFrameOptStrategy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(678));

    @Group(isDefault = true, value = "Default value")
    public static final C2069707wy LIZJ = new C2069707wy(0, "");

    public static C2069707wy LIZ() {
        return (C2069707wy) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        return Intrinsics.areEqual(LIZ().LIZ(), "ec_enter_search");
    }

    public static boolean LJ() {
        return Intrinsics.areEqual(LIZ().LIZ(), "ec_search_scroll");
    }

    public static boolean LIZIZ() {
        Integer numLIZIZ = LIZ().LIZIZ();
        if (numLIZIZ == null || numLIZIZ.intValue() != 3) {
            Integer numLIZIZ2 = LIZ().LIZIZ();
            if (numLIZIZ2 != null && numLIZIZ2.intValue() == 5) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        Integer numLIZIZ = LIZ().LIZIZ();
        if (numLIZIZ == null || numLIZIZ.intValue() != 2) {
            Integer numLIZIZ2 = LIZ().LIZIZ();
            if (numLIZIZ2 != null && numLIZIZ2.intValue() == 4) {
                return true;
            }
            return false;
        }
        return true;
    }
}
