package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("img_split_prefetch_cache")
/* loaded from: classes.dex */
public final class BitmapSplitPrefetchCacheExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BitmapSplitPrefetchCacheExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.image.experiment.BitmapSplitPrefetchCacheExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = BitmapSplitPrefetchCacheExp.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("img_split_prefetch_cache", "com/ss/android/ugc/aweme/image/experiment/BitmapSplitPrefetchCacheExp", "default", false));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
