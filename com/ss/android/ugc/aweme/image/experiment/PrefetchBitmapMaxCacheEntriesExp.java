package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("img_prefetch_max_cache_entries")
/* loaded from: classes.dex */
public final class PrefetchBitmapMaxCacheEntriesExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PrefetchBitmapMaxCacheEntriesExp$size$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.image.experiment.PrefetchBitmapMaxCacheEntriesExp$size$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PrefetchBitmapMaxCacheEntriesExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "img_prefetch_max_cache_entries", "com/ss/android/ugc/aweme/image/experiment/PrefetchBitmapMaxCacheEntriesExp", "default"));
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
