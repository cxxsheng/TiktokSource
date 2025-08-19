package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("enable_fresco_lazy")
/* loaded from: classes21.dex */
public final class EnableFrescoLazyExperiment {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(642));

    public static final int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }
}
