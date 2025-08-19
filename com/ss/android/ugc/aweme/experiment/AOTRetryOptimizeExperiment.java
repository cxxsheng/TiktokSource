package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("aot_retry_optimize_option")
/* loaded from: classes.dex */
public final class AOTRetryOptimizeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AOTRetryOptimizeExperiment$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AOTRetryOptimizeExperiment$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "aot_retry_optimize_option", 31744, 0));
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        if ((LIZ() & 8) == 8) {
            return true;
        }
        return false;
    }
}
