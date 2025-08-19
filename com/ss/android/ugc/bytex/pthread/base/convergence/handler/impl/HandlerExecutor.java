package com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl;

import android.os.Message;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadExecutePolicy;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IMessageQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HandlerExecutor implements IHandlerExecutor {
    public volatile Thread currentThread;
    public final Executor executor;
    public final long keepAliveTime;
    public final IMessageQueue messageQueue;
    public final IThreadExecutePolicy threadPolicy;
    public final Worker worker;
    public final AtomicBoolean working = new AtomicBoolean(false);

    public final class Worker implements Runnable {
        public final IMessageQueue messageQueue;

        public Worker(IMessageQueue iMessageQueue) {
            this.messageQueue = iMessageQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread thread = Thread.currentThread();
            try {
                HandlerExecutor.this.currentThread = thread;
                IThreadExecutePolicy iThreadExecutePolicy = HandlerExecutor.this.threadPolicy;
                Intrinsics.checkExpressionValueIsNotNull(thread, "thread");
                iThreadExecutePolicy.onThreadStartUp(thread);
                while (true) {
                    Message messagePollMessage = this.messageQueue.pollMessage(HandlerExecutor.this.keepAliveTime);
                    if (messagePollMessage != null) {
                        messagePollMessage.getTarget().dispatchMessage(messagePollMessage);
                        messagePollMessage.recycle();
                    } else if (HandlerExecutor.this.releaseWorker()) {
                        try {
                            HandlerExecutor.this.currentThread = null;
                            HandlerExecutor.this.threadPolicy.onThreadRelease(thread);
                            return;
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    HandlerExecutor.this.currentThread = null;
                    IThreadExecutePolicy iThreadExecutePolicy2 = HandlerExecutor.this.threadPolicy;
                    Intrinsics.checkExpressionValueIsNotNull(thread, "thread");
                    iThreadExecutePolicy2.onThreadRelease(thread);
                    throw th;
                } finally {
                }
            }
        }
    }

    public HandlerExecutor(IMessageQueue iMessageQueue, Executor executor, long j, IThreadExecutePolicy iThreadExecutePolicy) {
        this.messageQueue = iMessageQueue;
        this.executor = executor;
        this.keepAliveTime = j;
        this.threadPolicy = iThreadExecutePolicy;
        this.worker = new Worker(iMessageQueue);
    }

    public final boolean addWorker() {
        if (this.messageQueue.isEmpty() || !this.working.compareAndSet(false, true)) {
            return false;
        }
        this.executor.execute(this.worker);
        return true;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor
    public void dispatchMessage(Message message) {
        this.messageQueue.enqueueMessage(message);
        addWorker();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor
    public IMessageQueue getQueue() {
        return this.messageQueue;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerExecutor
    public boolean isCurrentThread() {
        Thread thread = this.currentThread;
        if (thread != null) {
            return Intrinsics.areEqual(Thread.currentThread(), thread);
        }
        return false;
    }

    public final boolean releaseWorker() {
        return this.messageQueue.isEmpty() && this.working.compareAndSet(true, false);
    }
}
