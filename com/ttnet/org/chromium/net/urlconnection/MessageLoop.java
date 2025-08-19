package com.ttnet.org.chromium.net.urlconnection;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes41.dex */
public class MessageLoop implements Executor {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final AtomicBoolean mDisableValidThreadAssert = new AtomicBoolean(false);
    public boolean mLoopFailed;
    public boolean mLoopRunning;
    public InterruptedIOException mPriorInterruptedIOException;
    public RuntimeException mPriorRuntimeException;
    public long mThreadId = -1;
    public final BlockingQueue<Runnable> mQueue = new LinkedBlockingQueue();

    public void quit() {
        this.mLoopRunning = false;
    }

    public void reset() {
        this.mLoopFailed = false;
    }

    public boolean hasLoopFailed() {
        return this.mLoopFailed;
    }

    public boolean isRunning() {
        return this.mLoopRunning;
    }

    public void loop() throws InterruptedIOException {
        loop(0);
    }

    private boolean calledOnValidThread() {
        if (mDisableValidThreadAssert.get()) {
            return true;
        }
        long j = this.mThreadId;
        if (j == -1) {
            this.mThreadId = ThreadMethodProxy.currentThread().getId();
            return true;
        }
        if (j == ThreadMethodProxy.currentThread().getId()) {
            return true;
        }
        return false;
    }

    public static void disableVaildThreadAssert(boolean z) {
        mDisableValidThreadAssert.set(z);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws InterruptedException {
        if (runnable != null) {
            try {
                this.mQueue.put(runnable);
                return;
            } catch (InterruptedException e) {
                throw new RejectedExecutionException(e);
            }
        }
        throw new IllegalArgumentException();
    }

    public void loop(int i) throws InterruptedIOException {
        long jNanoTime = System.nanoTime();
        long jConvert = TimeUnit.NANOSECONDS.convert(i, TimeUnit.MILLISECONDS);
        if (this.mLoopFailed) {
            InterruptedIOException interruptedIOException = this.mPriorInterruptedIOException;
            if (interruptedIOException != null) {
                throw interruptedIOException;
            }
            throw this.mPriorRuntimeException;
        }
        if (!this.mLoopRunning) {
            this.mLoopRunning = true;
            while (this.mLoopRunning) {
                if (i == 0) {
                    try {
                        take(false, 0L).run();
                    } catch (SocketTimeoutException e) {
                        this.mLoopRunning = false;
                        this.mLoopFailed = true;
                        throw e;
                    } catch (InterruptedIOException e2) {
                        this.mLoopRunning = false;
                        this.mLoopFailed = true;
                        this.mPriorInterruptedIOException = e2;
                        throw e2;
                    } catch (RuntimeException e3) {
                        this.mLoopRunning = false;
                        this.mLoopFailed = true;
                        this.mPriorRuntimeException = e3;
                        throw e3;
                    }
                } else {
                    take(true, (jConvert - System.nanoTime()) + jNanoTime).run();
                }
            }
            return;
        }
        throw new IllegalStateException("Cannot run loop when it is already running.");
    }

    private Runnable take(boolean z, long j) throws InterruptedException, InterruptedIOException {
        Runnable runnablePoll;
        try {
            if (!z) {
                runnablePoll = this.mQueue.take();
            } else {
                runnablePoll = this.mQueue.poll(j, TimeUnit.NANOSECONDS);
            }
            if (runnablePoll != null) {
                return runnablePoll;
            }
            throw new SocketTimeoutException("ttnet");
        } catch (InterruptedException e) {
            InterruptedIOException interruptedIOException = new InterruptedIOException();
            interruptedIOException.initCause(e);
            throw interruptedIOException;
        }
    }
}
