package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FilterConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("fanta_feed_free_ride_config")
/* loaded from: classes12.dex */
public final class FeedFreeRideConfigAB {

    @Group(isDefault = true, value = "default")
    public static final FeedFreeRideConfig LIZ = new FeedFreeRideConfig(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("/aweme/v2/feed/", new FreeRideConfig("/aweme/v2/feed/", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_comment_specific_feed_feature_sequence", "long_feed_feature_sequence"}), null, null, null, new FilterConfig(null, null, SetsKt__SetsJVMKt.setOf(1), null), null, null))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(467));
}
