package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("applog_launch_cache_opt")
/* loaded from: classes.dex */
public final class ApplogLaunchCacheExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ApplogLaunchCacheExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ApplogLaunchCacheExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(-1, "applog_launch_cache_opt", "com/ss/android/ugc/aweme/experiment/ApplogLaunchCacheExperiment", "default"));
        }
    });
}
