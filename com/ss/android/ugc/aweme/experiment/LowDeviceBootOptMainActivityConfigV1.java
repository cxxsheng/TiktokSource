package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("low_device_boot_opt_main_config_v1")
/* loaded from: classes.dex */
public final class LowDeviceBootOptMainActivityConfigV1 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LowDeviceBootOptMainActivityConfigV1$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LowDeviceBootOptMainActivityConfigV1$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = LowDeviceBootOptMainActivityConfigV1.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "low_device_boot_opt_main_config_v1", "com/ss/android/ugc/aweme/experiment/LowDeviceBootOptMainActivityConfigV1", "default"));
        }
    });

    public static boolean LIZ(int i) {
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
