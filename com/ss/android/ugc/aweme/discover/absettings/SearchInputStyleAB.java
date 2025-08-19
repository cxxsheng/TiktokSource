package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ecommerce_search_bar_ui_opt")
/* loaded from: classes20.dex */
public final class SearchInputStyleAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(101));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ(enterFrom)) {
            if (LIZ() == 2 || LIZ() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ(enterFrom) && LIZ() != 0) {
            return false;
        }
        return true;
    }

    public static boolean LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ(enterFrom)) {
            if (LIZ() == 1 || LIZ() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ(enterFrom)) {
            if (LIZ() == 2 || LIZ() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(String enterFrom) {
        List<String> enterFrom2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SearchBarBorder searchBarBorder = SearchInputStyleConfig.LIZ;
        SearchBarBorder searchBarBorder2 = (SearchBarBorder) SearchInputStyleConfig.LIZIZ.getValue();
        if (searchBarBorder2 != null && (enterFrom2 = searchBarBorder2.getEnterFrom()) != null && enterFrom2.contains(enterFrom)) {
            return true;
        }
        return false;
    }
}
