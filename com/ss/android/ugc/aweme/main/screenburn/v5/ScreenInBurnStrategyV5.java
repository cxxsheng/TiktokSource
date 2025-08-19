package com.ss.android.ugc.aweme.main.screenburn.v5;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes33.dex */
public final class ScreenInBurnStrategyV5 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(417));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(416));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(415));

    public static float LIZ() {
        return ((Number) LIZJ.getValue()).floatValue();
    }

    public static float LIZIZ(int i, int i2) {
        if (i != -1 && i2 > 0) {
            return Math.round((i / i2) * r1) / 1000;
        }
        return 1.0f;
    }
}
