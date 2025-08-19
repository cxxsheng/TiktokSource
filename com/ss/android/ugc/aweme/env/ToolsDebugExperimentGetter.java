package com.ss.android.ugc.aweme.env;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class ToolsDebugExperimentGetter implements ToolsDebugExperiment {
    public static final ToolsDebugExperimentGetter LIZ = new ToolsDebugExperimentGetter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(95));

    @Override // com.ss.android.ugc.aweme.env.ToolsDebugExperiment
    public final boolean isDebug() {
        ToolsDebugExperiment toolsDebugExperiment = (ToolsDebugExperiment) LIZIZ.getValue();
        if (toolsDebugExperiment != null) {
            return toolsDebugExperiment.isDebug();
        }
        return false;
    }
}
