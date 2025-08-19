package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("profile_collect_sure_exp")
/* loaded from: classes33.dex */
public final class ProfileCollectSureExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(283));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(284));
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    public static int LIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (LIZ() != 1 && LIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        LIZJ = z;
        if (LIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZLLL = z2;
        if (LIZ() != 3 && LIZ() != 4) {
            z3 = false;
        } else {
            z3 = true;
        }
        LJ = z3;
        if (LIZ() == 3) {
            z4 = true;
        }
        LJFF = z4;
    }
}
