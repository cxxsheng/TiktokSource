package com.ss.android.ugc.aweme.feed_disaster_recovery;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.exp.FeedDisasterRecoveryExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.service.FeedCacheCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedDisasterRecoveryDataManager {
    public static final FeedCacheCenter LIZ = FeedCacheCenterService.LIZIZ();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedDisasterRecoveryDataManager$disasterKevaRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed_disaster_recovery.FeedDisasterRecoveryDataManager$disasterKevaRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("feed_disaster_recovery");
        }
    });
    public static boolean LIZJ;

    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update, feedCacheCenter: ");
        FeedCacheCenter feedCacheCenter = LIZ;
        sb.append(feedCacheCenter);
        sb.append(", isUpdating: ");
        sb.append(LIZJ);
        CrashlyticsWrapper.log("FeedDisasterRecovery", StringBuilderCache.release(sb));
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        Lazy lazy = LIZIZ;
        if (System.currentTimeMillis() - ((Keva) lazy.getValue()).getLong("last_update_time", 0L) > FeedDisasterRecoveryExperiment.LIZLLL * 60 * 60 * 1000) {
            CrashlyticsWrapper.log("FeedDisasterRecovery", "update data");
            if (feedCacheCenter != null) {
                feedCacheCenter.LIZ("disaster:update");
            }
            ((Keva) lazy.getValue()).storeLong("last_update_time", System.currentTimeMillis());
        } else {
            CrashlyticsWrapper.log("FeedDisasterRecovery", "update, no need update");
        }
        LIZJ = false;
    }
}
