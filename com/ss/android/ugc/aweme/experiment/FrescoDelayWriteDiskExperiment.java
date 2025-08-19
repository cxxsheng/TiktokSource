package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fresco_delay_write_disk")
/* loaded from: classes.dex */
public final class FrescoDelayWriteDiskExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FrescoDelayWriteDiskExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FrescoDelayWriteDiskExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FrescoDelayWriteDiskExperiment.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "fresco_delay_write_disk", "com/ss/android/ugc/aweme/experiment/FrescoDelayWriteDiskExperiment", "default"));
        }
    });
}
