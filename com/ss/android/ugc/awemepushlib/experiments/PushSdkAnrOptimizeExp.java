package com.ss.android.ugc.awemepushlib.experiments;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("push_sdk_anr_optimize")
/* loaded from: classes.dex */
public final class PushSdkAnrOptimizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PushSdkAnrOptimizeExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.awemepushlib.experiments.PushSdkAnrOptimizeExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PushSdkAnrOptimizeExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("push_sdk_anr_optimize", "com/ss/android/ugc/awemepushlib/experiments/PushSdkAnrOptimizeExp", "ExpGroup2", false));
        }
    });
}
