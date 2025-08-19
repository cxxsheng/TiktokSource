package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import X.InterfaceC1630820sQn;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class CompletableMerge extends Completable {
    public final Publisher<? extends CompletableSource> a;
    public final int b;
    public final boolean c;

    public static final class CompletableMergeSubscriber extends AtomicInteger implements InterfaceC1630820sQn<CompletableSource>, Disposable {
        public static final long serialVersionUID = -2108443387387077490L;
        public final boolean delayErrors;
        public final InterfaceC1629260sOH downstream;
        public final int maxConcurrency;
        public Subscription upstream;
        public final CompositeDisposable set = new CompositeDisposable();
        public final AtomicThrowable error = new AtomicThrowable();

        public final class MergeInnerObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable {
            public static final long serialVersionUID = 251330541679988317L;

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // X.InterfaceC1629260sOH
            public void onComplete() {
                CompletableMergeSubscriber.this.innerComplete(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // X.InterfaceC1629260sOH
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public MergeInnerObserver() {
            }

            @Override // X.InterfaceC1629260sOH
            public void onError(Throwable th) {
                CompletableMergeSubscriber.this.innerError(this, th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.cancel();
            this.set.dispose();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (decrementAndGet() == 0) {
                if (this.error.get() != null) {
                    this.downstream.onError(this.error.terminate());
                } else {
                    this.downstream.onComplete();
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(CompletableSource completableSource) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.set.add(mergeInnerObserver);
            completableSource.subscribe(mergeInnerObserver);
        }

        public void innerComplete(MergeInnerObserver mergeInnerObserver) {
            this.set.delete(mergeInnerObserver);
            if (decrementAndGet() == 0) {
                Throwable th = this.error.get();
                if (th != null) {
                    this.downstream.onError(th);
                    return;
                } else {
                    this.downstream.onComplete();
                    return;
                }
            }
            if (this.maxConcurrency == Integer.MAX_VALUE) {
                return;
            }
            this.upstream.request(1L);
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i);
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (!this.delayErrors) {
                this.set.dispose();
                if (this.error.addThrowable(th)) {
                    if (getAndSet(0) > 0) {
                        this.downstream.onError(this.error.terminate());
                        return;
                    }
                    return;
                }
                RxJavaPlugins.LIZJ(th);
                return;
            }
            if (this.error.addThrowable(th)) {
                if (decrementAndGet() != 0) {
                    return;
                }
                this.downstream.onError(this.error.terminate());
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        public void innerError(MergeInnerObserver mergeInnerObserver, Throwable th) {
            this.set.delete(mergeInnerObserver);
            if (!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
                if (this.error.addThrowable(th)) {
                    if (getAndSet(0) > 0) {
                        this.downstream.onError(this.error.terminate());
                        return;
                    }
                    return;
                }
                RxJavaPlugins.LIZJ(th);
                return;
            }
            if (this.error.addThrowable(th)) {
                if (decrementAndGet() == 0) {
                    this.downstream.onError(this.error.terminate());
                    return;
                } else {
                    if (this.maxConcurrency == Integer.MAX_VALUE) {
                        return;
                    }
                    this.upstream.request(1L);
                    return;
                }
            }
            RxJavaPlugins.LIZJ(th);
        }

        public CompletableMergeSubscriber(InterfaceC1629260sOH interfaceC1629260sOH, int i, boolean z) {
            this.downstream = interfaceC1629260sOH;
            this.maxConcurrency = i;
            this.delayErrors = z;
            lazySet(1);
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new CompletableMergeSubscriber(interfaceC1629260sOH, this.b, this.c));
    }

    public CompletableMerge(Publisher<? extends CompletableSource> publisher, int i, boolean z) {
        this.a = publisher;
        this.b = i;
        this.c = z;
    }
}
