package com.ss.android.ugc.aweme.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("launch_application_cost_opt_ab")
/* loaded from: classes.dex */
public final class LaunchApplicationCostOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchApplicationCostOptAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.LaunchApplicationCostOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = LaunchApplicationCostOptAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "launch_application_cost_opt_ab", "com/ss/android/ugc/aweme/ab/LaunchApplicationCostOptAB", "default"));
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
