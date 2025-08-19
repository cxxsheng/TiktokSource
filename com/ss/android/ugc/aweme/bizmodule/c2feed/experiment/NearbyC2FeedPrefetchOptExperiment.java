package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C981440bXP;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("groupon_feed_card_prefetch_opt")
/* loaded from: classes17.dex */
public final class NearbyC2FeedPrefetchOptExperiment {

    @Group(isDefault = true, value = "使用优化策略")
    public static final C981440bXP LIZ = new C981440bXP(false, false, 30, 5, 1, 35);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(286));

    public static C981440bXP LIZ() {
        return (C981440bXP) LIZIZ.getValue();
    }
}
