package com.ss.android.ugc.aweme.hotspot.ab.channel;

import X.C1022520cbf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("hotspot_channel_cache_source_config")
/* loaded from: classes17.dex */
public final class HotSpotChannelCacheSourceAB {
    public static final HotSpotChannelCacheSourceAB LIZ = new HotSpotChannelCacheSourceAB();

    @Group(isDefault = true, value = "默认值")
    public static final C1022520cbf LIZIZ = new C1022520cbf();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(641));

    public static boolean LIZ() {
        Boolean boolLIZ;
        if (HotSpotChannelOptReverse.LIZ() || (boolLIZ = ((C1022520cbf) LIZJ.getValue()).LIZ()) == null) {
            return false;
        }
        return boolLIZ.booleanValue();
    }
}
