package com.ss.android.ugc.aweme.follow.preload.hitrate;

import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FollowFeedColdStartAnalysisReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FollowFeedColdStartAnalysisReporter$followFeedCacheKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAnalysisReporter$followFeedCacheKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("follow_feed_cache");
        }
    });
    public static final int LIZIZ = 3600000;
    public static boolean LIZJ;

    public static void LIZ(final int i) {
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        Task.call(new Callable() { // from class: X.020K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_use_cache_aid_opt_hit_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAnalysisReporter", "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartAnalysisReporter$report$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
