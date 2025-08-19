package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C0CYH;
import X.C1BLT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_recommend_entry_weak_ab")
/* loaded from: classes42.dex */
public final class C2RecommendEntryWeakAB {

    @Group(isDefault = true, value = "线上")
    public static final C1BLT LIZ = new C1BLT(0, 7.0f, 0, 10, 0, null, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(179));

    public static boolean LIZ() {
        if (LIZIZ().LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static C1BLT LIZIZ() {
        return (C1BLT) LIZIZ.getValue();
    }

    public static C0CYH LIZJ() {
        if (LIZ()) {
            return LIZIZ().LJI();
        }
        return null;
    }

    public static boolean LIZLLL() {
        C0CYH c0cyhLJI;
        Integer numLIZJ;
        if (!LIZ() || (c0cyhLJI = LIZIZ().LJI()) == null || (numLIZJ = c0cyhLJI.LIZJ()) == null || numLIZJ.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
