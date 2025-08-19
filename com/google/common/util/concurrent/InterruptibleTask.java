package com.google.common.util.concurrent;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes21.dex */
public abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {
    public static final Runnable DONE = new Runnable() { // from class: X.0iCN
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public static final Runnable INTERRUPTING = new Runnable() { // from class: X.0iCN
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public CallbackRunnable _d_p;

    public abstract void afterRanInterruptibly(T t2, Throwable th);

    public abstract boolean isDone();

    public abstract T runInterruptibly();

    public abstract String toPendingString();

    public final void interruptTask() {
        Runnable runnable = get();
        if ((runnable instanceof Thread) && compareAndSet(runnable, INTERRUPTING)) {
            ((Thread) runnable).interrupt();
            set(DONE);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tRunInterruptibly;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (!compareAndSet(null, threadCurrentThread)) {
            return;
        }
        boolean z = !isDone();
        if (z) {
            try {
                tRunInterruptibly = runInterruptibly();
            } catch (Throwable th) {
                if (!compareAndSet(threadCurrentThread, DONE)) {
                    while (get() == INTERRUPTING) {
                        Thread.yield();
                    }
                }
                afterRanInterruptibly(null, th);
                return;
            }
        } else {
            tRunInterruptibly = null;
        }
        if (!compareAndSet(threadCurrentThread, DONE)) {
            while (get() == INTERRUPTING) {
                Thread.yield();
            }
        }
        if (z) {
            afterRanInterruptibly(tRunInterruptibly, null);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strRelease;
        Runnable runnable = get();
        if (runnable == DONE) {
            strRelease = "running=[DONE]";
        } else if (runnable == INTERRUPTING) {
            strRelease = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("running=[RUNNING ON ");
            sb.append(((Thread) runnable).getName());
            sb.append("]");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "running=[NOT STARTED YET]";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", ");
        sb2.append(toPendingString());
        return StringBuilderCache.release(sb2);
    }
}
