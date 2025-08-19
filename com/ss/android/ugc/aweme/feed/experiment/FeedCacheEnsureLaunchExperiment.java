package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_cache_ensure_launch_ab")
/* loaded from: classes.dex */
public final class FeedCacheEnsureLaunchExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheEnsureLaunchExperiment$sValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedCacheEnsureLaunchExperiment$sValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_cache_ensure_launch_ab", 31744, true));
        }
    });
}
