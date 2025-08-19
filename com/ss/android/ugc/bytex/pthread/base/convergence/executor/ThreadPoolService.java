package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadFactoryProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadPoolService {
    public static final ThreadPoolService INSTANCE = new ThreadPoolService();

    public static final class PriorityThreadFactory implements PriorityProvider, ThreadFactory {
        public final ThreadFactory factory;
        public final int priority;

        public PriorityThreadFactory(ThreadFactory threadFactory, int i) {
            this.factory = threadFactory;
            this.priority = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.factory.newThread(runnable);
            Intrinsics.checkExpressionValueIsNotNull(threadNewThread, "factory.newThread(r)");
            return threadNewThread;
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider
        public int priorityAffinity() {
            return this.priority;
        }
    }

    public final ThreadFactory createPriorityThreadFactory(int i) {
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        Intrinsics.checkExpressionValueIsNotNull(threadFactoryDefaultThreadFactory, "Executors.defaultThreadFactory()");
        return new PriorityThreadFactory(threadFactoryDefaultThreadFactory, i);
    }

    public final ThreadFactory createPriorityThreadFactory(ThreadFactory threadFactory, int i) {
        return new PriorityThreadFactory(threadFactory, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void exempt(Thread thread) {
        if (thread instanceof IThreadProxyProvider) {
            ((IThreadProxyProvider) thread).setEnable(-1);
        }
    }

    public final void exempt(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor instanceof PThreadPoolExecutor) {
            ((PThreadPoolExecutor) threadPoolExecutor).exempt();
        }
    }

    public final ThreadPoolExecutor transformExecutor(ThreadPoolExecutor threadPoolExecutor, int i) {
        ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
        if (threadFactory instanceof ThreadFactoryProxy) {
            threadFactory = ((ThreadFactoryProxy) threadFactory).getDelegate();
        }
        Intrinsics.checkExpressionValueIsNotNull(threadFactory, "threadFactory");
        threadPoolExecutor.setThreadFactory(ThreadFactoryProxy.Companion.proxy(new PriorityThreadFactory(threadFactory, i), threadPoolExecutor instanceof ScheduledExecutorService ? 8 : 2));
        return threadPoolExecutor;
    }

    public final Executor createLightExecutor(int i, String str, int i2) {
        return new ResourceExecutor(new SchedulerExecutor(i), 0, i2, new LinkedBlockingQueue(), 0L, null, str);
    }

    public final Executor createLightPriorityExecutor(int i, String str, int i2) {
        return new ResourceExecutor(new SchedulerExecutor(i), 0, i2, new PriorityBlockingQueue(), 0L, null, str);
    }
}
