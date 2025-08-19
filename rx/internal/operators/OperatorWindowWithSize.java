package rx.internal.operators;

import X.C1634290sWO;
import X.C1H48;
import X.C1H4E;
import X.C1H5O;
import X.C1H9X;
import X.C2355771H3k;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.DuxComposeApiImplAndroid;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.subjects.UnicastSubject;

/* loaded from: classes48.dex */
public final class OperatorWindowWithSize<T> implements InterfaceC2356021H4j<Observable<T>, T> {
    public final int a;
    public final int b;

    public static final class WindowOverlap<T> extends Subscriber<T> implements C1H48 {
        public final Subscriber<? super Observable<T>> a;
        public final int b;
        public final int c;
        public final C1H9X e;
        public final C1634290sWO i;
        public Throwable j;
        public volatile boolean k;
        public int l;

        /* renamed from: m, reason: collision with root package name */
        public int f14320m;
        public final AtomicInteger d = new AtomicInteger(1);
        public final ArrayDeque<C1H4E<T, T>> f = new ArrayDeque<>();
        public final AtomicInteger h = new AtomicInteger();
        public final AtomicLong g = new AtomicLong();

        @Override // X.C1H48
        public final void call() {
            if (this.d.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            Iterator<C1H4E<T, T>> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onCompleted();
            }
            this.f.clear();
            this.k = true;
            LIZIZ();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void LIZIZ() {
            boolean z;
            AtomicInteger atomicInteger = this.h;
            if (atomicInteger.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super Observable<T>> subscriber = this.a;
            C1634290sWO c1634290sWO = this.i;
            int iAddAndGet = 1;
            do {
                long j = this.g.get();
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        boolean z2 = this.k;
                        DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) c1634290sWO.poll();
                        if (duxComposeApiImplAndroid == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (LIZ(z2, z, subscriber, c1634290sWO)) {
                            return;
                        }
                        if (z) {
                            break;
                        }
                        subscriber.onNext(duxComposeApiImplAndroid);
                        j2++;
                    } else if (LIZ(this.k, c1634290sWO.isEmpty(), subscriber, c1634290sWO)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.g.addAndGet(-j2);
                }
                iAddAndGet = atomicInteger.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public final class WindowOverlapProducer extends AtomicBoolean implements InterfaceC2355971H4e {
            public static final long serialVersionUID = 4625807964358024108L;

            public WindowOverlapProducer() {
            }

            @Override // X.InterfaceC2355971H4e
            public void request(long j) {
                if (j >= 0) {
                    if (j != 0) {
                        WindowOverlap windowOverlap = WindowOverlap.this;
                        if (!get() && compareAndSet(false, true)) {
                            windowOverlap.request(C2355771H3k.LIZ(C2355771H3k.LIZJ(windowOverlap.c, j - 1), windowOverlap.b));
                        } else {
                            WindowOverlap.this.request(C2355771H3k.LIZJ(windowOverlap.c, j));
                        }
                        C2355771H3k.LIZIZ(windowOverlap.g, j);
                        windowOverlap.LIZIZ();
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
            Iterator<C1H4E<T, T>> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.f.clear();
            this.j = th;
            this.k = true;
            LIZIZ();
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) {
            int i = this.l;
            ArrayDeque<C1H4E<T, T>> arrayDeque = this.f;
            if (i == 0 && !this.a.isUnsubscribed()) {
                this.d.getAndIncrement();
                UnicastSubject unicastSubjectLIZIZ = UnicastSubject.LIZIZ(16, this);
                arrayDeque.offer(unicastSubjectLIZIZ);
                this.i.offer(unicastSubjectLIZIZ);
                LIZIZ();
            }
            Iterator<C1H4E<T, T>> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onNext(t2);
            }
            int i2 = this.f14320m + 1;
            if (i2 == this.b) {
                this.f14320m = i2 - this.c;
                C1H4E<T, T> c1h4ePoll = arrayDeque.poll();
                if (c1h4ePoll != null) {
                    c1h4ePoll.onCompleted();
                }
            } else {
                this.f14320m = i2;
            }
            int i3 = i + 1;
            if (i3 == this.c) {
                this.l = 0;
            } else {
                this.l = i3;
            }
        }

        public WindowOverlap(Subscriber<? super Observable<T>> subscriber, int i, int i2) {
            this.a = subscriber;
            this.b = i;
            this.c = i2;
            C1H9X c1h9x = new C1H9X(this);
            this.e = c1h9x;
            add(c1h9x);
            request(0L);
            this.i = new C1634290sWO((i + (i2 - 1)) / i2);
        }

        public final boolean LIZ(boolean z, boolean z2, Subscriber<? super C1H4E<T, T>> subscriber, Queue<C1H4E<T, T>> queue) {
            if (subscriber.isUnsubscribed()) {
                ((C1634290sWO) queue).clear();
                return true;
            }
            if (z) {
                Throwable th = this.j;
                if (th != null) {
                    ((C1634290sWO) queue).clear();
                    subscriber.onError(th);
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

    public static final class WindowSkip<T> extends Subscriber<T> implements C1H48 {
        public final Subscriber<? super Observable<T>> a;
        public final int b;
        public final int c;
        public final AtomicInteger d = new AtomicInteger(1);
        public final C1H9X e;
        public int f;
        public UnicastSubject g;

        @Override // X.C1H48
        public final void call() {
            if (this.d.decrementAndGet() == 0) {
                unsubscribe();
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            UnicastSubject unicastSubject = this.g;
            if (unicastSubject != null) {
                this.g = null;
                unicastSubject.onCompleted();
            }
            this.a.onCompleted();
        }

        public final class WindowSkipProducer extends AtomicBoolean implements InterfaceC2355971H4e {
            public static final long serialVersionUID = 4625807964358024108L;

            public WindowSkipProducer() {
            }

            @Override // X.InterfaceC2355971H4e
            public void request(long j) {
                if (j >= 0) {
                    if (j != 0) {
                        WindowSkip windowSkip = WindowSkip.this;
                        if (!get() && compareAndSet(false, true)) {
                            windowSkip.request(C2355771H3k.LIZ(C2355771H3k.LIZJ(j, windowSkip.b), C2355771H3k.LIZJ(windowSkip.c - windowSkip.b, j - 1)));
                            return;
                        } else {
                            windowSkip.request(C2355771H3k.LIZJ(j, windowSkip.c));
                            return;
                        }
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
            UnicastSubject unicastSubject = this.g;
            if (unicastSubject != null) {
                this.g = null;
                unicastSubject.onError(th);
            }
            this.a.onError(th);
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) {
            int i = this.f;
            UnicastSubject unicastSubjectLIZIZ = this.g;
            if (i == 0) {
                this.d.getAndIncrement();
                unicastSubjectLIZIZ = UnicastSubject.LIZIZ(this.b, this);
                this.g = unicastSubjectLIZIZ;
                this.a.onNext(unicastSubjectLIZIZ);
            }
            int i2 = i + 1;
            if (unicastSubjectLIZIZ != null) {
                unicastSubjectLIZIZ.onNext(t2);
            }
            if (i2 == this.b) {
                this.f = i2;
                this.g = null;
                unicastSubjectLIZIZ.onCompleted();
            } else if (i2 == this.c) {
                this.f = 0;
            } else {
                this.f = i2;
            }
        }

        public WindowSkip(Subscriber<? super Observable<T>> subscriber, int i, int i2) {
            this.a = subscriber;
            this.b = i;
            this.c = i2;
            C1H9X c1h9x = new C1H9X(this);
            this.e = c1h9x;
            add(c1h9x);
            request(0L);
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        int i = this.b;
        int i2 = this.a;
        if (i == i2) {
            final C1H5O c1h5o = new C1H5O(subscriber, i2);
            subscriber.add(c1h5o.d);
            subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H5P
                @Override // X.InterfaceC2355971H4e
                public final void request(long j) {
                    if (j >= 0) {
                        if (j != 0) {
                            c1h5o.request(C2355771H3k.LIZJ(c1h5o.b, j));
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("n >= 0 required but it was ");
                    sb.append(j);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            });
            return c1h5o;
        }
        if (i > i2) {
            WindowSkip windowSkip = new WindowSkip(subscriber, i2, i);
            subscriber.add(windowSkip.e);
            subscriber.setProducer(new WindowSkip.WindowSkipProducer());
            return windowSkip;
        }
        WindowOverlap windowOverlap = new WindowOverlap(subscriber, i2, i);
        subscriber.add(windowOverlap.e);
        subscriber.setProducer(new WindowOverlap.WindowOverlapProducer());
        return windowOverlap;
    }

    public OperatorWindowWithSize(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
