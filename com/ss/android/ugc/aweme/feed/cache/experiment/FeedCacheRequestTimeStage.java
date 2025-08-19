package com.ss.android.ugc.aweme.feed.cache.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_request_time_stage")
/* loaded from: classes.dex */
public final class FeedCacheRequestTimeStage {

    @Group(isDefault = true, value = "不开启时段更新策略")
    public static final TimeStageConfig LIZ = new TimeStageConfig(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedCacheRequestTimeStage$value$2) new Function0<TimeStageConfig>() { // from class: com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRequestTimeStage$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ TimeStageConfig invoke() {
            return (TimeStageConfig) ABManager.getInstance().getValueSafely(true, "feed_cache_request_time_stage", 31744, TimeStageConfig.class, FeedCacheRequestTimeStage.LIZ);
        }
    });

    public static boolean LIZ() {
        List<TimeStage> stage;
        TimeStageConfig timeStageConfig = (TimeStageConfig) LIZIZ.getValue();
        if (timeStageConfig != null && (stage = timeStageConfig.getStage()) != null && (!stage.isEmpty())) {
            return true;
        }
        return false;
    }
}
