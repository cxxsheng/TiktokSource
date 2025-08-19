package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("baseline_profile_enable")
/* loaded from: classes.dex */
public final class BaselineExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BaselineExperiment$currentSwitch$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BaselineExperiment$currentSwitch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "baseline_profile_enable", 31744, 0));
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
