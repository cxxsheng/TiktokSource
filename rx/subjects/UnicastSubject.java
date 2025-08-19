package rx.subjects;

import X.C1634270sWM;
import X.C1H48;
import X.C1H4E;
import X.C1HCB;
import X.C1HCD;
import X.C2355771H3k;
import X.C2357711HAw;
import X.C2357721HAx;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;

/* loaded from: classes48.dex */
public final class UnicastSubject<T> extends C1H4E<T, T> {
    public final State<T> a;

    public static final class State<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2355561H2p<T>, Observable.OnSubscribe<T>, InterfaceC2356081H4p {
        public static final long serialVersionUID = -9044104859202255786L;
        public volatile boolean caughtUp;
        public final boolean delayError;
        public volatile boolean done;
        public boolean emitting;
        public Throwable error;
        public boolean missed;
        public final Queue<Object> queue;
        public final AtomicReference<Subscriber<? super T>> subscriber = new AtomicReference<>();
        public final AtomicReference<C1H48> terminateOnce;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.done;
        }

        public void doTerminate() {
            C1H48 c1h48;
            AtomicReference<C1H48> atomicReference = this.terminateOnce;
            if (atomicReference != null && (c1h48 = atomicReference.get()) != null) {
                while (!atomicReference.compareAndSet(c1h48, null)) {
                    if (atomicReference.get() != c1h48) {
                        return;
                    }
                }
                c1h48.call();
            }
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            doTerminate();
            this.done = true;
            synchronized (this) {
                if (this.emitting) {
                    return;
                }
                this.emitting = true;
                this.queue.clear();
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onCompleted() throws Throwable {
            if (!this.done) {
                doTerminate();
                boolean z = true;
                this.done = true;
                if (!this.caughtUp) {
                    synchronized (this) {
                        if (this.caughtUp) {
                            z = false;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                this.subscriber.get().onCompleted();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x0087, code lost:
        
            if (r12 == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
        
            if (r6.isEmpty() == false) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
        
            r15.caughtUp = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
        
            r15.emitting = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0094, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void replay() throws java.lang.Throwable {
            /*
                r15 = this;
                monitor-enter(r15)
                boolean r0 = r15.emitting     // Catch: java.lang.Throwable -> L98
                r7 = 1
                if (r0 == 0) goto La
                r15.missed = r7     // Catch: java.lang.Throwable -> L98
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L98
                return
            La:
                r15.emitting = r7     // Catch: java.lang.Throwable -> L98
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L98
                java.util.Queue<java.lang.Object> r6 = r15.queue
                boolean r8 = r15.delayError
            L11:
                java.util.concurrent.atomic.AtomicReference<rx.Subscriber<? super T>> r0 = r15.subscriber
                java.lang.Object r9 = r0.get()
                rx.Subscriber r9 = (rx.Subscriber) r9
                r5 = 0
                if (r9 == 0) goto L62
                boolean r1 = r15.done
                boolean r0 = r6.isEmpty()
                boolean r0 = r15.checkTerminated(r1, r0, r8, r9)
                if (r0 == 0) goto L29
                return
            L29:
                long r13 = r15.get()
                r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
                if (r0 != 0) goto L60
                r12 = 1
            L37:
                r10 = 0
                r2 = 0
            L3b:
                int r0 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r0 == 0) goto L64
                boolean r0 = r15.done
                java.lang.Object r4 = r6.poll()
                if (r4 != 0) goto L5e
                r1 = 1
            L48:
                boolean r0 = r15.checkTerminated(r0, r1, r8, r9)
                if (r0 == 0) goto L4f
                return
            L4f:
                if (r1 != 0) goto L64
                java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ
                if (r4 != r0) goto L56
                r4 = 0
            L56:
                r9.onNext(r4)     // Catch: java.lang.Throwable -> L78
                r0 = 1
                long r13 = r13 - r0
                long r2 = r2 + r0
                goto L3b
            L5e:
                r1 = 0
                goto L48
            L60:
                r12 = 0
                goto L37
            L62:
                r12 = 0
                goto L6e
            L64:
                if (r12 != 0) goto L6e
                int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                if (r0 == 0) goto L6e
                long r0 = -r2
                r15.addAndGet(r0)
            L6e:
                monitor-enter(r15)
                boolean r0 = r15.missed     // Catch: java.lang.Throwable -> L95
                if (r0 != 0) goto L74
                goto L87
            L74:
                r15.missed = r5     // Catch: java.lang.Throwable -> L95
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
                goto L11
            L78:
                r0 = move-exception
                r6.clear()
                rx.exceptions.Exceptions.throwIfFatal(r0)
                java.lang.Throwable r0 = rx.exceptions.OnErrorThrowable.addValueAsLastCause(r0, r4)
                r9.onError(r0)
                return
            L87:
                if (r12 == 0) goto L91
                boolean r0 = r6.isEmpty()     // Catch: java.lang.Throwable -> L95
                if (r0 == 0) goto L91
                r15.caughtUp = r7     // Catch: java.lang.Throwable -> L95
            L91:
                r15.emitting = r5     // Catch: java.lang.Throwable -> L95
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
                return
            L95:
                r0 = move-exception
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L95
                throw r0
            L98:
                r0 = move-exception
                monitor-exit(r15)     // Catch: java.lang.Throwable -> L98
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.subjects.UnicastSubject.State.replay():void");
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) throws Throwable {
            if (j >= 0) {
                if (j > 0) {
                    C2355771H3k.LIZIZ(this, j);
                    replay();
                    return;
                } else {
                    if (!this.done) {
                        return;
                    }
                    replay();
                    return;
                }
            }
            throw new IllegalArgumentException("n >= 0 required");
        }

        @Override // rx.Observable.OnSubscribe, X.C1H4I
        public void call(Subscriber<? super T> subscriber) {
            AtomicReference<Subscriber<? super T>> atomicReference = this.subscriber;
            while (!atomicReference.compareAndSet(null, subscriber)) {
                if (atomicReference.get() != null) {
                    subscriber.onError(new IllegalStateException("Only a single subscriber is allowed"));
                    return;
                }
            }
            subscriber.add(this);
            subscriber.setProducer(this);
        }

        @Override // X.InterfaceC2355561H2p
        public void onError(Throwable th) throws Throwable {
            if (!this.done) {
                doTerminate();
                this.error = th;
                boolean z = true;
                this.done = true;
                if (!this.caughtUp) {
                    synchronized (this) {
                        if (this.caughtUp) {
                            z = false;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                this.subscriber.get().onError(th);
            }
        }

        @Override // X.InterfaceC2355561H2p
        public void onNext(T t2) throws Throwable {
            boolean z;
            Object obj;
            if (!this.done) {
                if (!this.caughtUp) {
                    synchronized (this) {
                        if (!this.caughtUp) {
                            Queue<Object> queue = this.queue;
                            if (t2 == null) {
                                obj = NotificationLite.LIZIZ;
                            } else {
                                obj = t2;
                            }
                            queue.offer(obj);
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                Subscriber<? super T> subscriber = this.subscriber.get();
                try {
                    subscriber.onNext(t2);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, t2);
                }
            }
        }

        public State(int i, boolean z, C1H48 c1h48) {
            AtomicReference<C1H48> atomicReference;
            Queue<Object> c1hcb;
            if (c1h48 != null) {
                atomicReference = new AtomicReference<>(c1h48);
            } else {
                atomicReference = null;
            }
            this.terminateOnce = atomicReference;
            this.delayError = z;
            if (i > 1) {
                if (C2357711HAw.LIZIZ()) {
                    c1hcb = new C2357721HAx<>(i);
                } else {
                    c1hcb = new C1634270sWM<>(i);
                }
            } else if (C2357711HAw.LIZIZ()) {
                c1hcb = new C1HCD<>();
            } else {
                c1hcb = new C1HCB<>();
            }
            this.queue = c1hcb;
        }

        public boolean checkTerminated(boolean z, boolean z2, boolean z3, Subscriber<? super T> subscriber) {
            if (subscriber.isUnsubscribed()) {
                this.queue.clear();
                return true;
            }
            if (z) {
                Throwable th = this.error;
                if (th != null && !z3) {
                    this.queue.clear();
                    subscriber.onError(th);
                    return true;
                }
                if (z2) {
                    if (th != null) {
                        subscriber.onError(th);
                        return true;
                    }
                    subscriber.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    public static <T> UnicastSubject<T> LIZ() {
        return new UnicastSubject<>(new State(16, false, null));
    }

    public UnicastSubject(State<T> state) {
        super(state);
        this.a = state;
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    public static <T> UnicastSubject<T> LIZIZ(int i, C1H48 c1h48) {
        return new UnicastSubject<>(new State(i, false, c1h48));
    }
}
