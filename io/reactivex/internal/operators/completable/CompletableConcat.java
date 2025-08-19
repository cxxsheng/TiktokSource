package io.reactivex.internal.operators.completable;

import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1629260sOH;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1632100sSr;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class CompletableConcat extends Completable {
    public final Publisher<? extends CompletableSource> a;
    public final int b;

    public static final class CompletableConcatSubscriber extends AtomicInteger implements InterfaceC1630820sQn<CompletableSource>, Disposable {
        public static final long serialVersionUID = 9032184911934499404L;
        public volatile boolean active;
        public int consumed;
        public volatile boolean done;
        public final InterfaceC1629260sOH downstream;
        public final int limit;
        public final int prefetch;
        public InterfaceC1630070sPa<CompletableSource> queue;
        public int sourceFused;
        public Subscription upstream;
        public final ConcatInnerObserver inner = new ConcatInnerObserver(this);
        public final AtomicBoolean once = new AtomicBoolean();

        public static final class ConcatInnerObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH {
            public static final long serialVersionUID = -5454794857847146511L;
            public final CompletableConcatSubscriber parent;

            @Override // X.InterfaceC1629260sOH
            public void onComplete() throws Throwable {
                this.parent.innerComplete();
            }

            @Override // X.InterfaceC1629260sOH
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            public ConcatInnerObserver(CompletableConcatSubscriber completableConcatSubscriber) {
                this.parent = completableConcatSubscriber;
            }

            @Override // X.InterfaceC1629260sOH
            public void onError(Throwable th) {
                this.parent.innerError(th);
            }
        }

        public void innerComplete() throws Throwable {
            this.active = false;
            drain();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() throws Throwable {
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.cancel();
            DisposableHelper.dispose(this.inner);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.inner.get());
        }

        public void request() {
            if (this.sourceFused != 1) {
                int i = this.consumed + 1;
                if (i == this.limit) {
                    this.consumed = 0;
                    this.upstream.request(i);
                } else {
                    this.consumed = i;
                }
            }
        }

        public void drain() throws Throwable {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            while (!isDisposed()) {
                if (!this.active) {
                    boolean z2 = this.done;
                    try {
                        CompletableSource completableSourcePoll = this.queue.poll();
                        if (completableSourcePoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z2) {
                            if (z) {
                                if (this.once.compareAndSet(false, true)) {
                                    this.downstream.onComplete();
                                    return;
                                }
                                return;
                            }
                        } else if (!z) {
                        }
                        this.active = true;
                        completableSourcePoll.subscribe(this.inner);
                        request();
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        innerError(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        public void innerError(Throwable th) {
            if (this.once.compareAndSet(false, true)) {
                this.upstream.cancel();
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.once.compareAndSet(false, true)) {
                DisposableHelper.dispose(this.inner);
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(CompletableSource completableSource) throws Throwable {
            if (this.sourceFused == 0 && !this.queue.offer(completableSource)) {
                onError(new MissingBackpressureException());
            } else {
                drain();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) throws Throwable {
            long j;
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                int i = this.prefetch;
                if (i == Integer.MAX_VALUE) {
                    j = Long.MAX_VALUE;
                } else {
                    j = i;
                }
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceFused = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceFused = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        subscription.request(j);
                        return;
                    }
                }
                if (this.prefetch == Integer.MAX_VALUE) {
                    this.queue = new C1632780sTx(Flowable.a);
                } else {
                    this.queue = new SpscArrayQueue(this.prefetch);
                }
                this.downstream.onSubscribe(this);
                subscription.request(j);
            }
        }

        public CompletableConcatSubscriber(InterfaceC1629260sOH interfaceC1629260sOH, int i) {
            this.downstream = interfaceC1629260sOH;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new CompletableConcatSubscriber(interfaceC1629260sOH, this.b));
    }

    public CompletableConcat(Publisher<? extends CompletableSource> publisher, int i) {
        this.a = publisher;
        this.b = i;
    }
}
