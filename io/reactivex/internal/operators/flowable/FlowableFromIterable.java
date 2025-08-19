package io.reactivex.internal.operators.flowable;

import X.C1632400sTL;
import X.C19882812k3;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632290sTA;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;

/* loaded from: classes27.dex */
public final class FlowableFromIterable<T> extends Flowable<T> {
    public final Iterable<? extends T> b;

    public static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        public static final long serialVersionUID = -2252972430506210021L;
        public volatile boolean cancelled;
        public Iterator<? extends T> it;
        public boolean once;

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final void clear() {
            this.it = null;
        }

        public abstract void fastPath();

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1632100sSr
        public final int requestFusion(int i) {
            return i & 1;
        }

        public abstract void slowPath(long j);

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.it;
            if (it != null && it.hasNext()) {
                return false;
            }
            return true;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final T poll() {
            Iterator<? extends T> it = this.it;
            if (it == null) {
                return null;
            }
            if (!this.once) {
                this.once = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.it.next();
            ObjectHelper.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
        }

        public BaseRangeSubscription(Iterator<? extends T> it) {
            this.it = it;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.validate(j) && C1632400sTL.LIZ(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    fastPath();
                } else {
                    slowPath(j);
                }
            }
        }
    }

    public static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        public static final long serialVersionUID = -6022804456014692607L;
        public final InterfaceC1632290sTA<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() throws Throwable {
            Iterator<? extends T> it = this.it;
            InterfaceC1632290sTA<? super T> interfaceC1632290sTA = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        interfaceC1632290sTA.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    interfaceC1632290sTA.LIZJ(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (!this.cancelled) {
                                interfaceC1632290sTA.onComplete();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        interfaceC1632290sTA.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    interfaceC1632290sTA.onError(th2);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
        
            r9 = addAndGet(-r2);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.util.Iterator<? extends T> r5 = r8.it
                X.0sTA<? super T> r4 = r8.downstream
                r6 = 0
            L6:
                r2 = 0
            L8:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L3d
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L11
                return
            L11:
                java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L5f
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L1a
                return
            L1a:
                if (r1 != 0) goto L27
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = "Iterator.next() returned a null value"
                r1.<init>(r0)
                r4.onError(r1)
                return
            L27:
                boolean r1 = r4.LIZJ(r1)
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L30
                return
            L30:
                boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L57
                if (r0 != 0) goto L37
                goto L4f
            L37:
                if (r1 == 0) goto L8
                r0 = 1
                long r2 = r2 + r0
                goto L8
            L3d:
                long r9 = r8.get()
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 != 0) goto L8
                long r0 = -r2
                long r9 = r8.addAndGet(r0)
                int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r0 != 0) goto L6
                return
            L4f:
                boolean r0 = r8.cancelled
                if (r0 != 0) goto L56
                r4.onComplete()
            L56:
                return
            L57:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r4.onError(r0)
                return
            L5f:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r4.onError(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromIterable.IteratorConditionalSubscription.slowPath(long):void");
        }

        public IteratorConditionalSubscription(InterfaceC1632290sTA<? super T> interfaceC1632290sTA, Iterator<? extends T> it) {
            super(it);
            this.downstream = interfaceC1632290sTA;
        }
    }

    public static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        public static final long serialVersionUID = -6022804456014692607L;
        public final InterfaceC1631510sRu<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        public void fastPath() throws Throwable {
            Iterator<? extends T> it = this.it;
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
            while (!this.cancelled) {
                try {
                    T next = it.next();
                    if (this.cancelled) {
                        return;
                    }
                    if (next == null) {
                        interfaceC1631510sRu.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    interfaceC1631510sRu.onNext(next);
                    if (this.cancelled) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (!this.cancelled) {
                                interfaceC1631510sRu.onComplete();
                                return;
                            }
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

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        
            r9 = addAndGet(-r2);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.util.Iterator<? extends T> r5 = r8.it
                X.0sRu<? super T> r4 = r8.downstream
                r6 = 0
            L6:
                r2 = 0
            L8:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L3a
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L11
                return
            L11:
                java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L5c
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L1a
                return
            L1a:
                if (r1 != 0) goto L27
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = "Iterator.next() returned a null value"
                r1.<init>(r0)
                r4.onError(r1)
                return
            L27:
                r4.onNext(r1)
                boolean r0 = r8.cancelled
                if (r0 == 0) goto L2f
                return
            L2f:
                boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L54
                if (r0 != 0) goto L36
                goto L4c
            L36:
                r0 = 1
                long r2 = r2 + r0
                goto L8
            L3a:
                long r9 = r8.get()
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 != 0) goto L8
                long r0 = -r2
                long r9 = r8.addAndGet(r0)
                int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r0 != 0) goto L6
                return
            L4c:
                boolean r0 = r8.cancelled
                if (r0 != 0) goto L53
                r4.onComplete()
            L53:
                return
            L54:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r4.onError(r0)
                return
            L5c:
                r0 = move-exception
                X.C19882812k3.LIZ(r0)
                r4.onError(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromIterable.IteratorSubscription.slowPath(long):void");
        }

        public IteratorSubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Iterator<? extends T> it) {
            super(it);
            this.downstream = interfaceC1631510sRu;
        }
    }

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.b = iterable;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
        try {
            LJJIZ(interfaceC1631510sRu, this.b.iterator());
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptySubscription.error(th, interfaceC1631510sRu);
        }
    }

    public static <T> void LJJIZ(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.complete(interfaceC1631510sRu);
            } else if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
                interfaceC1631510sRu.onSubscribe(new IteratorConditionalSubscription((InterfaceC1632290sTA) interfaceC1631510sRu, it));
            } else {
                interfaceC1631510sRu.onSubscribe(new IteratorSubscription(interfaceC1631510sRu, it));
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptySubscription.error(th, interfaceC1631510sRu);
        }
    }
}
