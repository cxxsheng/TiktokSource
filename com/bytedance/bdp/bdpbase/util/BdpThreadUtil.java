package com.bytedance.bdp.bdpbase.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BdpThreadUtil {
    public static final BdpThreadUtil INSTANCE = new BdpThreadUtil();
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;
    public static final TransmitThreadPoolExecutor LIZJ;
    public static final BdpThreadUtil$executorIO$1 LIZLLL;
    public static final ThreadPoolExecutor sFixedThreadPool;

    @JvmStatic
    public static final ThreadPoolExecutor getIoExecutorService() {
        return LIZLLL;
    }

    @JvmStatic
    public static final int preStartAllCoreThreads() {
        return LIZJ.prestartAllCoreThreads();
    }

    @JvmStatic
    public static final boolean hasIdleCPUThread() {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = LIZJ;
        if (transmitThreadPoolExecutor.getPoolSize() > transmitThreadPoolExecutor.getActiveCount()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasIdleIOThread() {
        BdpThreadUtil$executorIO$1 bdpThreadUtil$executorIO$1 = LIZLLL;
        if (bdpThreadUtil$executorIO$1.getPoolSize() > bdpThreadUtil$executorIO$1.getActiveCount()) {
            return true;
        }
        return false;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BdpThreadUtil_<clinit>_mUiHandler");
        LIZ = transmitHandler;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int i = iAvailableProcessors - 2;
        int iMax = Math.max(2, i);
        int iMax2 = Math.max(2, i);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(iMax, iMax2, 30L, timeUnit, new LinkedBlockingQueue(), new BdpThreadFactory("FIX", 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        sFixedThreadPool = transmitThreadPoolExecutor;
        BdpThreadUtil$sRejectHandler$1 bdpThreadUtil$sRejectHandler$1 = new RejectedExecutionHandler() { // from class: com.bytedance.bdp.bdpbase.util.BdpThreadUtil$sRejectHandler$1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                BdpThreadUtil.sFixedThreadPool.execute(runnable);
            }
        };
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(410));
        LIZJ = new TransmitThreadPoolExecutor(Math.max(4, i), Math.max(8, iAvailableProcessors * 2), 30L, timeUnit, new LinkedBlockingQueue(64), new BdpThreadFactory("CPU", 0), bdpThreadUtil$sRejectHandler$1);
        LIZLLL = new BdpThreadUtil$executorIO$1(Math.max(16, iAvailableProcessors * 8), timeUnit, new SynchronousQueue(), new BdpThreadFactory("IO", 0), bdpThreadUtil$sRejectHandler$1);
    }

    @JvmStatic
    public static final void executeCPU(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZJ.execute(task);
    }

    @JvmStatic
    public static final void executeIO(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZLLL.execute(task);
    }

    @JvmStatic
    public static final void removeCPU(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZJ.remove(task);
    }

    @JvmStatic
    public static final void removeIO(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZLLL.remove(task);
    }

    @JvmStatic
    public static final void postOnSingle(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((Handler) LIZIZ.getValue()).post(task);
    }

    public static final class BdpThreadFactory implements ThreadFactory {
        public final ThreadGroup a;
        public final AtomicInteger b;
        public final String c;
        public final int priority;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable r) {
            Intrinsics.checkNotNullParameter(r, "r");
            final ThreadGroup threadGroup = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.c);
            sb.append(this.b.getAndIncrement());
            final String strRelease = StringBuilderCache.release(sb);
            TransmitThread transmitThread = new TransmitThread(r, threadGroup, strRelease) { // from class: com.bytedance.bdp.bdpbase.util.BdpThreadUtil$BdpThreadFactory$newThread$t$1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_bytedance_bdp_bdpbase_util_BdpThreadUtil$BdpThreadFactory$newThread$t$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_bytedance_bdp_bdpbase_util_BdpThreadUtil$BdpThreadFactory$newThread$t$1_fork_by_async_run() throws SecurityException, IllegalArgumentException {
                    Process.setThreadPriority(this.priority);
                    super.run();
                }
            };
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 5) {
                ThreadMethodProxy.setPriority(transmitThread, 5);
            }
            return transmitThread;
        }

        public BdpThreadFactory(String type, int i) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.b = new AtomicInteger(1);
            ThreadGroup threadGroup = new ThreadGroup("BdpPool");
            this.a = threadGroup;
            threadGroup.setDaemon(false);
            threadGroup.setMaxPriority(10);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BdpPool-");
            sb.append(type);
            sb.append('-');
            this.c = StringBuilderCache.release(sb);
            this.priority = i;
        }
    }

    @JvmStatic
    public static final void runOnUIThread(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            task.run();
        } else {
            LIZ.post(task);
        }
    }

    @JvmStatic
    public static final void runOnUIThread(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (j <= 0) {
            runOnUIThread(runnable);
        } else {
            LIZ.postDelayed(runnable, j);
        }
    }
}
