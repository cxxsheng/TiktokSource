package com.ss.android.ugc.aweme.hamlet.impl.util;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class HamletPool {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(336));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(338));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(337));

    public static void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ExecutorService) value).submit(runnable);
    }

    public static void LIZJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            ((Handler) LIZJ.getValue()).post(runnable);
        }
    }

    public static void LIZIZ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) LIZJ.getValue()).postDelayed(runnable, j);
    }
}
