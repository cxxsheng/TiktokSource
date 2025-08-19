package com.ss.android.ugc.aweme.common.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes45.dex */
public final class RelationCoroutineTools {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(245));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(246));

    public static CoroutineScope LIZ() {
        return (CoroutineScope) LIZIZ.getValue();
    }
}
