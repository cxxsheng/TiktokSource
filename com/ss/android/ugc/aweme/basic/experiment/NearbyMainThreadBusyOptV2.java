package com.ss.android.ugc.aweme.basic.experiment;

import X.C973610bKm;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_main_thread_busy_opt_v2")
/* loaded from: classes17.dex */
public final class NearbyMainThreadBusyOptV2 {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C973610bKm LIZ;
    public static final Lazy LIZIZ;

    public static C973610bKm LJ() {
        return (C973610bKm) LIZIZ.getValue();
    }

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C973610bKm(bool, bool, bool, bool, Boolean.FALSE);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(184));
    }

    public static boolean LIZ() {
        Boolean boolLIZIZ = LJ().LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(LJ().LIZ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Boolean boolLIZIZ = LJ().LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(LJ().LJ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Boolean boolLIZIZ = LJ().LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(LJ().LIZJ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        Boolean boolLIZIZ = LJ().LIZIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(LJ().LIZLLL(), bool)) {
            return true;
        }
        return false;
    }
}
