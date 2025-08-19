package com.ss.android.ugc.aweme.hotspot.ab.channel;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("hotspot_channel_route_prefetch")
/* loaded from: classes35.dex */
public final class HotSpotChannelRoutePrefetchAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(592));

    public static boolean LIZ() {
        if (HotSpotChannelOptReverse.LIZ() || ((Number) LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }
}
