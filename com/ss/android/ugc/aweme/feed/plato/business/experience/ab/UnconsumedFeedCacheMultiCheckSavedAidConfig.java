package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("unconsumed_feed_cache_multi_check_saved_config")
/* loaded from: classes.dex */
public final class UnconsumedFeedCacheMultiCheckSavedAidConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UnconsumedFeedCacheMultiCheckSavedAidConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiCheckSavedAidConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = UnconsumedFeedCacheMultiCheckSavedAidConfig.LIZ;
            boolean z = true;
            if (c385001UvLJ.LIZJ(1, "unconsumed_feed_cache_multi_check_saved_config", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheMultiCheckSavedAidConfig", "default") <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
