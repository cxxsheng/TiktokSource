package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("qcontext_lifecycle_leak_fix")
/* loaded from: classes.dex */
public final class QContextLifecycleLeakFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QContextLifecycleLeakFix$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.QContextLifecycleLeakFix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = QContextLifecycleLeakFix.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "qcontext_lifecycle_leak_fix", "com/ss/android/ugc/aweme/experiment/QContextLifecycleLeakFix", "default"));
        }
    });
}
