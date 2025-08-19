package com.ss.android.ugc.aweme.legoImp.task.block.strategy;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("block_bandwidth_strategy_ab")
/* loaded from: classes.dex */
public final class StrategyBandwidthAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StrategyBandwidthAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyBandwidthAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = StrategyBandwidthAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "block_bandwidth_strategy_ab", "com/ss/android/ugc/aweme/legoImp/task/block/strategy/StrategyBandwidthAB", "default"));
        }
    });
}
