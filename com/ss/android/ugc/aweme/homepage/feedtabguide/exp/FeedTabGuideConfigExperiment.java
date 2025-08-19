package com.ss.android.ugc.aweme.homepage.feedtabguide.exp;

import X.C14EB;
import com.ss.android.ugc.aweme.expr.FeedTabGuideExperImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class FeedTabGuideConfigExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(523));

    public static C14EB LIZ() {
        return (C14EB) LIZ.getValue();
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZLLL;
        C14EB c14eb = FeedTabGuideExperImpl.LIZ;
        if (str != null && str.length() != 0) {
            Lazy lazy = FeedTabGuideExperImpl.LIZIZ;
            Integer numLIZIZ = ((C14EB) lazy.getValue()).LIZIZ();
            if ((numLIZIZ == null || numLIZIZ.intValue() != 0) && (listLIZLLL = ((C14EB) lazy.getValue()).LIZLLL()) != null) {
                return listLIZLLL.contains(str);
            }
        }
        return false;
    }
}
