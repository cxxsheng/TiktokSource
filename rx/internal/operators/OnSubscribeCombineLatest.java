package rx.internal.operators;

import X.C1634290sWO;
import X.C1H6A;
import X.C2355771H3k;
import X.C2356251H5g;
import X.InterfaceC2271421Dof;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.internal.operators.NotificationLite;
import rx.internal.operators.OnSubscribeCombineLatest;

/* loaded from: classes48.dex */
public final class OnSubscribeCombineLatest<T, R> implements Observable.OnSubscribe<R> {
    public final Iterable<? extends Observable<? extends T>> a;
    public final InterfaceC2271421Dof<? extends R> b;
    public final int c;
    public final boolean d;

    public static final class LatestCoordinator<T, R> extends AtomicInteger implements InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final Object MISSING = new Object();
        public static final long serialVersionUID = 8567835998786448817L;
        public int active;
        public final Subscriber<? super R> actual;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final InterfaceC2271421Dof<? extends R> combiner;
        public int complete;
        public final boolean delayError;
        public volatile boolean done;
        public final AtomicReference<Throwable> error;
        public final Object[] latest;
        public final C1634290sWO<Object> queue;
        public final AtomicLong requested;
        public final C2356251H5g<T, R>[] subscribers;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.cancelled;
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (getAndIncrement() == 0) {
                    cancel(this.queue);
                }
            }
        }

        public void drain() {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            C1634290sWO<Object> c1634290sWO = this.queue;
            Subscriber<? super R> subscriber = this.actual;
            boolean z2 = this.delayError;
            AtomicLong atomicLong = this.requested;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, c1634290sWO.isEmpty(), subscriber, c1634290sWO, z2)) {
                long j = atomicLong.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z3 = this.done;
                    Subscriber subscriber2 = (Subscriber) c1634290sWO.peek();
                    if (subscriber2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (checkTerminated(z3, z, subscriber, c1634290sWO, z2)) {
                        return;
                    }
                    if (z) {
                        break;
                    }
                    c1634290sWO.poll();
                    Object[] objArr = (Object[]) c1634290sWO.poll();
                    if (objArr == null) {
                        this.cancelled = true;
                        cancel(c1634290sWO);
                        subscriber.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        subscriber.onNext(this.combiner.call(objArr));
                        subscriber2.request(1L);
                        j2++;
                    } catch (Throwable th) {
                        this.cancelled = true;
                        cancel(c1634290sWO);
                        subscriber.onError(th);
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    C2355771H3k.LJI(atomicLong, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void cancel(Queue<?> queue) {
            queue.clear();
            for (C2356251H5g<T, R> c2356251H5g : this.subscribers) {
                c2356251H5g.unsubscribe();
            }
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j != 0) {
                    C2355771H3k.LIZIZ(this.requested, j);
                    drain();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void subscribe(Observable<? extends T>[] observableArr) {
            C2356251H5g<T, R>[] c2356251H5gArr = this.subscribers;
            int length = c2356251H5gArr.length;
            for (final int i = 0; i < length; i++) {
                c2356251H5gArr[i] = new Subscriber<T>(this, i) { // from class: X.1H5g
                    public final OnSubscribeCombineLatest.LatestCoordinator<T, R> a;
                    public final int b;
                    public boolean c;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (this.c) {
                            return;
                        }
                        this.c = true;
                        this.a.combine(null, this.b);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        if (this.c) {
                            C2356161H4x.LIZ(th);
                            return;
                        }
                        this.a.onError(th);
                        this.c = true;
                        this.a.combine(null, this.b);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) {
                        if (this.c) {
                            return;
                        }
                        OnSubscribeCombineLatest.LatestCoordinator<T, R> latestCoordinator = this.a;
                        if (t2 == null) {
                            t2 = (T) NotificationLite.LIZIZ;
                        }
                        latestCoordinator.combine(t2, this.b);
                    }

                    {
                        this.a = this;
                        this.b = i;
                        request(this.bufferSize);
                    }
                };
            }
            lazySet(0);
            this.actual.add(this);
            this.actual.setProducer(this);
            for (int i2 = 0; i2 < length && !this.cancelled; i2++) {
                observableArr[i2].subscribe((Subscriber) c2356251H5gArr[i2]);
            }
        }

        public void onError(Throwable th) {
            Throwable compositeException;
            AtomicReference<Throwable> atomicReference = this.error;
            while (true) {
                Throwable th2 = atomicReference.get();
                if (th2 != null) {
                    if (th2 instanceof CompositeException) {
                        ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                        arrayList.add(th);
                        compositeException = new CompositeException(arrayList);
                    } else {
                        compositeException = new CompositeException(Arrays.asList(th2, th));
                    }
                } else {
                    compositeException = th;
                }
                while (!atomicReference.compareAndSet(th2, compositeException)) {
                    if (atomicReference.get() != th2) {
                        break;
                    }
                }
                return;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0047 A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0010, B:7:0x0014, B:9:0x0018, B:23:0x0033, B:26:0x003d, B:28:0x0041, B:33:0x0053, B:32:0x004a, B:31:0x0047, B:10:0x001d, B:14:0x0024), top: B:43:0x0005 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void combine(java.lang.Object r10, int r11) {
            /*
                r9 = this;
                X.1H5g<T, R>[] r0 = r9.subscribers
                r4 = r0[r11]
                monitor-enter(r9)
                java.lang.Object[] r8 = r9.latest     // Catch: java.lang.Throwable -> L62
                int r7 = r8.length     // Catch: java.lang.Throwable -> L62
                r6 = r8[r11]     // Catch: java.lang.Throwable -> L62
                int r2 = r9.active     // Catch: java.lang.Throwable -> L62
                java.lang.Object r5 = rx.internal.operators.OnSubscribeCombineLatest.LatestCoordinator.MISSING     // Catch: java.lang.Throwable -> L62
                if (r6 != r5) goto L14
                int r2 = r2 + 1
                r9.active = r2     // Catch: java.lang.Throwable -> L62
            L14:
                int r3 = r9.complete     // Catch: java.lang.Throwable -> L62
                if (r10 != 0) goto L1d
                int r3 = r3 + 1
                r9.complete = r3     // Catch: java.lang.Throwable -> L62
                goto L26
            L1d:
                java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ     // Catch: java.lang.Throwable -> L62
                if (r10 != r0) goto L23
                r0 = 0
                goto L24
            L23:
                r0 = r10
            L24:
                r8[r11] = r0     // Catch: java.lang.Throwable -> L62
            L26:
                r1 = 1
                if (r2 != r7) goto L31
                r2 = 1
            L2a:
                if (r3 == r7) goto L47
                if (r10 != 0) goto L44
                if (r6 == r5) goto L47
                goto L33
            L31:
                r2 = 0
                goto L2a
            L33:
                java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r9.error     // Catch: java.lang.Throwable -> L62
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L62
                if (r0 == 0) goto L53
                if (r6 == r5) goto L41
                boolean r0 = r9.delayError     // Catch: java.lang.Throwable -> L62
                if (r0 != 0) goto L53
            L41:
                r9.done = r1     // Catch: java.lang.Throwable -> L62
                goto L53
            L44:
                if (r2 == 0) goto L53
                goto L4a
            L47:
                r9.done = r1     // Catch: java.lang.Throwable -> L62
                goto L53
            L4a:
                X.0sWO<java.lang.Object> r1 = r9.queue     // Catch: java.lang.Throwable -> L62
                java.lang.Object r0 = r8.clone()     // Catch: java.lang.Throwable -> L62
                r1.LIZ(r4, r0)     // Catch: java.lang.Throwable -> L62
            L53:
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L62
                if (r2 != 0) goto L5e
                if (r10 == 0) goto L5e
                r0 = 1
                r4.request(r0)
                return
            L5e:
                r9.drain()
                return
            L62:
                r0 = move-exception
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L62
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeCombineLatest.LatestCoordinator.combine(java.lang.Object, int):void");
        }

        public LatestCoordinator(Subscriber<? super R> subscriber, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof, int i, int i2, boolean z) {
            this.actual = subscriber;
            this.combiner = interfaceC2271421Dof;
            this.bufferSize = i2;
            this.delayError = z;
            Object[] objArr = new Object[i];
            this.latest = objArr;
            Arrays.fill(objArr, MISSING);
            this.subscribers = new C2356251H5g[i];
            this.queue = new C1634290sWO<>(i2);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
        }

        public boolean checkTerminated(boolean z, boolean z2, Subscriber<?> subscriber, Queue<?> queue, boolean z3) {
            if (this.cancelled) {
                cancel(queue);
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = this.error.get();
                        if (th != null) {
                            subscriber.onError(th);
                            return true;
                        }
                        subscriber.onCompleted();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error.get();
                if (th2 != null) {
                    cancel(queue);
                    subscriber.onError(th2);
                    return true;
                }
                if (z2) {
                    subscriber.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Observable<? extends T>[] observableArr;
        int length;
        Subscriber subscriber = (Subscriber) obj;
        Iterable<? extends Observable<? extends T>> iterable = this.a;
        if (iterable instanceof List) {
            List list = (List) iterable;
            observableArr = (Observable[]) list.toArray(new Observable[list.size()]);
            length = observableArr.length;
        } else {
            observableArr = new Observable[8];
            length = 0;
            for (Observable<? extends T> observable : iterable) {
                if (length == observableArr.length) {
                    Observable<? extends T>[] observableArr2 = new Observable[(length >> 2) + length];
                    System.arraycopy(observableArr, 0, observableArr2, 0, length);
                    observableArr = observableArr2;
                }
                observableArr[length] = observable;
                length++;
            }
        }
        if (length == 0) {
            subscriber.onCompleted();
        } else {
            new LatestCoordinator(subscriber, this.b, length, this.c, this.d).subscribe(observableArr);
        }
    }

    public OnSubscribeCombineLatest(Iterable<? extends Observable<? extends T>> iterable, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        this(iterable, interfaceC2271421Dof, C1H6A.c, false);
    }

    public OnSubscribeCombineLatest(Iterable iterable, InterfaceC2271421Dof interfaceC2271421Dof, int i, boolean z) {
        this.a = iterable;
        this.b = interfaceC2271421Dof;
        this.c = i;
        this.d = z;
    }
}
