package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadFactoryProxy implements ThreadFactory {
    public static final Companion Companion = new Companion();
    public final ThreadFactory mDelegate;
    public final int mEnableType;
    public boolean isEnable = true;
    public volatile int priorityAffinity = -1;

    public static final class Companion {
        public final ThreadFactory proxy(ThreadFactory threadFactory, int i) {
            return (threadFactory == null || (threadFactory instanceof ThreadFactoryProxy)) ? threadFactory : new ThreadFactoryProxy(threadFactory, i);
        }
    }

    public ThreadFactoryProxy(ThreadFactory threadFactory, int i) {
        this.mDelegate = threadFactory;
        this.mEnableType = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int obtainPriority(Thread thread) {
        int iPriorityAffinity;
        int i = this.priorityAffinity;
        if (i > 0) {
            return i;
        }
        ThreadFactory threadFactory = this.mDelegate;
        if (threadFactory instanceof PriorityProvider) {
            iPriorityAffinity = ((PriorityProvider) threadFactory).priorityAffinity();
        } else {
            if (!(thread instanceof PriorityProvider)) {
                iPriorityAffinity = 6;
                this.priorityAffinity = iPriorityAffinity;
                return iPriorityAffinity;
            }
            iPriorityAffinity = ((PriorityProvider) thread).priorityAffinity();
        }
        if (iPriorityAffinity < 1 || iPriorityAffinity >= 16) {
            "priorityAffinity must be in [1, 15]".toString();
            throw new IllegalArgumentException("priorityAffinity must be in [1, 15]");
        }
        this.priorityAffinity = iPriorityAffinity;
        return iPriorityAffinity;
    }

    public final ThreadFactory getDelegate() {
        return this.mDelegate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread it = this.mDelegate.newThread(runnable);
        if (this.isEnable) {
            SuperThreadPool superThreadPool = SuperThreadPool.INSTANCE;
            if (superThreadPool.isEnable(this.mEnableType)) {
                Intrinsics.checkExpressionValueIsNotNull(it, "thread");
                int iObtainPriority = obtainPriority(it);
                if (!superThreadPool.isEnable(1) || !(it instanceof IThreadProxyProvider)) {
                    return new DirectThreadWrapper(it, this.mEnableType, iObtainPriority);
                }
                IThreadProxyProvider iThreadProxyProvider = (IThreadProxyProvider) it;
                iThreadProxyProvider.setEnable(1);
                iThreadProxyProvider.setPriorityAffinity(iObtainPriority);
                ThreadProxyWrapper threadProxyWrapper = !(it instanceof ThreadProxyWrapper) ? null : it;
                if (threadProxyWrapper != null) {
                    threadProxyWrapper.setThreadType(this.mEnableType);
                }
                return it;
            }
        }
        IThreadMonitor threadMonitor = SuperThreadPool.INSTANCE.getThreadMonitor();
        if (threadMonitor != null) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            threadMonitor.onThreadStart(it, this.mEnableType);
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "thread.also {\n          …EnableType)\n            }");
        return it;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }
}
