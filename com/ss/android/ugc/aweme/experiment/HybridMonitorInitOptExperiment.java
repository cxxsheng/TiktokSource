package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("hybrid_monitor_init_opt")
/* loaded from: classes21.dex */
public final class HybridMonitorInitOptExperiment {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS325S0000000_27.get$arr$(685));

    public static final int LIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
