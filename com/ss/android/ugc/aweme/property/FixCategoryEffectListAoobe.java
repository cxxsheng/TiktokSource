package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("fix_category_effect_list_aoobe")
/* loaded from: classes2.dex */
public final class FixCategoryEffectListAoobe {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(438));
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
        if (LIZ() != 1 && LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        if (LIZ() != 2 && LIZ() != 3) {
            z2 = false;
        } else {
            z2 = true;
        }
        LIZJ = z2;
        if (LIZ() == 4) {
            z3 = true;
        }
        LIZLLL = z3;
    }
}
