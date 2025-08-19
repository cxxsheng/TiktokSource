package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.C1632780sTx;
import X.C19882812k3;
import X.C934070aJ0;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632270sT8;
import io.reactivex.Flowable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractC1632210sT2<T, T> {
    public final int c;
    public final boolean d;
    public final boolean e;
    public final Action f;

    public static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -2514538129242366402L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
        public Throwable error;
        public final Action onOverflow;
        public boolean outputFused;
        public final InterfaceC1632270sT8<T> queue;
        public final AtomicLong requested = new AtomicLong();
        public Subscription upstream;

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public T poll() {
            return this.queue.poll();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            this.done = true;
            if (this.outputFused) {
                this.downstream.onComplete();
            } else {
                drain();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            if (r2 == 0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
        
            if (r10 == Long.MAX_VALUE) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
        
            r12.requested.addAndGet(-r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
        
            r5 = addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
        
            if (r5 != 0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r12 = this;
                int r0 = r12.getAndIncrement()
                if (r0 != 0) goto L68
                X.0sT8<T> r7 = r12.queue
                X.0sRu<? super T> r6 = r12.downstream
                r5 = 1
            Lb:
                boolean r1 = r12.done
                boolean r0 = r7.isEmpty()
                boolean r0 = r12.checkTerminated(r1, r0, r6)
                if (r0 == 0) goto L18
                return
            L18:
                java.util.concurrent.atomic.AtomicLong r0 = r12.requested
                long r10 = r0.get()
                r8 = 0
                r2 = 0
            L22:
                int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                if (r0 == 0) goto L41
                boolean r0 = r12.done
                java.lang.Object r4 = r7.poll()
                if (r4 != 0) goto L3f
                r1 = 1
            L2f:
                boolean r0 = r12.checkTerminated(r0, r1, r6)
                if (r0 == 0) goto L36
                return
            L36:
                if (r1 != 0) goto L4e
                r6.onNext(r4)
                r0 = 1
                long r2 = r2 + r0
                goto L22
            L3f:
                r1 = 0
                goto L2f
            L41:
                boolean r1 = r12.done
                boolean r0 = r7.isEmpty()
                boolean r0 = r12.checkTerminated(r1, r0, r6)
                if (r0 == 0) goto L4e
                return
            L4e:
                int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r0 == 0) goto L61
                r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r0 == 0) goto L61
                java.util.concurrent.atomic.AtomicLong r4 = r12.requested
                long r0 = -r2
                r4.addAndGet(r0)
            L61:
                int r0 = -r5
                int r5 = r12.addAndGet(r0)
                if (r5 != 0) goto Lb
            L68:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer.BackpressureBufferSubscriber.drain():void");
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            if (this.outputFused) {
                this.downstream.onError(th);
            } else {
                drain();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) {
            if (!this.outputFused && SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) throws Throwable {
            if (!this.queue.offer(t2)) {
                this.upstream.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.onOverflow.run();
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    missingBackpressureException.initCause(th);
                }
                onError(missingBackpressureException);
                return;
            }
            if (this.outputFused) {
                this.downstream.onNext(null);
            } else {
                drain();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (z) {
                if (this.delayError) {
                    if (z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            interfaceC1631510sRu.onError(th);
                            return true;
                        }
                        interfaceC1631510sRu.onComplete();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    interfaceC1631510sRu.onError(th2);
                    return true;
                }
                if (z2) {
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }

        public BackpressureBufferSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, int i, boolean z, boolean z2, Action action) {
            InterfaceC1632270sT8<T> spscArrayQueue;
            this.downstream = interfaceC1631510sRu;
            this.onOverflow = action;
            this.delayError = z2;
            if (z) {
                spscArrayQueue = new C1632780sTx<>(i);
            } else {
                spscArrayQueue = new SpscArrayQueue<>(i);
            }
            this.queue = spscArrayQueue;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new BackpressureBufferSubscriber(interfaceC1631510sRu, this.c, this.d, this.e, this.f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowableOnBackpressureBuffer(Flowable flowable, int i, boolean z) {
        super(flowable);
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        this.c = i;
        this.d = z;
        this.e = false;
        this.f = c934070aJ0;
    }
}
