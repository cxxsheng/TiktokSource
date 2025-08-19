package com.bytedance.kmp.live.datacontext;

import X.C1G9X;
import X.C970930bGS;
import X.C970940bGT;
import X.C971000bGZ;
import X.InterfaceC390510FCs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ConstantKt {
    public static final <T> C970940bGT<InterfaceC390510FCs<T>> LIZ(C970930bGS c970930bGS, T defaultValue, Function1<? super C971000bGZ<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c970930bGS, "<this>");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(config, "config");
        C971000bGZ c971000bGZ = new C971000bGZ(c970930bGS.a, new ALambdaS854S0100000_23(defaultValue, 26));
        config.invoke(c971000bGZ);
        return new C970940bGT<>(new C1G9X(c971000bGZ));
    }
}
