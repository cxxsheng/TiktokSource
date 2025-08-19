package com.bytedance.locallife.live.experiment;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class LiveLocalLifeMultiThreadOPT {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(191));

    public static int LIZ() {
        if (LIZIZ()) {
            return 2;
        }
        return 0;
    }

    public static boolean LIZIZ() {
        if (1 == ((Number) LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }
}
