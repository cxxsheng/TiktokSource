package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("boot_inflate_lego_opt_exp")
/* loaded from: classes.dex */
public final class BootInflateExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BootInflateExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.BootInflateExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BootInflateExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "boot_inflate_lego_opt_exp", "com/ss/android/ugc/aweme/experiment/BootInflateExperiment", "default"));
        }
    });

    @JvmStatic
    public static final boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
