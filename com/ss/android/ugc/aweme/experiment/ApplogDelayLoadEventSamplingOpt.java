package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("applog_delay_load_event_sampling")
/* loaded from: classes.dex */
public final class ApplogDelayLoadEventSamplingOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ApplogDelayLoadEventSamplingOpt$code$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ApplogDelayLoadEventSamplingOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "applog_delay_load_event_sampling", "com/ss/android/ugc/aweme/experiment/ApplogDelayLoadEventSamplingOpt", "default"));
        }
    });
}
