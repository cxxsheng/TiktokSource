package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.CommonDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeStrategy;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IntervalDredgeAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class AdaptiveThreadPoolExecutor implements IAdaptiveController, InstrumentationProvider, PrestartableExecutor, Executor {
    public final IDredgeHandler dredgeHandler;
    public final ThreadPoolExecutor executor;
    public final ExpandablePool expandablePool;
    public final String name;
    public final ExemptThreadFactory threadFactory;
    public AtomicInteger totalThreadCount = new AtomicInteger();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.executor.execute(runnable);
        this.dredgeHandler.requestDredge();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void prepareBuffer(int i) {
        this.dredgeHandler.prepareBuffer(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public void prestart(int i) {
        this.expandablePool.prestart(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveInterval(long j) {
        this.dredgeHandler.updateAdaptiveInterval(j);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController
    public void updateAdaptiveRange(int i, int i2) {
        this.dredgeHandler.updateAdaptiveRange(i, i2);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.InstrumentationProvider
    public Instrumentation getInstrumentation() {
        return new ThreadPoolInstrumentation(this.name, this.executor, this.totalThreadCount, false);
    }

    public AdaptiveThreadPoolExecutor(String str, int i, IDredgeStrategy iDredgeStrategy, long j, BlockingQueue<Runnable> blockingQueue) {
        this.name = str;
        this.threadFactory = new ExemptThreadFactory(str, false, true);
        ThreadPoolExecutor threadPoolExecutorNewThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(i, i, j, TimeUnit.MILLISECONDS, blockingQueue, new ThreadFactory() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.executor.AdaptiveThreadPoolExecutor$executor$1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                this.this$0.totalThreadCount.incrementAndGet();
                return this.this$0.threadFactory.newThread(runnable);
            }
        }, new RejectedExecutionHandler() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.executor.AdaptiveThreadPoolExecutor$executor$2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                throw new RuntimeException("reject handler");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
        this.executor = threadPoolExecutorNewThreadPool;
        ThreadExpandablePool threadExpandablePool = new ThreadExpandablePool(threadPoolExecutorNewThreadPool, false);
        this.expandablePool = threadExpandablePool;
        this.dredgeHandler = new DredgeHandler(CommonDredgeHandler.INSTANCE.getHandler(), new IntervalDredgeAbility(threadExpandablePool, iDredgeStrategy));
    }
}
