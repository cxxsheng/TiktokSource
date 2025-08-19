package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1633840sVf;
import X.C1632400sTL;
import X.C1633030sUM;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableDebounceTimed<T> extends AbstractC1632210sT2<T, T> {
    public final long c;
    public final TimeUnit d;
    public final Scheduler e;

    public static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {
        public static final long serialVersionUID = 6812032969491025141L;
        public CallbackRunnable _d_p;
        public final long idx;
        public final AtomicBoolean once = new AtomicBoolean();
        public final DebounceTimedSubscriber<T> parent;
        public final T value;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == DisposableHelper.DISPOSED) {
                return true;
            }
            return false;
        }

        public void emit() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.emit(this.idx, this.value, this);
            }
        }

        public void setResource(Disposable disposable) {
            DisposableHelper.replace(this, disposable);
        }

        public DebounceEmitter(T t2, long j, DebounceTimedSubscriber<T> debounceTimedSubscriber) {
            this.value = t2;
            this.idx = j;
            this.parent = debounceTimedSubscriber;
        }
    }

    public static final class DebounceTimedSubscriber<T> extends AtomicLong implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = -9102637559663639004L;
        public boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
        public volatile long index;
        public final long timeout;
        public Disposable timer;
        public final TimeUnit unit;
        public Subscription upstream;
        public final AbstractC1633840sVf worker;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            this.worker.dispose();
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            Disposable disposable = this.timer;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
            if (debounceEmitter != null) {
                debounceEmitter.emit();
            }
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this, j);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.done = true;
            Disposable disposable = this.timer;
            if (disposable != null) {
                disposable.dispose();
            }
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            if (this.done) {
                return;
            }
            long j = this.index + 1;
            this.index = j;
            Disposable disposable = this.timer;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(t2, j, this);
            this.timer = debounceEmitter;
            debounceEmitter.setResource(this.worker.LIZJ(debounceEmitter, this.timeout, this.unit));
        }

        public void emit(long j, T t2, DebounceEmitter<T> debounceEmitter) {
            if (j == this.index) {
                if (get() != 0) {
                    this.downstream.onNext(t2);
                    C1632400sTL.LIZLLL(this, 1L);
                    debounceEmitter.dispose();
                } else {
                    cancel();
                    this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                }
            }
        }

        public DebounceTimedSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, TimeUnit timeUnit, AbstractC1633840sVf abstractC1633840sVf) {
            this.downstream = interfaceC1631510sRu;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = abstractC1633840sVf;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new DebounceTimedSubscriber(new C1633030sUM(interfaceC1631510sRu), this.c, this.d, this.e.createWorker()));
    }

    public FlowableDebounceTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(flowable);
        this.c = j;
        this.d = timeUnit;
        this.e = scheduler;
    }
}
