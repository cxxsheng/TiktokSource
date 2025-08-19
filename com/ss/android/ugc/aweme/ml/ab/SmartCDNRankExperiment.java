package com.ss.android.ugc.aweme.ml.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("smart_cdn_rank_config")
/* loaded from: classes24.dex */
public final class SmartCDNRankExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(426));

    public static SmartCDNRankMLModel LIZ() {
        return (SmartCDNRankMLModel) LIZ.getValue();
    }
}
