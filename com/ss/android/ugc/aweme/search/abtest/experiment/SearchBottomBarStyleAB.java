package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_bottom_bar_style")
/* loaded from: classes15.dex */
public final class SearchBottomBarStyleAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(416));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(417));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LIZIZ() == 3) {
            return true;
        }
        return false;
    }
}
