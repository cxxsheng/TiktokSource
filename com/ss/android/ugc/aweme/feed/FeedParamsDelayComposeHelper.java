package com.ss.android.ugc.aweme.feed;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class FeedParamsDelayComposeHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(806));

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        return (i & 1) > 0;
    }

    @JvmStatic
    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
