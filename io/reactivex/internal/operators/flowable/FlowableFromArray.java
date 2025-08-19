package io.reactivex.internal.operators.flowable;

import X.C1632400sTL;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632290sTA;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* loaded from: classes27.dex */
public final class FlowableFromArray<T> extends Flowable<T> {
    public final T[] b;

    public static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {
        public static final long serialVersionUID = -2252972430506210021L;
        public final T[] array;
        public volatile boolean cancelled;
        public int index;

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            this.cancelled = true;
        }

        public abstract void fastPath();

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1632100sSr
        public final int requestFusion(int i) {
            return i & 1;
        }

        public abstract void slowPath(long j);

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final void clear() {
            this.index = this.array.length;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final boolean isEmpty() {
            if (this.index == this.array.length) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.internal.subscriptions.BasicQueueSubscription, X.InterfaceC1630070sPa
        public final T poll() {
            int i = this.index;
            T[] tArr = this.array;
            if (i == tArr.length) {
                return null;
            }
            this.index = i + 1;
            T t2 = tArr[i];
            ObjectHelper.requireNonNull(t2, "array element is null");
            return t2;
        }

        public BaseArraySubscription(T[] tArr) {
            this.array = tArr;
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

    public static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {
        public static final long serialVersionUID = 2587302975077663557L;
        public final InterfaceC1632290sTA<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        public void fastPath() {
            T[] tArr = this.array;
            int length = tArr.length;
            InterfaceC1632290sTA<? super T> interfaceC1632290sTA = this.downstream;
            for (int i = this.index; i != length; i++) {
                if (this.cancelled) {
                    return;
                }
                T t2 = tArr[i];
                if (t2 == null) {
                    interfaceC1632290sTA.onError(new NullPointerException("array element is null"));
                    return;
                }
                interfaceC1632290sTA.LIZJ(t2);
            }
            if (this.cancelled) {
                return;
            }
            interfaceC1632290sTA.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
        
            r10.index = r5;
            r11 = addAndGet(-r2);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r11) {
            /*
                r10 = this;
                T[] r7 = r10.array
                int r6 = r7.length
                int r5 = r10.index
                X.0sTA<? super T> r4 = r10.downstream
                r8 = 0
            L9:
                r2 = 0
            Lb:
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 == 0) goto L31
                if (r5 == r6) goto L31
                boolean r0 = r10.cancelled
                if (r0 == 0) goto L16
                return
            L16:
                r0 = r7[r5]
                if (r0 != 0) goto L25
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = "array element is null"
                r1.<init>(r0)
                r4.onError(r1)
                return
            L25:
                boolean r0 = r4.LIZJ(r0)
                if (r0 == 0) goto L2e
                r0 = 1
                long r2 = r2 + r0
            L2e:
                int r5 = r5 + 1
                goto Lb
            L31:
                if (r5 != r6) goto L3b
                boolean r0 = r10.cancelled
                if (r0 != 0) goto L3a
                r4.onComplete()
            L3a:
                return
            L3b:
                long r11 = r10.get()
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 != 0) goto Lb
                r10.index = r5
                long r0 = -r2
                long r11 = r10.addAndGet(r0)
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 != 0) goto L9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromArray.ArrayConditionalSubscription.slowPath(long):void");
        }

        public ArrayConditionalSubscription(InterfaceC1632290sTA<? super T> interfaceC1632290sTA, T[] tArr) {
            super(tArr);
            this.downstream = interfaceC1632290sTA;
        }
    }

    public static final class ArraySubscription<T> extends BaseArraySubscription<T> {
        public static final long serialVersionUID = 2587302975077663557L;
        public final InterfaceC1631510sRu<? super T> downstream;

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        public void fastPath() {
            T[] tArr = this.array;
            int length = tArr.length;
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
            for (int i = this.index; i != length; i++) {
                if (this.cancelled) {
                    return;
                }
                T t2 = tArr[i];
                if (t2 == null) {
                    interfaceC1631510sRu.onError(new NullPointerException("array element is null"));
                    return;
                }
                interfaceC1631510sRu.onNext(t2);
            }
            if (this.cancelled) {
                return;
            }
            interfaceC1631510sRu.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
        
            r10.index = r5;
            r11 = addAndGet(-r2);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r11) {
            /*
                r10 = this;
                T[] r7 = r10.array
                int r6 = r7.length
                int r5 = r10.index
                X.0sRu<? super T> r4 = r10.downstream
                r8 = 0
            L9:
                r2 = 0
            Lb:
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 == 0) goto L2e
                if (r5 == r6) goto L2e
                boolean r0 = r10.cancelled
                if (r0 == 0) goto L16
                return
            L16:
                r0 = r7[r5]
                if (r0 != 0) goto L25
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r0 = "array element is null"
                r1.<init>(r0)
                r4.onError(r1)
                return
            L25:
                r4.onNext(r0)
                r0 = 1
                long r2 = r2 + r0
                int r5 = r5 + 1
                goto Lb
            L2e:
                if (r5 != r6) goto L38
                boolean r0 = r10.cancelled
                if (r0 != 0) goto L37
                r4.onComplete()
            L37:
                return
            L38:
                long r11 = r10.get()
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 != 0) goto Lb
                r10.index = r5
                long r0 = -r2
                long r11 = r10.addAndGet(r0)
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 != 0) goto L9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromArray.ArraySubscription.slowPath(long):void");
        }

        public ArraySubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, T[] tArr) {
            super(tArr);
            this.downstream = interfaceC1631510sRu;
        }
    }

    public FlowableFromArray(T[] tArr) {
        this.b = tArr;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
            interfaceC1631510sRu.onSubscribe(new ArrayConditionalSubscription((InterfaceC1632290sTA) interfaceC1631510sRu, this.b));
        } else {
            interfaceC1631510sRu.onSubscribe(new ArraySubscription(interfaceC1631510sRu, this.b));
        }
    }
}
