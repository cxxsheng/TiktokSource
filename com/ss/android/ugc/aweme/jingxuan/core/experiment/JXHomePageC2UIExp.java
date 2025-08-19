package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import X.C2335201GMh;
import X.C2335231GMk;
import X.C2335241GMl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@ABKey("jx_homepage_ui_double_column_card_config")
/* loaded from: classes48.dex */
public final class JXHomePageC2UIExp {

    @Group(isDefault = true, value = "线上")
    public static final C2335231GMk LIZ;
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        Integer numLIZ;
        C2335231GMk c2335231GMk = (C2335231GMk) LIZIZ.getValue();
        if (c2335231GMk != null && (numLIZ = c2335231GMk.LIZ()) != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static C2335241GMl LIZIZ() {
        C2335231GMk c2335231GMk;
        if (!LIZ() || (c2335231GMk = (C2335231GMk) LIZIZ.getValue()) == null) {
            return null;
        }
        return c2335231GMk.LIZIZ();
    }

    public static C2335241GMl LIZJ() {
        C2335231GMk c2335231GMk;
        if (!LIZ() || (c2335231GMk = (C2335231GMk) LIZIZ.getValue()) == null) {
            return null;
        }
        return c2335231GMk.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        LIZ = (C2335231GMk) callScope.getCallResult().value;
        C2335201GMh c2335201GMh = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh2 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh3 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh3.LJFF(0);
        c2335201GMh3.LIZLLL(14);
        C2335201GMh c2335201GMh4 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh4.LJFF(0);
        c2335201GMh4.LIZLLL(16);
        C2335241GMl c2335241GMl = new C2335241GMl(c2335201GMh, c2335201GMh2, 34, "#00000000", "#57000000", 13, 0, 8, 8, 8, 8, 12, 0, 4, 8, 8, 8, c2335201GMh3, c2335201GMh4, 8, 5);
        C2335201GMh c2335201GMh5 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh6 = new C2335201GMh(8, 6, 10, 10, 0);
        C2335201GMh c2335201GMh7 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh7.LJFF(0);
        c2335201GMh7.LIZLLL(14);
        C2335201GMh c2335201GMh8 = new C2335201GMh(8, 6, 10, 10, 0);
        c2335201GMh8.LJFF(0);
        c2335201GMh8.LIZLLL(16);
        C2335241GMl c2335241GMl2 = new C2335241GMl(c2335201GMh5, c2335201GMh6, 34, "#00000000", "#57000000", 13, 0, 8, 8, 8, 8, 12, 0, 4, 8, 8, 8, c2335201GMh7, c2335201GMh8, 8, 5);
        c2335241GMl2.LJIILLIIL(12);
        c2335241GMl2.LJIILJJIL(16);
        c2335241GMl2.LJIILL(16);
        c2335241GMl2.LJIILIIL(11);
        c2335241GMl2.LJIIJJI(16);
        c2335241GMl2.LJIIL(16);
        C2335201GMh c2335201GMhLIZIZ = c2335241GMl2.LIZIZ();
        if (c2335201GMhLIZIZ != null) {
            c2335201GMhLIZIZ.LJ(16);
        }
        C2335201GMh c2335201GMhLIZJ = c2335241GMl2.LIZJ();
        if (c2335201GMhLIZJ != null) {
            c2335201GMhLIZJ.LJ(16);
        }
        c2335241GMl2.LJIIJ(12);
        new C2335231GMk(1, c2335241GMl, c2335241GMl2);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(187));
    }
}
