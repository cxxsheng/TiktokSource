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
public final class FlowableInterval extends Flowable<Long> {
    public final Scheduler b;
    public final long c;
    public final long d;
    public final TimeUnit e;

    public static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {
        public static final long serialVersionUID = -2809475196591179431L;
        public CallbackRunnable _d_p;
        public long count;
        public final InterfaceC1631510sRu<? super Long> downstream;
        public final AtomicReference<Disposable> resource = new AtomicReference<>();

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.resource.get() != DisposableHelper.DISPOSED) {
                if (get() != 0) {
                    InterfaceC1631510sRu<? super Long> interfaceC1631510sRu = this.downstream;
                    long j = this.count;
                    this.count = j + 1;
                    interfaceC1631510sRu.onNext(Long.valueOf(j));
                    C1632400sTL.LIZLLL(this, 1L);
                    return;
                }
                InterfaceC1631510sRu<? super Long> interfaceC1631510sRu2 = this.downstream;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't deliver value ");
                sb.append(this.count);
                sb.append(" due to lack of requests");
                interfaceC1631510sRu2.onError(new MissingBackpressureException(StringBuilderCache.release(sb)));
                DisposableHelper.dispose(this.resource);
            }
        }

        public void setResource(Disposable disposable) {
            DisposableHelper.setOnce(this.resource, disposable);
        }

        public IntervalSubscriber(InterfaceC1631510sRu<? super Long> interfaceC1631510sRu) {
            this.downstream = interfaceC1631510sRu;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this, j);
            }
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super Long> interfaceC1631510sRu) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(interfaceC1631510sRu);
        interfaceC1631510sRu.onSubscribe(intervalSubscriber);
        Scheduler scheduler = this.b;
        if (scheduler instanceof TrampolineScheduler) {
            AbstractC1633840sVf abstractC1633840sVfCreateWorker = scheduler.createWorker();
            intervalSubscriber.setResource(abstractC1633840sVfCreateWorker);
            abstractC1633840sVfCreateWorker.LIZLLL(intervalSubscriber, this.c, this.d, this.e);
            return;
        }
        intervalSubscriber.setResource(scheduler.schedulePeriodicallyDirect(intervalSubscriber, this.c, this.d, this.e));
    }

    public FlowableInterval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.b = scheduler;
    }
}
