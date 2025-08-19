package com.ss.android.ugc.aweme.basic.experiment;

import X.C1016540cS1;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_undertake_refine_opt_precise")
/* loaded from: classes17.dex */
public final class NearbyUnderTakeRefineOpt {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C1016540cS1 LIZ;
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C1016540cS1(bool, bool, bool);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(187));
    }

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        Boolean boolLIZIZ = ((C1016540cS1) lazy.getValue()).LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(((C1016540cS1) lazy.getValue()).LIZ(), bool)) {
            return true;
        }
        return false;
    }
}
