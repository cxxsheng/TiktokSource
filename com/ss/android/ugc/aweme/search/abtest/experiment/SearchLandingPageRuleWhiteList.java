package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1549880qKF;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_landing_page_rule_whitelist")
/* loaded from: classes26.dex */
public final class SearchLandingPageRuleWhiteList {
    public static final Lazy LIZ;
    public static final C1549880qKF LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(357));
        LIZ = lazy;
        C1549880qKF c1549880qKF = (C1549880qKF) lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(c1549880qKF, "<get-defaultValue>(...)");
        C1549880qKF c1549880qKF2 = (C1549880qKF) SettingsManager.getInstance().getValueSafely("search_landing_page_rule_whitelist", C1549880qKF.class, c1549880qKF);
        if (c1549880qKF2 != null) {
            c1549880qKF = c1549880qKF2;
        }
        LIZIZ = c1549880qKF;
    }
}
