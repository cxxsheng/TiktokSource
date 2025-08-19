package com.ss.android.ugc.aweme.experiment;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class OfflineABConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(495));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
