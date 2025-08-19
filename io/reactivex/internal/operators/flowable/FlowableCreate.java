package io.reactivex.internal.operators.flowable;

import X.C1632400sTL;
import X.C1632780sTx;
import X.C1637220sb7;
import X.C19882812k3;
import X.InterfaceC1630620sQT;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632270sT8;
import X.InterfaceC544290LGe;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableCreate<T> extends Flowable<T> {
    public final InterfaceC544290LGe<T> b;
    public final BackpressureStrategy c;

    public static abstract class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {
        public static final long serialVersionUID = 7326289992464377023L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final SequentialDisposable serial = new SequentialDisposable();

        public void onRequested() {
        }

        public void onUnsubscribed() {
        }

        @Override // io.reactivex.Emitter
        public void onComplete() {
            complete();
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
            return this.serial.isDisposed();
        }

        @Override // io.reactivex.FlowableEmitter
        public final long requested() {
            return get();
        }

        @Override // io.reactivex.FlowableEmitter
        public final FlowableEmitter<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.serial.dispose();
            onUnsubscribed();
        }

        public void complete() {
            if (isCancelled()) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                this.serial.dispose();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setDisposable(Disposable disposable) {
            this.serial.update(disposable);
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean tryOnError(Throwable th) {
            return error(th);
        }

        public BaseEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            this.downstream = interfaceC1631510sRu;
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (!tryOnError(th)) {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this, j);
                onRequested();
            }
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT) {
            setDisposable(new CancellableDisposable(interfaceC1630620sQT));
        }

        public boolean error(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isCancelled()) {
                return false;
            }
            try {
                this.downstream.onError(th);
                this.serial.dispose();
                return true;
            } catch (Throwable th2) {
                this.serial.dispose();
                throw th2;
            }
        }
    }

    public static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 2427151001689639875L;
        public volatile boolean done;
        public Throwable error;
        public final C1632780sTx<T> queue;
        public final AtomicInteger wip;

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
        
            if (r2 == 0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
        
            X.C1632400sTL.LIZLLL(r12, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
        
            r7 = r12.wip.addAndGet(-r7);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r12 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r12.wip
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                X.0sRu<? super T> r6 = r12.downstream
                X.0sTx<T> r5 = r12.queue
                r7 = 1
            Le:
                long r10 = r12.get()
                r8 = 0
                r2 = 0
            L16:
                int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                if (r0 == 0) goto L3b
                boolean r0 = r12.isCancelled()
                if (r0 == 0) goto L24
                r5.clear()
                return
            L24:
                boolean r4 = r12.done
                java.lang.Object r1 = r5.poll()
                if (r1 != 0) goto L39
                r0 = 1
            L2d:
                if (r4 == 0) goto L57
                if (r0 == 0) goto L6a
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L71
                r12.error(r0)
                return
            L39:
                r0 = 0
                goto L2d
            L3b:
                boolean r0 = r12.isCancelled()
                if (r0 == 0) goto L45
                r5.clear()
                return
            L45:
                boolean r1 = r12.done
                boolean r0 = r5.isEmpty()
                if (r1 == 0) goto L59
                if (r0 == 0) goto L59
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L75
                r12.error(r0)
                return
            L57:
                if (r0 == 0) goto L6a
            L59:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L60
                X.C1632400sTL.LIZLLL(r12, r2)
            L60:
                java.util.concurrent.atomic.AtomicInteger r1 = r12.wip
                int r0 = -r7
                int r7 = r1.addAndGet(r0)
                if (r7 != 0) goto Le
                return
            L6a:
                r6.onNext(r1)
                r0 = 1
                long r2 = r2 + r0
                goto L16
            L71:
                r12.complete()
                return
            L75:
                r12.complete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCreate.BufferAsyncEmitter.drain():void");
        }

        @Override // io.reactivex.Emitter
        public void onNext(T t2) {
            if (!this.done && !isCancelled()) {
                if (t2 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.queue.offer(t2);
                    drain();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public boolean tryOnError(Throwable th) {
            if (!this.done && !isCancelled()) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                this.error = th;
                this.done = true;
                drain();
                return true;
            }
            return false;
        }

        public BufferAsyncEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, int i) {
            super(interfaceC1631510sRu);
            this.queue = new C1632780sTx<>(i);
            this.wip = new AtomicInteger();
        }
    }

    public static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 4023437720691792495L;
        public volatile boolean done;
        public Throwable error;
        public final AtomicReference<T> queue;
        public final AtomicInteger wip;

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        public void onRequested() {
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        public void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0060, code lost:
        
            if (r2 == 0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0062, code lost:
        
            X.C1632400sTL.LIZLLL(r12, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0065, code lost:
        
            r7 = r12.wip.addAndGet(-r7);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r12 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r12.wip
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                X.0sRu<? super T> r6 = r12.downstream
                java.util.concurrent.atomic.AtomicReference<T> r5 = r12.queue
                r7 = 1
            Le:
                long r10 = r12.get()
                r8 = 0
                r2 = 0
            L16:
                int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                r4 = 0
                r1 = 0
                if (r0 == 0) goto L3d
                boolean r0 = r12.isCancelled()
                if (r0 == 0) goto L26
                r5.lazySet(r1)
                return
            L26:
                boolean r4 = r12.done
                java.lang.Object r1 = r5.getAndSet(r1)
                if (r1 != 0) goto L3b
                r0 = 1
            L2f:
                if (r4 == 0) goto L5c
                if (r0 == 0) goto L6f
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L76
                r12.error(r0)
                return
            L3b:
                r0 = 0
                goto L2f
            L3d:
                boolean r0 = r12.isCancelled()
                if (r0 == 0) goto L47
                r5.lazySet(r1)
                return
            L47:
                boolean r1 = r12.done
                java.lang.Object r0 = r5.get()
                if (r0 != 0) goto L50
                r4 = 1
            L50:
                if (r1 == 0) goto L5e
                if (r4 == 0) goto L5e
                java.lang.Throwable r0 = r12.error
                if (r0 == 0) goto L7a
                r12.error(r0)
                return
            L5c:
                if (r0 == 0) goto L6f
            L5e:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L65
                X.C1632400sTL.LIZLLL(r12, r2)
            L65:
                java.util.concurrent.atomic.AtomicInteger r1 = r12.wip
                int r0 = -r7
                int r7 = r1.addAndGet(r0)
                if (r7 != 0) goto Le
                return
            L6f:
                r6.onNext(r1)
                r0 = 1
                long r2 = r2 + r0
                goto L16
            L76:
                r12.complete()
                return
            L7a:
                r12.complete()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCreate.LatestAsyncEmitter.drain():void");
        }

        public LatestAsyncEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
            this.queue = new AtomicReference<>();
            this.wip = new AtomicInteger();
        }

        @Override // io.reactivex.Emitter
        public void onNext(T t2) {
            if (!this.done && !isCancelled()) {
                if (t2 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.queue.set(t2);
                    drain();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public boolean tryOnError(Throwable th) {
            if (!this.done && !isCancelled()) {
                if (th == null) {
                    onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
                }
                this.error = th;
                this.done = true;
                drain();
                return true;
            }
            return false;
        }
    }

    public static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {
        public static final long serialVersionUID = 4883307006032401862L;
        public volatile boolean done;
        public final BaseEmitter<T> emitter;
        public final AtomicThrowable error = new AtomicThrowable();
        public final InterfaceC1632270sT8<T> queue = new C1632780sTx(16);

        @Override // io.reactivex.FlowableEmitter
        public FlowableEmitter<T> serialize() {
            return this;
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean isCancelled() {
            return this.emitter.isCancelled();
        }

        @Override // io.reactivex.FlowableEmitter
        public long requested() {
            return this.emitter.requested();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        @Override // io.reactivex.Emitter
        public void onComplete() {
            if (!this.emitter.isCancelled() && !this.done) {
                this.done = true;
                drain();
            }
        }

        public void drainLoop() {
            boolean z;
            BaseEmitter<T> baseEmitter = this.emitter;
            InterfaceC1632270sT8<T> interfaceC1632270sT8 = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int iAddAndGet = 1;
            while (!baseEmitter.isCancelled()) {
                if (atomicThrowable.get() != null) {
                    interfaceC1632270sT8.clear();
                    baseEmitter.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z2 = this.done;
                T tPoll = interfaceC1632270sT8.poll();
                if (tPoll == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z2) {
                    if (z) {
                        baseEmitter.onComplete();
                        return;
                    }
                } else if (z) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                baseEmitter.onNext(tPoll);
            }
            interfaceC1632270sT8.clear();
        }

        @Override // io.reactivex.FlowableEmitter
        public void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT) {
            this.emitter.setCancellable(interfaceC1630620sQT);
        }

        @Override // io.reactivex.FlowableEmitter
        public void setDisposable(Disposable disposable) {
            this.emitter.setDisposable(disposable);
        }

        @Override // io.reactivex.Emitter
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public SerializedEmitter(BaseEmitter<T> baseEmitter) {
            this.emitter = baseEmitter;
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean tryOnError(Throwable th) {
            if (!this.emitter.isCancelled() && !this.done) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.Emitter
        public void onNext(T t2) {
            if (!this.emitter.isCancelled() && !this.done) {
                if (t2 == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.emitter.onNext(t2);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    InterfaceC1632270sT8<T> interfaceC1632270sT8 = this.queue;
                    synchronized (interfaceC1632270sT8) {
                        interfaceC1632270sT8.offer(t2);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
                drainLoop();
            }
        }
    }

    public static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        public static final long serialVersionUID = 338953216916120960L;

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        public void onOverflow() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }

        public ErrorAsyncEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
        }
    }

    public static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        public static final long serialVersionUID = 8360058422307496563L;

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        public void onOverflow() {
        }

        public DropAsyncEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
        }
    }

    public static final class MissingEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 3776720187248809713L;

        public MissingEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
        }

        @Override // io.reactivex.Emitter
        public void onNext(T t2) {
            long j;
            if (isCancelled()) {
                return;
            }
            if (t2 != null) {
                this.downstream.onNext(t2);
                do {
                    j = get();
                    if (j == 0) {
                        return;
                    }
                } while (!compareAndSet(j, j - 1));
                return;
            }
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        }
    }

    public static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        public static final long serialVersionUID = 4127754106204442833L;

        public abstract void onOverflow();

        public NoOverflowBaseAsyncEmitter(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(interfaceC1631510sRu);
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t2) {
            if (isCancelled()) {
                return;
            }
            if (t2 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() != 0) {
                this.downstream.onNext(t2);
                C1632400sTL.LIZLLL(this, 1L);
            } else {
                onOverflow();
            }
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
        BaseEmitter missingEmitter;
        int i = C1637220sb7.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        missingEmitter = new BufferAsyncEmitter(interfaceC1631510sRu, Flowable.a);
                    } else {
                        missingEmitter = new LatestAsyncEmitter(interfaceC1631510sRu);
                    }
                } else {
                    missingEmitter = new DropAsyncEmitter(interfaceC1631510sRu);
                }
            } else {
                missingEmitter = new ErrorAsyncEmitter(interfaceC1631510sRu);
            }
        } else {
            missingEmitter = new MissingEmitter(interfaceC1631510sRu);
        }
        interfaceC1631510sRu.onSubscribe(missingEmitter);
        try {
            this.b.LIZ(missingEmitter);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            missingEmitter.onError(th);
        }
    }

    public FlowableCreate(InterfaceC544290LGe<T> interfaceC544290LGe, BackpressureStrategy backpressureStrategy) {
        this.b = interfaceC544290LGe;
        this.c = backpressureStrategy;
    }
}
