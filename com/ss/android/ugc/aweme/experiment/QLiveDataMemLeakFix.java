package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("qlivedata_mem_leak_fix")
/* loaded from: classes.dex */
public final class QLiveDataMemLeakFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((QLiveDataMemLeakFix$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.QLiveDataMemLeakFix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = QLiveDataMemLeakFix.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "qlivedata_mem_leak_fix", "com/ss/android/ugc/aweme/experiment/QLiveDataMemLeakFix", "default"));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((QLiveDataMemLeakFix$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.QLiveDataMemLeakFix$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = QLiveDataMemLeakFix.LIZ;
            boolean z = true;
            if (((Number) QLiveDataMemLeakFix.LIZ.getValue()).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
