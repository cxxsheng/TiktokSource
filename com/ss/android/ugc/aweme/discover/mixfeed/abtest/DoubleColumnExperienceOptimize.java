package com.ss.android.ugc.aweme.discover.mixfeed.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("double_column_experience_optimize")
/* loaded from: classes15.dex */
public final class DoubleColumnExperienceOptimize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(244));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(243));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(242));

    public static int LIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
