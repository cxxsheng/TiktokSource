package com.ss.android.ugc.aweme.experiment;

import X.C319690CYi;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_tab_bubble_show_judge_exp")
/* loaded from: classes47.dex */
public final class HomePageTabBubbleShowJudgeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS348S0000000_50.get$arr$(321));

    @JvmStatic
    public static final boolean LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C319690CYi c319690CYi = (C319690CYi) LIZ.getValue();
        if (c319690CYi == null || !c319690CYi.LIZJ()) {
            return false;
        }
        if (c319690CYi.LIZ()) {
            return true;
        }
        Set<String> setLIZLLL = c319690CYi.LIZLLL();
        if (setLIZLLL == null || !setLIZLLL.contains(tabId)) {
            return false;
        }
        return true;
    }
}
