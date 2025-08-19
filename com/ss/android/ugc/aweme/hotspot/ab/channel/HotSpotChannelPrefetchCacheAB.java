package com.ss.android.ugc.aweme.hotspot.ab.channel;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPrefetchAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("hotspot_channel_prefetch_cache")
/* loaded from: classes35.dex */
public final class HotSpotChannelPrefetchCacheAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(591));

    public static boolean LIZ() {
        Lazy lazy = HotSpotChannelPrefetchAB.LIZ;
        if ((HotSpotChannelOptReverse.LIZ() || (HotSpotChannelPrefetchAB.LIZ() != 3 && HotSpotChannelPrefetchAB.LIZ() != 2)) && ((HotSpotChannelOptReverse.LIZ() || (HotSpotChannelPrefetchAB.LIZ() != 4 && HotSpotChannelPrefetchAB.LIZ() != 2)) && !HotSpotChannelRoutePrefetchAB.LIZ())) {
            return false;
        }
        Lazy lazy2 = LIZ;
        if (((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
