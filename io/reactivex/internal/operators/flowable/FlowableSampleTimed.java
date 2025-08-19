package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C1633030sUM;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableSampleTimed<T> extends AbstractC1632210sT2<T, T> {
    public final long c;
    public final TimeUnit d;
    public final Scheduler e;
    public final boolean f;

    public static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        public static final long serialVersionUID = -7139995637533111443L;
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            emit();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        public void complete() {
            this.downstream.onComplete();
        }

        public SampleTimedNoLast(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(interfaceC1631510sRu, j, timeUnit, scheduler);
        }
    }

    public static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements InterfaceC1630820sQn<T>, Subscription, Runnable {
        public static final long serialVersionUID = -3517602651313910099L;
        public CallbackRunnable _d_p;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final long period;
        public final Scheduler scheduler;
        public final TimeUnit unit;
        public Subscription upstream;
        public final AtomicLong requested = new AtomicLong();
        public final SequentialDisposable timer = new SequentialDisposable();

        public abstract void complete();

        public void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            cancelTimer();
            complete();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            cancelTimer();
            this.upstream.cancel();
        }

        public void emit() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.requested.get() != 0) {
                    this.downstream.onNext(andSet);
                    C1632400sTL.LIZLLL(this.requested, 1L);
                } else {
                    cancel();
                    this.downstream.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            lazySet(t2);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            cancelTimer();
            this.downstream.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                SequentialDisposable sequentialDisposable = this.timer;
                Scheduler scheduler = this.scheduler;
                long j = this.period;
                sequentialDisposable.replace(scheduler.schedulePeriodicallyDirect(this, j, j, this.unit));
                subscription.request(Long.MAX_VALUE);
            }
        }

        public SampleTimedSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.downstream = interfaceC1631510sRu;
            this.period = j;
            this.unit = timeUnit;
            this.scheduler = scheduler;
        }
    }

    public static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {
        public static final long serialVersionUID = -7139995637533111443L;
        public CallbackRunnable _d_p;
        public final AtomicInteger wip;

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        public void complete() {
            emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }

        public SampleTimedEmitLast(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(interfaceC1631510sRu, j, timeUnit, scheduler);
            this.wip = new AtomicInteger(1);
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        C1633030sUM c1633030sUM = new C1633030sUM(interfaceC1631510sRu);
        if (this.f) {
            this.b.LJJIJIL(new SampleTimedEmitLast(c1633030sUM, this.c, this.d, this.e));
        } else {
            this.b.LJJIJIL(new SampleTimedNoLast(c1633030sUM, this.c, this.d, this.e));
        }
    }

    public FlowableSampleTimed(Flowable flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(flowable);
        this.c = j;
        this.d = timeUnit;
        this.e = scheduler;
        this.f = false;
    }
}
