package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("apm_so_load_priority")
/* loaded from: classes.dex */
public final class ApmSoloadPriorityAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ApmSoloadPriorityAB$getPriority$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ApmSoloadPriorityAB$getPriority$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ApmSoloadPriorityAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(-1, "apm_so_load_priority", "com/ss/android/ugc/aweme/experiment/ApmSoloadPriorityAB", "default"));
        }
    });
}
