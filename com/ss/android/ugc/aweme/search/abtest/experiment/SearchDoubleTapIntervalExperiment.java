package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_double_tap_interval")
/* loaded from: classes15.dex */
public final class SearchDoubleTapIntervalExperiment {
    public static final SearchDoubleTapIntervalExperiment INSTANCE = new SearchDoubleTapIntervalExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(420));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(421));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
