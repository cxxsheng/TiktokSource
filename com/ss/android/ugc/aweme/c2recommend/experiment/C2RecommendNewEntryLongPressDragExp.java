package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1BMC;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_recommend_new_entry_drag_after_long_presses")
/* loaded from: classes42.dex */
public final class C2RecommendNewEntryLongPressDragExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1BMC LIZ = new C1BMC(0, 1762, 0, 0, 10, 40, 80);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(181));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(399));

    public static C1BMC LIZLLL() {
        return (C1BMC) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (LIZJ() && LIZLLL().LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZJ() && LIZLLL().LJI() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZLLL().LIZ() > 0 && ((Boolean) LIZJ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
