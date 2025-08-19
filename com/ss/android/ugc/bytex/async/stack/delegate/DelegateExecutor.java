package com.ss.android.ugc.bytex.async.stack.delegate;

import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public final class DelegateExecutor implements Executor {
    public final Executor executor;

    public DelegateExecutor(Executor executor) {
        this.executor = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            this.executor.execute(ThreadPoolRunnable.Companion.get(runnable));
        } else {
            this.executor.execute(null);
        }
    }
}
