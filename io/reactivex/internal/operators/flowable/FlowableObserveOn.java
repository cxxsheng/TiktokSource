package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.AbstractC1633840sVf;
import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632290sTA;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableObserveOn<T> extends AbstractC1632210sT2<T, T> {
    public final Scheduler c;
    public final boolean d;
    public final int e;

    public static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC1630820sQn<T>, Runnable {
        public static final long serialVersionUID = -8241002408341274697L;
        public CallbackRunnable _d_p;
        public volatile boolean cancelled;
        public final boolean delayError;
        public volatile boolean done;
        public Throwable error;
        public final int limit;
        public boolean outputFused;
        public final int prefetch;
        public long produced;
        public InterfaceC1630070sPa<T> queue;
        public final AtomicLong requested = new AtomicLong();
        public int sourceMode;
        public Subscription upstream;
        public final AbstractC1633840sVf worker;

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public abstract /* synthetic */ void onSubscribe(Subscription subscription);

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public abstract /* synthetic */ T poll();

        public abstract void runAsync();

        public abstract void runBackfused();

        public abstract void runSync();

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public final void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // X.InterfaceC1631510sRu
        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                trySchedule();
            }
        }

        public final void trySchedule() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.LIZIZ(this);
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.outputFused) {
                runBackfused();
            } else if (this.sourceMode == 1) {
                runSync();
            } else {
                runAsync();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                trySchedule();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public final int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // X.InterfaceC1631510sRu
        public final void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.error = th;
            this.done = true;
            trySchedule();
        }

        @Override // X.InterfaceC1631510sRu
        public final void onNext(T t2) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(t2)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            trySchedule();
        }

        public BaseObserveOnSubscriber(AbstractC1633840sVf abstractC1633840sVf, boolean z, int i) {
            this.worker = abstractC1633840sVf;
            this.delayError = z;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        public final boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<?> interfaceC1631510sRu) {
            if (this.cancelled) {
                clear();
                return true;
            }
            if (z) {
                if (this.delayError) {
                    if (z2) {
                        this.cancelled = true;
                        Throwable th = this.error;
                        if (th != null) {
                            interfaceC1631510sRu.onError(th);
                        } else {
                            interfaceC1631510sRu.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.cancelled = true;
                    clear();
                    interfaceC1631510sRu.onError(th2);
                    this.worker.dispose();
                    return true;
                }
                if (z2) {
                    this.cancelled = true;
                    interfaceC1631510sRu.onComplete();
                    this.worker.dispose();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        public static final long serialVersionUID = 644624475404284533L;
        public CallbackRunnable _d_p;
        public long consumed;
        public final InterfaceC1632290sTA<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public T poll() {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j = this.consumed + 1;
                if (j == this.limit) {
                    this.consumed = 0L;
                    this.upstream.request(j);
                } else {
                    this.consumed = j;
                    return tPoll;
                }
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() throws Throwable {
            boolean z;
            InterfaceC1632290sTA<? super T> interfaceC1632290sTA = this.downstream;
            InterfaceC1630070sPa<T> interfaceC1630070sPa = this.queue;
            long j = this.produced;
            long j2 = this.consumed;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.requested.get();
                while (true) {
                    if (j != j3) {
                        boolean z2 = this.done;
                        try {
                            T tPoll = interfaceC1630070sPa.poll();
                            if (tPoll == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (checkTerminated(z2, z, interfaceC1632290sTA)) {
                                return;
                            }
                            if (z) {
                                break;
                            }
                            if (interfaceC1632290sTA.LIZJ(tPoll)) {
                                j++;
                            }
                            j2++;
                            if (j2 == this.limit) {
                                this.upstream.request(j2);
                                j2 = 0;
                            }
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            this.cancelled = true;
                            this.upstream.cancel();
                            interfaceC1630070sPa.clear();
                            interfaceC1632290sTA.onError(th);
                            this.worker.dispose();
                            return;
                        }
                    } else if (checkTerminated(this.done, interfaceC1630070sPa.isEmpty(), interfaceC1632290sTA)) {
                        return;
                    }
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.produced = j;
                    this.consumed = j2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() throws Throwable {
            InterfaceC1632290sTA<? super T> interfaceC1632290sTA = this.downstream;
            InterfaceC1630070sPa<T> interfaceC1630070sPa = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        T tPoll = interfaceC1630070sPa.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            interfaceC1632290sTA.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (interfaceC1632290sTA.LIZJ(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC1632290sTA.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (interfaceC1630070sPa.isEmpty()) {
                    this.cancelled = true;
                    interfaceC1632290sTA.onComplete();
                    this.worker.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.produced = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        public ObserveOnConditionalSubscriber(InterfaceC1632290sTA<? super T> interfaceC1632290sTA, AbstractC1633840sVf abstractC1633840sVf, boolean z, int i) {
            super(abstractC1633840sVf, z, i);
            this.downstream = interfaceC1632290sTA;
        }
    }

    public static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> {
        public static final long serialVersionUID = -4547113800637756442L;
        public CallbackRunnable _d_p;
        public final InterfaceC1631510sRu<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public T poll() {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j = this.produced + 1;
                if (j == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j);
                } else {
                    this.produced = j;
                    return tPoll;
                }
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() throws Throwable {
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
            InterfaceC1630070sPa<T> interfaceC1630070sPa = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        T tPoll = interfaceC1630070sPa.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            interfaceC1631510sRu.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        interfaceC1631510sRu.onNext(tPoll);
                        j++;
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        interfaceC1631510sRu.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (interfaceC1630070sPa.isEmpty()) {
                    this.cancelled = true;
                    interfaceC1631510sRu.onComplete();
                    this.worker.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.produced = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() throws Throwable {
            boolean z;
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
            InterfaceC1630070sPa<T> interfaceC1630070sPa = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.requested.get();
                while (true) {
                    if (j != jAddAndGet) {
                        boolean z2 = this.done;
                        try {
                            T tPoll = interfaceC1630070sPa.poll();
                            if (tPoll == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (checkTerminated(z2, z, interfaceC1631510sRu)) {
                                return;
                            }
                            if (z) {
                                break;
                            }
                            interfaceC1631510sRu.onNext(tPoll);
                            j++;
                            if (j == this.limit) {
                                if (jAddAndGet != Long.MAX_VALUE) {
                                    jAddAndGet = this.requested.addAndGet(-j);
                                }
                                this.upstream.request(j);
                                j = 0;
                            }
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            this.cancelled = true;
                            this.upstream.cancel();
                            interfaceC1630070sPa.clear();
                            interfaceC1631510sRu.onError(th);
                            this.worker.dispose();
                            return;
                        }
                    } else if (checkTerminated(this.done, interfaceC1630070sPa.isEmpty(), interfaceC1631510sRu)) {
                        return;
                    }
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.produced = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                if (subscription instanceof InterfaceC1630650sQW) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        subscription.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                this.downstream.onSubscribe(this);
                subscription.request(this.prefetch);
            }
        }

        public ObserveOnSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, AbstractC1633840sVf abstractC1633840sVf, boolean z, int i) {
            super(abstractC1633840sVf, z, i);
            this.downstream = interfaceC1631510sRu;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        AbstractC1633840sVf abstractC1633840sVfCreateWorker = this.c.createWorker();
        if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
            this.b.LJJIJIL(new ObserveOnConditionalSubscriber((InterfaceC1632290sTA) interfaceC1631510sRu, abstractC1633840sVfCreateWorker, this.d, this.e));
        } else {
            this.b.LJJIJIL(new ObserveOnSubscriber(interfaceC1631510sRu, abstractC1633840sVfCreateWorker, this.d, this.e));
        }
    }

    public FlowableObserveOn(Flowable flowable, Scheduler scheduler, int i) {
        super(flowable);
        this.c = scheduler;
        this.d = false;
        this.e = i;
    }
}
