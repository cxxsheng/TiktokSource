package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_scene_option")
/* loaded from: classes.dex */
public final class FeedCacheSceneExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheSceneExperiment$svalue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedCacheSceneExperiment$svalue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_scene_option", 31744, 0));
        }
    });
}
