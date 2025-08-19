package com.ss.android.ugc.aweme.commercialize.service.preload;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_ad_component_preload_position_threshold")
/* loaded from: classes21.dex */
public final class FeedAdComponentPreloadPositionThreshold {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(494));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(495));

    @JvmStatic
    public static final void LIZ() {
        ((Keva) LIZ.getValue()).storeInt("feed_ad_component_preload_position_threshold", ABManager.getInstance().getIntValue(true, "feed_ad_component_preload_position_threshold", 31744, 0));
    }
}
