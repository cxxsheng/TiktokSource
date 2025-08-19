package com.ttnet.org.chromium.net.impl;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.net.InlineExecutionProhibitedException;
import java.util.concurrent.Executor;

/* loaded from: classes49.dex */
public final class JavaUrlRequestUtils {

    public interface CheckedRunnable {
        void run();
    }

    public static final class DirectPreventingExecutor implements Executor {
        public final Executor mDelegate;

        public static final class InlineCheckingRunnable implements Runnable {
            public CallbackRunnable _d_p;
            public Thread mCallingThread;
            public final Runnable mCommand;
            public InlineExecutionProhibitedException mExecutedInline;

            @Override // java.lang.Runnable
            public void run() {
                if (ThreadMethodProxy.currentThread() == this.mCallingThread) {
                    this.mExecutedInline = new InlineExecutionProhibitedException();
                } else {
                    this.mCommand.run();
                }
            }

            public InlineCheckingRunnable(Runnable runnable, Thread thread) {
                this.mCommand = runnable;
                this.mCallingThread = thread;
            }
        }

        public DirectPreventingExecutor(Executor executor) {
            this.mDelegate = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            InlineCheckingRunnable inlineCheckingRunnable = new InlineCheckingRunnable(runnable, ThreadMethodProxy.currentThread());
            this.mDelegate.execute(inlineCheckingRunnable);
            InlineExecutionProhibitedException inlineExecutionProhibitedException = inlineCheckingRunnable.mExecutedInline;
            if (inlineExecutionProhibitedException == null) {
                inlineCheckingRunnable.mCallingThread = null;
                return;
            }
            throw inlineExecutionProhibitedException;
        }
    }
}
