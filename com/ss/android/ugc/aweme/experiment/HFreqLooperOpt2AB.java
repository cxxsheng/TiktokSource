package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("looper_monitor_opt_v2")
/* loaded from: classes.dex */
public final class HFreqLooperOpt2AB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HFreqLooperOpt2AB$flags$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.HFreqLooperOpt2AB$flags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = HFreqLooperOpt2AB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "looper_monitor_opt_v2", "com/ss/android/ugc/aweme/experiment/HFreqLooperOpt2AB", "ExpGroup2"));
        }
    });
}
