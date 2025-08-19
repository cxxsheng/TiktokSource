package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("launch_so_load_monitor")
/* loaded from: classes.dex */
public final class LaunchSoLoadMonitorExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchSoLoadMonitorExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchSoLoadMonitorExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("launch_so_load_monitor_repo");
            Lazy lazy = LaunchSoLoadMonitorExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "launch_so_load_monitor", "com/ss/android/ugc/aweme/experiment/LaunchSoLoadMonitorExperiment", "default"));
        }
    });

    public static boolean LIZ(int i) {
        if (i == 0) {
            if (i == ((Number) LIZ.getValue()).intValue()) {
                return true;
            }
            return false;
        }
        if ((((Number) LIZ.getValue()).intValue() & i) == i) {
            return true;
        }
        return false;
    }
}
