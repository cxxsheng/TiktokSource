package com.bytedance.squirtle.security.schedule;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadUtils {
    public static final AtomicInteger LIZ = new AtomicInteger();
    public static Function1<? super Throwable, Unit> LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final Lazy LIZLLL;
    public static final TransmitThreadPoolExecutor LJ;
    public static final ScheduledExecutorService LJFF;
    public static final ExecutorService LJI;

    public static boolean LIZ() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        if (threadCurrentThread.getId() == ((Number) LIZLLL.getValue()).longValue()) {
            return true;
        }
        return false;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils_<clinit>_handler");
        LIZJ = transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(100));
        LJ = new TransmitThreadPoolExecutor(2, 6, 500L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0iCg
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("squirtle-worker-");
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                sb.append(ThreadUtils.LIZ.getAndIncrement());
                TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
                transmitThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0iCf
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public final void uncaughtException(Thread thread, Throwable e) {
                        AtomicInteger atomicInteger2 = ThreadUtils.LIZ;
                        Function1<? super Throwable, Unit> function1 = ThreadUtils.LIZIZ;
                        if (function1 != null) {
                            Intrinsics.checkExpressionValueIsNotNull(e, "e");
                            function1.invoke(e);
                        }
                    }
                });
                return transmitThread;
            }
        });
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
        Intrinsics.checkExpressionValueIsNotNull(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "Executors.newScheduledThreadPool(1)");
        LJFF = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        LJI = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
    }

    public static void LIZJ(Runnable runnable) {
        LJ.execute(runnable);
    }

    public static void LIZIZ(final Function0 function0) {
        LIZJ.post(new Runnable() { // from class: X.0iC1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public static void LIZLLL(final Runnable runnable) {
        LJI.execute(new Runnable() { // from class: X.0Jjd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    runnable.run();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sch4.ThreadUtils$submitLowPriority$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    AtomicInteger atomicInteger = ThreadUtils.LIZ;
                    Function1<? super Throwable, Unit> function1 = ThreadUtils.LIZIZ;
                    if (function1 != null) {
                        function1.invoke(thM1869exceptionOrNullimpl);
                    }
                }
            }
        });
    }
}
