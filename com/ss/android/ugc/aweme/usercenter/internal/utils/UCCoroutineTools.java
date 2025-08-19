package com.ss.android.ugc.aweme.usercenter.internal.utils;

import X.C378710EmI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class UCCoroutineTools {
    public static final C378710EmI LIZ = new C378710EmI(CoroutineExceptionHandler.Key);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(395));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(394));

    public static CoroutineScope LIZ() {
        return (CoroutineScope) LIZIZ.getValue();
    }
}
