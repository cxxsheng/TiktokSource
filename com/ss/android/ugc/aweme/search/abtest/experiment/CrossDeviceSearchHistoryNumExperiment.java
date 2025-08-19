package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("history_default_display_num")
/* loaded from: classes20.dex */
public final class CrossDeviceSearchHistoryNumExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(472));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
