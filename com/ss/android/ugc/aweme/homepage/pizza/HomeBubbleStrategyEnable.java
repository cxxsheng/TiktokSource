package com.ss.android.ugc.aweme.homepage.pizza;

import X.C2254751D6w;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("home_bubble_strategy_enable")
/* loaded from: classes36.dex */
public final class HomeBubbleStrategyEnable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS338S0000000_40.get$arr$(525));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0 && C2254751D6w.LIZIZ.LIZIZ()) {
            return true;
        }
        return false;
    }
}
