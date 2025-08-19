package com.ss.android.ugc.aweme.detail.experiment;

import X.C1299350joA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("detail_drag_exit")
/* loaded from: classes22.dex */
public final class DetailDragExitAB {

    @Group(isDefault = true, value = "默认")
    public static final C1299350joA LIZ = new C1299350joA(false, true, false, true, 0.25f, true, true, true, false, 1.5f, 1.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS326S0000000_28.get$arr$(254));

    public static C1299350joA LIZJ() {
        return (C1299350joA) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        return LIZJ().LJFF();
    }

    public static boolean LIZ() {
        if (LIZLLL() && LIZJ().LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZLLL() && LIZJ().LJ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LIZLLL() && LIZJ().LJIIIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        if (LIZLLL() && LIZJ().LJII() && LIZJ().LJIIJ()) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        if (LIZLLL() && LIZJ().LJIIJJI()) {
            return true;
        }
        return false;
    }
}
