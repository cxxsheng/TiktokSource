package com.ss.android.ugc.aweme.degrade.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@ABKey("feed_highperf_mode_exp")
/* loaded from: classes49.dex */
public final class FeedHighPerfModeExp {

    @Group(isDefault = true)
    public static final FeedHighPerfConfig LIZ = new FeedHighPerfConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedHighPerfModeExp$config$2) new Function0<FeedHighPerfConfig>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.FeedHighPerfModeExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FeedHighPerfConfig invoke() {
            FeedHighPerfConfig feedHighPerfConfig = (FeedHighPerfConfig) C385001Uv.LJ("ab_repo_cold_boot").LJII("feed_highperf_mode_exp", "com/ss/android/ugc/aweme/degrade/experiment/FeedHighPerfModeExp", FeedHighPerfConfig.class, FeedHighPerfModeExp.LIZ, "ExpGroup1");
            if (feedHighPerfConfig == null) {
                return new FeedHighPerfConfig();
            }
            return feedHighPerfConfig;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(346));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(347));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(345));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(349));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(348));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(344));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(350));

    public static FeedHighPerfConfig LIZ() {
        return (FeedHighPerfConfig) LIZIZ.getValue();
    }
}
