package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("sampler_call_opt")
/* loaded from: classes.dex */
public final class SamplerCallOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SamplerCallOptAB$code$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.SamplerCallOptAB$code$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = SamplerCallOptAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "sampler_call_opt", "com/ss/android/ugc/aweme/experiment/SamplerCallOptAB", "default"));
        }
    });
}
