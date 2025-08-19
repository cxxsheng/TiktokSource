package io.reactivex.internal.operators.flowable;

import X.AbstractC1633840sVf;
import X.C1632400sTL;
import X.InterfaceC1631510sRu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableIntervalRange extends Flowable<Long> {
    public final Scheduler b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final TimeUnit g;

    public static final class IntervalRangeSubscriber extends AtomicLong implements Subscription, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public CallbackRunnable _d_p;
        public long count;
        public final InterfaceC1631510sRu<? super Long> downstream;
        public final long end;
        public final AtomicReference<Disposable> resource = new AtomicReference<>();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        @Override // java.lang.Runnable
        public void run() {
            Disposable disposable = this.resource.get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                long j = get();
                if (j != 0) {
                    long j2 = this.count;
                    this.downstream.onNext(Long.valueOf(j2));
                    if (j2 == this.end) {
                        if (this.resource.get() != disposableHelper) {
                            this.downstream.onComplete();
                        }
                        DisposableHelper.dispose(this.resource);
                        return;
                    } else {
                        this.count = j2 + 1;
                        if (j != Long.MAX_VALUE) {
                            decrementAndGet();
                            return;
                        }
                        return;
                    }
                }
                InterfaceC1631510sRu<? super Long> interfaceC1631510sRu = this.downstream;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't deliver value ");
                sb.append(this.count);
                sb.append(" due to lack of requests");
                interfaceC1631510sRu.onError(new MissingBackpressureException(StringBuilderCache.release(sb)));
                DisposableHelper.dispose(this.resource);
            }
        }

        public void setResource(Disposable disposable) {
            DisposableHelper.setOnce(this.resource, disposable);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this, j);
            }
        }

        public IntervalRangeSubscriber(InterfaceC1631510sRu<? super Long> interfaceC1631510sRu, long j, long j2) {
            this.downstream = interfaceC1631510sRu;
            this.count = j;
            this.end = j2;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super Long> interfaceC1631510sRu) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(interfaceC1631510sRu, this.c, this.d);
        interfaceC1631510sRu.onSubscribe(intervalRangeSubscriber);
        Scheduler scheduler = this.b;
        if (scheduler instanceof TrampolineScheduler) {
            AbstractC1633840sVf abstractC1633840sVfCreateWorker = scheduler.createWorker();
            intervalRangeSubscriber.setResource(abstractC1633840sVfCreateWorker);
            abstractC1633840sVfCreateWorker.LIZLLL(intervalRangeSubscriber, this.e, this.f, this.g);
            return;
        }
        intervalRangeSubscriber.setResource(scheduler.schedulePeriodicallyDirect(intervalRangeSubscriber, this.e, this.f, this.g));
    }

    public FlowableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        this.e = j3;
        this.f = j4;
        this.g = timeUnit;
        this.b = scheduler;
        this.c = j;
        this.d = j2;
    }
}
