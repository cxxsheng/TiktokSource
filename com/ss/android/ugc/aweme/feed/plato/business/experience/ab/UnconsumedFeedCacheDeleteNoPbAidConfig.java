package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("unconsumed_feed_cache_delete_no_pb_aid_config")
/* loaded from: classes.dex */
public final class UnconsumedFeedCacheDeleteNoPbAidConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UnconsumedFeedCacheDeleteNoPbAidConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteNoPbAidConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = UnconsumedFeedCacheDeleteNoPbAidConfig.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "unconsumed_feed_cache_delete_no_pb_aid_config", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/UnconsumedFeedCacheDeleteNoPbAidConfig", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
