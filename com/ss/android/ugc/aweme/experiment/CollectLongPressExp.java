package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("profile_collect_by_long_press")
/* loaded from: classes28.dex */
public final class CollectLongPressExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(175));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (LIZ() != 1 && LIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        if (LIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 2) {
            z3 = true;
        }
        LIZLLL = z3;
    }
}
