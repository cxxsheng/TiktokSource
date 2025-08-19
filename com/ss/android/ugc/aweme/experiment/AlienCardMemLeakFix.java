package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("alien_card_mem_leak_fix")
/* loaded from: classes.dex */
public final class AlienCardMemLeakFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AlienCardMemLeakFix$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.AlienCardMemLeakFix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AlienCardMemLeakFix.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "alien_card_mem_leak_fix", "com/ss/android/ugc/aweme/experiment/AlienCardMemLeakFix", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
