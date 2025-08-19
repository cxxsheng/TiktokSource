package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("view_draw_child_opt")
/* loaded from: classes12.dex */
public final class ViewDrawChildOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(253));
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeInt("key_view_draw_child_opt", ABManager.getInstance().getIntValue(true, "view_draw_child_opt", 31744, 0));
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(254));
        LIZIZ = lazy;
        boolean z4 = false;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if ((((Number) lazy.getValue()).intValue() & 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZLLL = z2;
        if ((((Number) lazy.getValue()).intValue() & 2) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJ = z3;
        if (z2 && z3) {
            z4 = true;
        }
        LJFF = z4;
    }
}
