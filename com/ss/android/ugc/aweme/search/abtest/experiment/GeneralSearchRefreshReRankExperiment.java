package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("general_search_refresh_rerank")
/* loaded from: classes20.dex */
public final class GeneralSearchRefreshReRankExperiment {
    public static final GeneralSearchRefreshReRankExperiment INSTANCE = new GeneralSearchRefreshReRankExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(481));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(482));

    public final boolean isOpen() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
