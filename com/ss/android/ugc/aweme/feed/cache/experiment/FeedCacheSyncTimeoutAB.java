package com.ss.android.ugc.aweme.feed.cache.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_timeout_sync_ab")
/* loaded from: classes.dex */
public final class FeedCacheSyncTimeoutAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheSyncTimeoutAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheSyncTimeoutAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_cache_timeout_sync_ab", 31744, false));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedCacheSyncTimeoutAB$originTimeout$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheSyncTimeoutAB$originTimeout$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(24, "is_feed_load_cache_v3_time", "com/ss/android/ugc/aweme/feed/experiment/FeedLoadCacheV3TimeExperiment", "default"));
        }
    });
}
