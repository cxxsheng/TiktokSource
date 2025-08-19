package io.reactivex.internal.operators.single;

import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes27.dex */
public final class SingleFlatMapIterableFlowable<T, R> extends Flowable<R> {
    public final SingleSource<T> b;
    public final Function<? super T, ? extends Iterable<? extends R>> c;

    public static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements SingleObserver<T> {
        public static final long serialVersionUID = -8938804753851907758L;
        public volatile boolean cancelled;
        public final InterfaceC1631510sRu<? super R> downstream;
        public volatile Iterator<? extends R> it;
        public final Function<? super T, ? extends Iterable<? extends R>> mapper;
        public boolean outputFused;
        public final AtomicLong requested = new AtomicLong();
        public Disposable upstream;

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            this.it = null;
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            if (this.it == null) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public R poll() {
            Iterator<? extends R> it = this.it;
            if (it == null) {
                return null;
            }
            R next = it.next();
            ObjectHelper.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.it = null;
            }
            return next;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
        
            if (r6 != null) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        
            r10 = r12.requested.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            if (r10 != Long.MAX_VALUE) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        
            slowPath(r5, r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        
            if (r1 == r10) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
        
            if (r12.cancelled == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
        
            r3 = r6.next();
            io.reactivex.internal.functions.ObjectHelper.requireNonNull(r3, "The iterator returned a null value");
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        
            r5.onNext(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
        
            if (r12.cancelled == false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
        
            r1 = r1 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
        
            if (r6.hasNext() != false) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        
            if (r1 == 0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
        
            X.C1632400sTL.LIZLLL(r12.requested, r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
        
            r7 = addAndGet(-r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
        
            if (r7 != 0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0068, code lost:
        
            if (r6 != null) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        
            r5.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
        
            X.C19882812k3.LIZ(r0);
            r5.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0078, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x007a, code lost:
        
            X.C19882812k3.LIZ(r0);
            r5.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0080, code lost:
        
            return;
         */
        /* JADX WARN: Path cross not found for [B:12:0x001c, B:33:0x0060], limit reached: 57 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0068 -> B:12:0x001c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() throws java.lang.Throwable {
            /*
                r12 = this;
                int r0 = r12.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                X.0sRu<? super R> r5 = r12.downstream
                java.util.Iterator<? extends R> r6 = r12.it
                boolean r0 = r12.outputFused
                if (r0 == 0) goto L19
                if (r6 == 0) goto L19
                r0 = 0
                r5.onNext(r0)
                r5.onComplete()
                return
            L19:
                r7 = 1
            L1a:
                if (r6 == 0) goto L60
            L1c:
                java.util.concurrent.atomic.AtomicLong r0 = r12.requested
                long r10 = r0.get()
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
                if (r0 != 0) goto L2f
                r12.slowPath(r5, r6)
                return
            L2f:
                r8 = 0
                r1 = 0
            L33:
                int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                if (r0 == 0) goto L57
                boolean r0 = r12.cancelled
                if (r0 == 0) goto L3c
                return
            L3c:
                java.lang.Object r3 = r6.next()     // Catch: java.lang.Throwable -> L79
                java.lang.String r0 = "The iterator returned a null value"
                io.reactivex.internal.functions.ObjectHelper.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L79
                r5.onNext(r3)
                boolean r0 = r12.cancelled
                if (r0 == 0) goto L4d
                return
            L4d:
                r3 = 1
                long r1 = r1 + r3
                boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L71
                if (r0 != 0) goto L33
                goto L6d
            L57:
                int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                if (r0 == 0) goto L60
                java.util.concurrent.atomic.AtomicLong r0 = r12.requested
                X.C1632400sTL.LIZLLL(r0, r1)
            L60:
                int r0 = -r7
                int r7 = r12.addAndGet(r0)
                if (r7 != 0) goto L68
                return
            L68:
                if (r6 != 0) goto L1c
                java.util.Iterator<? extends R> r6 = r12.it
                goto L1a
            L6d:
                r5.onComplete()
                return
            L71:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r5.onError(r0)
                return
            L79:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r5.onError(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable.FlatMapIterableObserver.drain():void");
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) throws Throwable {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(T t2) throws Throwable {
            try {
                Iterator<? extends R> it = this.mapper.apply(t2).iterator();
                if (!it.hasNext()) {
                    this.downstream.onComplete();
                } else {
                    this.it = it;
                    drain();
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.downstream.onError(th);
            }
        }

        public FlatMapIterableObserver(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.downstream = interfaceC1631510sRu;
            this.mapper = function;
        }

        public void slowPath(InterfaceC1631510sRu<? super R> interfaceC1631510sRu, Iterator<? extends R> it) throws Throwable {
            while (!this.cancelled) {
                try {
                    interfaceC1631510sRu.onNext(it.next());
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            interfaceC1631510sRu.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        interfaceC1631510sRu.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    interfaceC1631510sRu.onError(th2);
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.b.subscribe(new FlatMapIterableObserver(interfaceC1631510sRu, this.c));
    }

    public SingleFlatMapIterableFlowable(SingleSource<T> singleSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.b = singleSource;
        this.c = function;
    }
}
