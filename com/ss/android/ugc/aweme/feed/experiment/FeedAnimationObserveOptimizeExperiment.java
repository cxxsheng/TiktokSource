package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_animation_observe_optimize")
/* loaded from: classes13.dex */
public final class FeedAnimationObserveOptimizeExperiment {
    public static final Lazy LIZ;

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    static {
        new FeedAnimationObserveOptimizeExperiment();
        LIZ = LazyKt__LazyJVMKt.lazy((FeedAnimationObserveOptimizeExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedAnimationObserveOptimizeExperiment$isEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_animation_observe_optimize", 31744, false));
            }
        });
    }
}
