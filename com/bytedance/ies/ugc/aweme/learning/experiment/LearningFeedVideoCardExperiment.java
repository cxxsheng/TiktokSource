package com.bytedance.ies.ugc.aweme.learning.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("learning_feed_video_top_card_style")
/* loaded from: classes24.dex */
public final class LearningFeedVideoCardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS327S0000000_29.get$arr$(143));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }
}
