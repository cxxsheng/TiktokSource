package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("img_prefetch_max_eviction_queue_multiple")
/* loaded from: classes.dex */
public final class PrefetchBitmapMaxEvictionQueueSizeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PrefetchBitmapMaxEvictionQueueSizeExp$multiple$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.image.experiment.PrefetchBitmapMaxEvictionQueueSizeExp$multiple$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PrefetchBitmapMaxEvictionQueueSizeExp.LIZ;
            return Float.valueOf(c385001UvLJ.LIZIZ("img_prefetch_max_eviction_queue_multiple", "com/ss/android/ugc/aweme/image/experiment/PrefetchBitmapMaxEvictionQueueSizeExp"));
        }
    });

    public static float LIZ() {
        return ((Number) LIZ.getValue()).floatValue();
    }
}
