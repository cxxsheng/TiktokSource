package com.ss.android.ugc.aweme.localize.common.utils;

import X.C376650Eiy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class LocalizeCoroutineTools {
    public static final C376650Eiy LIZ = new C376650Eiy(CoroutineExceptionHandler.Key);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(266));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(265));

    public static CoroutineScope LIZ() {
        return (CoroutineScope) LIZIZ.getValue();
    }
}
