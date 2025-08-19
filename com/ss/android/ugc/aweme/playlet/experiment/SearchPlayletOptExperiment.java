package com.ss.android.ugc.aweme.playlet.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_playlet_opt_experiment")
/* loaded from: classes15.dex */
public final class SearchPlayletOptExperiment {
    public static final SearchPlayletOptExperiment INSTANCE = new SearchPlayletOptExperiment();

    @Group(isDefault = true)
    public static final SearchPlayletOptConfig LIZ = new SearchPlayletOptConfig(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(392));

    public final SearchPlayletOptConfig getConfig() {
        return (SearchPlayletOptConfig) LIZIZ.getValue();
    }
}
