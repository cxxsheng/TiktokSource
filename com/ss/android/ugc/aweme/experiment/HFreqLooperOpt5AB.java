package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("looper_monitor_opt_v5")
/* loaded from: classes.dex */
public final class HFreqLooperOpt5AB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HFreqLooperOpt5AB$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.HFreqLooperOpt5AB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = HFreqLooperOpt5AB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("looper_monitor_opt_v5", "com/ss/android/ugc/aweme/experiment/HFreqLooperOpt5AB", "default", false));
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
