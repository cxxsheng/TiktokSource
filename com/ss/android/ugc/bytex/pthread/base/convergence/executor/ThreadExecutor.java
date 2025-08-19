package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes21.dex */
public final class ThreadExecutor implements Executor {
    public final ThreadFactory threadFactory;

    public ThreadExecutor(ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Thread threadNewThread = this.threadFactory.newThread(runnable);
        IThreadProxyProvider iThreadProxyProvider = (IThreadProxyProvider) (!(threadNewThread instanceof IThreadProxyProvider) ? null : threadNewThread);
        if (iThreadProxyProvider != null) {
            iThreadProxyProvider.setEnable(0);
        }
        threadNewThread.start();
    }
}
