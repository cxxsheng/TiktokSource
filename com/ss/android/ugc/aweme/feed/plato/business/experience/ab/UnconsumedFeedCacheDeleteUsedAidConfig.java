package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("unconsumed_feed_cache_delete_used_aid_config")
/* loaded from: classes.dex */
public final class UnconsumedFeedCacheDeleteUsedAidConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UnconsumedFeedCacheDeleteUsedAidConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteUsedAidConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = UnconsumedFeedCacheDeleteUsedAidConfig.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "unconsumed_feed_cache_delete_used_aid_config", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheDeleteUsedAidConfig", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
