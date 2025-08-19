package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_pre_pick_exp")
/* loaded from: classes.dex */
public final class FeedCachePrePickExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCachePrePickExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCachePrePickExp.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "feed_cache_pre_pick_exp", "com/ss/android/ugc/aweme/feed/cache/experiment/FeedCachePrePickExp", "default"));
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
