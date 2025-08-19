package com.ss.android.ugc.aweme.basic.experiment;

import X.C1003470c6w;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_diamond_render_opt")
/* loaded from: classes17.dex */
public final class NearbyDiamondRenderOpt {

    @Group(isDefault = true, value = "线上，不使用优化策略")
    public static final C1003470c6w LIZ;
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new C1003470c6w(bool, bool, bool, "");
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(162));
    }

    public static String LIZJ() {
        String strLIZLLL;
        if (!LIZIZ() || (strLIZLLL = ((C1003470c6w) LIZIZ.getValue()).LIZLLL()) == null) {
            return "";
        }
        return strLIZLLL;
    }

    public static boolean LIZ() {
        Lazy lazy = LIZIZ;
        Boolean boolLIZ = ((C1003470c6w) lazy.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(((C1003470c6w) lazy.getValue()).LIZIZ(), bool)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Lazy lazy = LIZIZ;
        Boolean boolLIZ = ((C1003470c6w) lazy.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && Intrinsics.areEqual(((C1003470c6w) lazy.getValue()).LIZJ(), bool)) {
            return true;
        }
        return false;
    }
}
