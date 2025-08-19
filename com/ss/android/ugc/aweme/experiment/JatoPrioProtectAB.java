package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jato_protect_priority_exp")
/* loaded from: classes.dex */
public final class JatoPrioProtectAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JatoPrioProtectAB$priorityProtectExp$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.JatoPrioProtectAB$priorityProtectExp$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = JatoPrioProtectAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "jato_protect_priority_exp", "com/ss/android/ugc/aweme/experiment/JatoPrioProtectAB", "default"));
        }
    });
}
