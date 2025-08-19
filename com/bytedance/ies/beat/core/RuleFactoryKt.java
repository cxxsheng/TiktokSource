package com.bytedance.ies.beat.core;

import X.C1D5L;
import X.C1D5Q;
import X.C2254461D5t;
import X.InterfaceC2254491D5w;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS105S1300000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RuleFactoryKt {
    public static final Lazy<C1D5L> LIZ(InterfaceC2254491D5w rule, String ruleId, C1D5Q strategy, Function1<? super C2254461D5t, Unit> block) {
        Intrinsics.checkNotNullParameter(rule, "$this$rule");
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(block, "block");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS105S1300000_48(rule, ruleId, strategy, block, 0));
    }
}
