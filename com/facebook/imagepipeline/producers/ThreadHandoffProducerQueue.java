package com.facebook.imagepipeline.producers;

import X.AbstractC1888160z7r;
import com.facebook.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public final class ThreadHandoffProducerQueue {
    public boolean LIZ;
    public final Deque<Runnable> LIZIZ;
    public final Executor LIZJ;

    public synchronized boolean isQueueing() {
        return this.LIZ;
    }

    public synchronized void startQueueing() {
        this.LIZ = true;
    }

    public synchronized void stopQueuing() {
        this.LIZ = false;
        while (!((ArrayDeque) this.LIZIZ).isEmpty()) {
            this.LIZJ.execute(this.LIZIZ.pop());
        }
        ((ArrayDeque) this.LIZIZ).clear();
    }

    public synchronized void remove(Runnable runnable) {
        ((ArrayDeque) this.LIZIZ).remove(runnable);
    }

    public ThreadHandoffProducerQueue(Executor executor) {
        Preconditions.checkNotNull(executor);
        this.LIZJ = executor;
        this.LIZIZ = new ArrayDeque<Runnable>() { // from class: com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue.1
            @Override // java.util.ArrayDeque, java.util.Deque
            public Runnable pop() {
                Runnable runnable = (Runnable) super.pop();
                if (runnable instanceof AbstractC1888160z7r) {
                    ((AbstractC1888160z7r) runnable).dequeue();
                }
                return runnable;
            }

            @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
            public boolean add(Runnable runnable) {
                if (runnable instanceof AbstractC1888160z7r) {
                    ((AbstractC1888160z7r) runnable).enqueue();
                }
                return super.add((AnonymousClass1) runnable);
            }
        };
    }

    public synchronized void addToQueueOrExecute(Runnable runnable) {
        if (this.LIZ) {
            this.LIZIZ.add(runnable);
        } else {
            this.LIZJ.execute(runnable);
        }
    }
}
