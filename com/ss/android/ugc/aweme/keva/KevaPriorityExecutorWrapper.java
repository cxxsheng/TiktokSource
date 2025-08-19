package com.ss.android.ugc.aweme.keva;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.keva.KevaPriorityExecutorWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class KevaPriorityExecutorWrapper extends TransmitThreadPoolExecutor {
    public static final int CORE;
    public static final int CPU_COUNT;
    public static final int MAX_CORE;
    public final ThreadPoolExecutor originExecutor;
    public final ThreadPoolExecutor priorityExecutor;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        CORE = iMax;
        MAX_CORE = (iMax * 2) + 1;
    }

    public static class KevaPriorityTask extends FutureTask implements Comparable<KevaPriorityTask> {
        public CallbackRunnable _d_p;
        public final int priority;

        public static /* synthetic */ Object lambda$new$0(FutureTask futureTask) {
            futureTask.run();
            return null;
        }

        @Override // java.lang.Comparable
        public int compareTo(KevaPriorityTask kevaPriorityTask) {
            int i = this.priority;
            int i2 = kevaPriorityTask.priority;
            if (i == i2) {
                return 0;
            }
            if (i > i2) {
                return 1;
            }
            return -1;
        }

        public KevaPriorityTask(final FutureTask futureTask, int i) {
            super(new Callable() { // from class: X.0IEt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return KevaPriorityExecutorWrapper.KevaPriorityTask.lambda$new$0(futureTask);
                }
            });
            this.priority = i;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.originExecutor.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.originExecutor.submit(runnable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KevaPriorityExecutorWrapper(ThreadPoolExecutor threadPoolExecutor) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        super(1, 1, 10L, timeUnit, new ArrayBlockingQueue(1));
        this.originExecutor = threadPoolExecutor;
        this.priorityExecutor = NewThreadPoolHelper.INSTANCE.newThreadPool(CORE, MAX_CORE, 30L, timeUnit, new PriorityBlockingQueue(128), threadPoolExecutor.getThreadFactory(), threadPoolExecutor.getRejectedExecutionHandler());
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        KevaPriorityTask kevaPriorityTask;
        if (runnable instanceof FutureTask) {
            FutureTask futureTask = (FutureTask) runnable;
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                kevaPriorityTask = new KevaPriorityTask(futureTask, 1);
            } else {
                kevaPriorityTask = new KevaPriorityTask(futureTask, 0);
            }
            this.priorityExecutor.execute(kevaPriorityTask);
            return;
        }
        this.originExecutor.execute(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t2) {
        return this.originExecutor.submit(runnable, t2);
    }
}
