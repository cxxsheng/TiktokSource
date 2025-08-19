package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("fanta_feed_free_ride_api_config")
/* loaded from: classes12.dex */
public final class FeedFreeRideApiConfigAB {

    @Group(isDefault = true, value = "default")
    public static final FeedFreeRideApiConfig LIZ = new FeedFreeRideApiConfig(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("/aweme/v2/feed/", new FreeRideApiConfig("/aweme/v2/feed/", "client_extra", "String", 1, false, false, null, false, Boolean.FALSE))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(466));
}
