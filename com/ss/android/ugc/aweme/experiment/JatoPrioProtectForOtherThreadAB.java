package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jato_prio_protect_other_thread_exp")
/* loaded from: classes.dex */
public final class JatoPrioProtectForOtherThreadAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JatoPrioProtectForOtherThreadAB$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.JatoPrioProtectForOtherThreadAB$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = JatoPrioProtectForOtherThreadAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("jato_prio_protect_other_thread_exp", "com/ss/android/ugc/aweme/experiment/JatoPrioProtectForOtherThreadAB", "default", false));
        }
    });
}
