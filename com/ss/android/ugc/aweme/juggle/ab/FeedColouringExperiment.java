package com.ss.android.ugc.aweme.juggle.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("feed_colouring_ab")
/* loaded from: classes28.dex */
public final class FeedColouringExperiment {

    @Group(isDefault = true, value = "feed_colouring_ab_default")
    public static final FeedColouringConfig LIZ = new FeedColouringConfig(false, false, true, false, 0.175f, 25.0f, 100, 1, 5, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(455));

    public static FeedColouringConfig LIZ() {
        return (FeedColouringConfig) LIZIZ.getValue();
    }
}
