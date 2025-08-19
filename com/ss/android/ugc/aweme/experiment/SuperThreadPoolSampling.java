package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("super_thread_pool_sampling")
/* loaded from: classes.dex */
public final class SuperThreadPoolSampling {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SuperThreadPoolSampling$value$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.experiment.SuperThreadPoolSampling$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SuperThreadPoolSampling.LIZ;
            return Float.valueOf(c385001UvLJ.LIZIZ("super_thread_pool_sampling", "com/ss/android/ugc/aweme/experiment/SuperThreadPoolSampling"));
        }
    });
}
