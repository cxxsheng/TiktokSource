package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("unconsumed_feed_cache_multi_feeds_config")
/* loaded from: classes.dex */
public final class UnconsumedFeedCacheMultiFeedsConfig {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((UnconsumedFeedCacheMultiFeedsConfig$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy2 = UnconsumedFeedCacheMultiFeedsConfig.LIZ;
                return Integer.valueOf(c385001UvLJ.LIZJ(0, "unconsumed_feed_cache_multi_feeds_config", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheMultiFeedsConfig", "default"));
            }
        });
        LIZ = lazy;
        boolean z2 = true;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (((Number) lazy.getValue()).intValue() != 2) {
            z2 = false;
        }
        LIZJ = z2;
    }
}
