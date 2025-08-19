package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("flower_init_experiment")
/* loaded from: classes.dex */
public final class FlowerInitExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FlowerInitExperiment$sValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FlowerInitExperiment$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FlowerInitExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "flower_init_experiment", "com/ss/android/ugc/aweme/experiment/FlowerInitExperiment", "ExpGroup2"));
        }
    });
}
