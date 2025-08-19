package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

@ABKey("feed_ad_lynx_render_strategy_v2")
/* loaded from: classes26.dex */
public final class FeedAdLynxRenderStrategyAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(276));

    public static boolean LIZ(int i, int i2) {
        if (((((Number) LIZ.getValue()).intValue() >>> i) & i2) == i2) {
            return true;
        }
        return false;
    }
}
