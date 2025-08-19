package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fresco_max_entry_size_opt")
/* loaded from: classes.dex */
public final class ABFrescoMaxEntrySizeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABFrescoMaxEntrySizeOpt$opt$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.image.experiment.ABFrescoMaxEntrySizeOpt$opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ABFrescoMaxEntrySizeOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "fresco_max_entry_size_opt", "com/ss/android/ugc/aweme/image/experiment/ABFrescoMaxEntrySizeOpt", "default"));
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
