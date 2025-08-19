package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fps_control_force_power_mode")
/* loaded from: classes.dex */
public final class FpsForcePowerModeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FpsForcePowerModeExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.FpsForcePowerModeExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (((Number) FpsForcePowerModeExp.LIZIZ.getValue()).intValue() > -1) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FpsForcePowerModeExp$powerMode$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FpsForcePowerModeExp$powerMode$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FpsForcePowerModeExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(-1, "fps_control_force_power_mode", "com/ss/android/ugc/aweme/experiment/FpsForcePowerModeExp", "default"));
        }
    });
}
