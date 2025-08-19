package com.bytedance.sdk.xbridge.cn.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ThreadPool {
    public static ExecutorService LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(290));

    public static boolean LIZ() {
        return Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(((Handler) LIZIZ.getValue()).getLooper()), ThreadMethodProxy.currentThread());
    }

    public static void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LIZ == null) {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor()");
            LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        }
        ExecutorService executorService = LIZ;
        Intrinsics.checkNotNull(executorService);
        executorService.submit(runnable);
    }

    public static void LIZJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) LIZIZ.getValue()).post(runnable);
    }
}
