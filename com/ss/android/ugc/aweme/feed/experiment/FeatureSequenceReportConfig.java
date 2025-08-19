package com.ss.android.ugc.aweme.feed.experiment;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class FeatureSequenceReportConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(309));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(312));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(310));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(311));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((FeatureSequenceReportConfig$actionMaskMap$2) new Function0<Map<String, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeatureSequenceReportConfig$actionMaskMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
            Lazy lazy = FeatureSequenceReportActionMaskMap.LIZ;
            return (Map) FeatureSequenceReportActionMaskMap.LIZJ.getValue();
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
