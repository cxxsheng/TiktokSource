package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.IThreadExitListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ThreadWorker;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes21.dex */
public final class ThreadProxy implements IThreadExitListener, IThreadProxy {
    public static final Companion Companion = new Companion();
    public volatile boolean hasJoinWaiter;
    public volatile Thread mAttachThread;
    public final Thread mDelegate;
    public final boolean mSkipSetPriority;
    public final int mThreadType;
    public final AtomicInteger mRunState = new AtomicInteger(0);
    public final Object lock = new Object();

    public static final class Companion {
    }

    public ThreadProxy(Thread thread, boolean z, int i) {
        this.mDelegate = thread;
        this.mSkipSetPriority = z;
        this.mThreadType = i;
    }

    public final void checkAttachThread(Thread thread) {
        if (thread instanceof IThreadProxyProvider) {
            throw new RuntimeException("the attach thread must not be IThreadProxyProvider");
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public Thread getAttachThread() {
        return this.mAttachThread;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public Thread.State getState() {
        Thread.State state;
        Thread thread = this.mAttachThread;
        return (thread == null || (state = thread.getState()) == null) ? this.mRunState.get() == 0 ? Thread.State.NEW : Thread.State.TERMINATED : state;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public boolean isRealAlive() {
        return this.mRunState.get() > 0;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void join() {
        join(0L);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void join(long j) {
        if (isRealAlive()) {
            synchronized (this.lock) {
                this.hasJoinWaiter = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j < 0) {
                    "timeout value is negative".toString();
                    throw new IllegalArgumentException("timeout value is negative");
                }
                if (j != 0) {
                    long jCurrentTimeMillis2 = 0;
                    while (isRealAlive()) {
                        long j2 = j - jCurrentTimeMillis2;
                        if (j2 <= 0) {
                            break;
                        }
                        this.lock.wait(j2);
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    }
                } else {
                    while (isRealAlive()) {
                        this.lock.wait(0L);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void join(long j, int i) {
        if (isRealAlive()) {
            synchronized (this.lock) {
                if (j < 0) {
                    "timeout value is negative".toString();
                    throw new IllegalArgumentException("timeout value is negative");
                }
                if (i < 0 || i > 999999) {
                    "nanosecond timeout value out of range".toString();
                    throw new IllegalArgumentException("nanosecond timeout value out of range");
                }
                if (i >= 500000 || (i != 0 && j == 0)) {
                    j++;
                }
                join(j);
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.core.IThreadExitListener
    public void onThreadExit() {
        synchronized (this.lock) {
            this.mAttachThread = null;
            this.mRunState.set(-1);
            if (this.hasJoinWaiter) {
                this.lock.notifyAll();
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void setContextClassLoader(ClassLoader classLoader) {
        if (this.mAttachThread != null) {
            synchronized (this.lock) {
                Thread thread = this.mAttachThread;
                if (thread != null) {
                    thread.setContextClassLoader(classLoader);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (this.mAttachThread != null) {
            synchronized (this.lock) {
                Thread thread = this.mAttachThread;
                if (thread != null) {
                    thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public void start() {
        if (this.mRunState.compareAndSet(0, 1)) {
            try {
                SuperThreadPool.INSTANCE.execute(new ThreadWorker(this.mDelegate, this.mSkipSetPriority, this, this.mThreadType, new ALambdaS911S0100000_27(this, 78)), this.mThreadType);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.byt9.pt.ba.convergence.hoo.ThreadProxy", "st", "java/lang/Throwable", ProfileManager.VERSION);
                onThreadExit();
                throw th;
            }
        }
    }
}
