package com.ss.android.ugc.aweme.widget;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("search_tab_accessibility_optimize")
/* loaded from: classes13.dex */
public final class SearchTabAccessibilityOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(972));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            if (((Number) LIZ.getValue()).intValue() == 1) {
                return true;
            }
            return false;
        }
        if (ABManager.getInstance().getIntValue(true, "search_tab_accessibility_optimize", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
