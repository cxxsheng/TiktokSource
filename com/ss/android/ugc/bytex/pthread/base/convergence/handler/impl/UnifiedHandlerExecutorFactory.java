package com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl;

import android.os.Process;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutorFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadCleaner;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public final class UnifiedHandlerExecutorFactory implements IHandlerExecutorFactory {
    public final Executor resourceThreadPool;

    public UnifiedHandlerExecutorFactory(Executor executor) {
        this.resourceThreadPool = executor;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutorFactory
    public IHandlerExecutor create(final String str, final int i, final Thread thread) {
        return new HandlerExecutor(new MessageQueue(), this.resourceThreadPool, 0L, new IThreadExecutePolicy() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl.UnifiedHandlerExecutorFactory.create.1
            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy
            public void onThreadRelease(Thread thread2) throws IllegalAccessException, IllegalArgumentException {
                ThreadCleaner.INSTANCE.clearTls();
                if (thread != null) {
                    thread2.setUncaughtExceptionHandler(null);
                }
            }

            @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy
            public void onThreadStartUp(Thread thread2) throws SecurityException, IllegalArgumentException {
                thread2.setName(str);
                Process.setThreadPriority(i);
                Thread thread3 = thread;
                if (thread3 != null) {
                    thread2.setUncaughtExceptionHandler(thread3.getUncaughtExceptionHandler());
                }
            }
        });
    }
}
