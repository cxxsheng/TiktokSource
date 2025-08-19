package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pad_mob_optimize")
/* loaded from: classes.dex */
public final class PadMobOptimizeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PadMobOptimizeExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_api.experiment.PadMobOptimizeExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PadMobOptimizeExperiment.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("pad_mob_optimize", "com/ss/android/ugc/aweme/pad_api/experiment/PadMobOptimizeExperiment", "default", false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
