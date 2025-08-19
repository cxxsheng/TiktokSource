package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("thin_memory_leak_fix")
/* loaded from: classes.dex */
public final class ThinMemoryLeakFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ThinMemoryLeakFix$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ThinMemoryLeakFix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ThinMemoryLeakFix.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "thin_memory_leak_fix", "com/ss/android/ugc/aweme/experiment/ThinMemoryLeakFix", "default") == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
