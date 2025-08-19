package com.ss.android.ugc.aweme.env;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClipIllegalParamsException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreativeMonitorExperimentGetter implements CreativeMonitorExperimentEnv {
    public static final CreativeMonitorExperimentGetter LIZ = new CreativeMonitorExperimentGetter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(83));

    @Override // com.ss.android.ugc.aweme.env.CreativeMonitorExperimentEnv
    public final void LIZ(String str, NLECanvasClipIllegalParamsException throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperimentEnv creativeMonitorExperimentEnv = (CreativeMonitorExperimentEnv) LIZIZ.getValue();
        if (creativeMonitorExperimentEnv != null) {
            creativeMonitorExperimentEnv.LIZ(str, throwable);
        }
    }
}
