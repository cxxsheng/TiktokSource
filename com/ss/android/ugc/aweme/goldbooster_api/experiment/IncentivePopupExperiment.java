package com.ss.android.ugc.aweme.goldbooster_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("douyinlite_luckycat_enable_standard_popup")
/* loaded from: classes19.dex */
public final class IncentivePopupExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(316));

    public static boolean LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOpen is called, abResult = ");
        Lazy lazy = LIZ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        CrashlyticsWrapper.log(4, "IncentivePopupExperiment", StringBuilderCache.release(sb));
        return ((Boolean) lazy.getValue()).booleanValue();
    }
}
