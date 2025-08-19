package com.ss.android.ugc.aweme.im.thread;

import X.RejectedExecutionHandlerC1750520vXr;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* loaded from: classes37.dex */
public final class ImThreadManager {
    public static final ImThreadManager LIZ = new ImThreadManager();
    public static final RejectedExecutionHandlerC1750520vXr LIZIZ = RejectedExecutionHandlerC1750520vXr.LIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(435));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(438));
    public static final int LJ;
    public static final int LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final ConcurrentHashMap<Integer, Long> LJIIIIZZ;
    public static final Lazy LJIIIZ;

    @JvmStatic
    public static final ImThreadPoolExecutor LIZ() {
        return (ImThreadPoolExecutor) LJI.getValue();
    }

    public static ExecutorCoroutineDispatcher LIZIZ() {
        return (ExecutorCoroutineDispatcher) LIZJ.getValue();
    }

    public static ImThreadPoolExecutor LIZJ() {
        return (ImThreadPoolExecutor) LJII.getValue();
    }

    @JvmStatic
    public static final ExecutorCoroutineDispatcher LJ() {
        return ExecutorsKt.from((ExecutorService) LJIIIZ.getValue());
    }

    @JvmStatic
    public static final ImThreadPoolExecutor LJFF() {
        return (ImThreadPoolExecutor) LJIIIZ.getValue();
    }

    @JvmStatic
    public static final Scheduler LIZLLL() {
        Scheduler schedulerFrom = Schedulers.from((PThreadPoolExecutor) LJIIIZ.getValue());
        Intrinsics.checkNotNullExpressionValue(schedulerFrom, "from(...)");
        return schedulerFrom;
    }

    public static ImThreadPoolExecutor LJI() {
        return new ImThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory(), LIZIZ);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LJ = iAvailableProcessors + 1;
        LJFF = (iAvailableProcessors * 2) + 1;
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(434));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(436));
        LJIIIIZZ = new ConcurrentHashMap<>();
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(437));
    }
}
