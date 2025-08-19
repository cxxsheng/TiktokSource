package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("network_init_opt")
/* loaded from: classes.dex */
public final class NetworkInitOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NetworkInitOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.NetworkInitOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int iLIZJ = 0;
            if (ProcessRuntime.INSTANCE.currentProcess() == 1) {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = NetworkInitOpt.LIZ;
                iLIZJ = c385001UvLJ.LIZJ(0, "network_init_opt", "com/ss/android/ugc/aweme/experiment/NetworkInitOpt", "default");
            }
            return Integer.valueOf(iLIZJ);
        }
    });
}
