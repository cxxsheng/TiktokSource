package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("profile_draft_and_private_mixed_entrance_style")
/* loaded from: classes2.dex */
public final class ProfileDraftAndPrivateEntranceExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(219));
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        LIZ();
        if (LIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (LIZ() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (LIZ() != 4) {
            z4 = false;
        }
        LJ = z4;
    }
}
