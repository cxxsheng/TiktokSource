package com.bytedance.locallife.aweme.groupon.experiment;

import X.C1003480c6x;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_activity_res_opt_config")
/* loaded from: classes17.dex */
public final class ActivityResourceOptExp {

    @Group(isDefault = true, value = "对照组，不开启")
    public static final C1003480c6x LIZ;
    public static final Lazy LIZIZ;

    public static C1003480c6x LJ() {
        return (C1003480c6x) LIZIZ.getValue();
    }

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C1003480c6x(bool, bool, bool, bool, Boolean.FALSE);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(99));
    }

    public static boolean LIZ() {
        Boolean boolLIZ = LJ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(LJ().LIZIZ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Boolean boolLIZ = LJ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(LJ().LIZJ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Boolean boolLIZ = LJ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(LJ().LIZLLL(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        Boolean boolLIZ = LJ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(LJ().LJ(), bool)) {
            return true;
        }
        return false;
    }
}
