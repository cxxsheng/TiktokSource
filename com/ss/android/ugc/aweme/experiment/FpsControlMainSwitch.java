package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fps_control_switch")
/* loaded from: classes.dex */
public final class FpsControlMainSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FpsControlMainSwitch$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FpsControlMainSwitch$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FpsControlMainSwitch.LIZ;
            boolean z = false;
            int iLIZJ = c385001UvLJ.LIZJ(0, "fps_control_switch", "com/ss/android/ugc/aweme/experiment/FpsControlMainSwitch", "default");
            Lazy lazy2 = FpsControlMainSwitch.LIZ;
            if (iLIZJ > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
