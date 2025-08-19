package com.bytedance.imc.resource.utils;

import X.C435950GwQ;
import X.RunnableC2011307nY;
import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ThreadUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(76));

    public static final void LIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C435950GwQ.LIZ.execute(new RunnableC2011307nY(runnable));
    }

    public static final void LIZIZ(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) LIZ.getValue()).post(new RunnableC2011307nY(runnable));
    }
}
