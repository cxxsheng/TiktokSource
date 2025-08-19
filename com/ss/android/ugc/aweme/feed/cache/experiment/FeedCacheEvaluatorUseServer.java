package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_evaluator_use_server")
/* loaded from: classes.dex */
public final class FeedCacheEvaluatorUseServer {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheEvaluatorUseServer$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheEvaluatorUseServer$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCacheEvaluatorUseServer.LIZ;
            boolean z = false;
            if (c385001UvLJ.LIZJ(0, "feed_cache_evaluator_use_server", "com/ss/android/ugc/aweme/feed/cache/experiment/FeedCacheEvaluatorUseServer", "default") > 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
