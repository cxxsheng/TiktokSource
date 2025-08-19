package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fps_control_by_concentration")
/* loaded from: classes.dex */
public final class FpsControlByConcentrationExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FpsControlByConcentrationExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FpsControlByConcentrationExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FpsControlByConcentrationExp.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "fps_control_by_concentration", "com/ss/android/ugc/aweme/experiment/FpsControlByConcentrationExp", "default");
            Lazy lazy2 = FpsControlByConcentrationExp.LIZ;
            if (iLIZJ == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
