package rx.subjects;

import X.C1H48;
import X.C1H4I;
import X.C1H63;
import X.C1H9N;
import X.C1H9Q;
import X.C1H9X;
import X.C2356861H7p;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class SubjectSubscriptionManager<T> extends AtomicReference<C1H9Q<T>> implements Observable.OnSubscribe<T> {
    public static final long serialVersionUID = 6035251036011671568L;
    public boolean active;
    public volatile Object latest;
    public C1H4I<C1H9N<T>> onAdded;
    public C1H4I<C1H9N<T>> onStart;
    public C1H4I<C1H9N<T>> onTerminated;

    public Object getLatest() {
        return this.latest;
    }

    public C1H9N<T>[] observers() {
        return get().LIZIZ;
    }

    public SubjectSubscriptionManager() {
        super(C1H9Q.LJ);
        this.active = true;
        C1H63 c1h63 = C2356861H7p.LIZ;
        this.onStart = c1h63;
        this.onAdded = c1h63;
        this.onTerminated = c1h63;
    }

    public void setLatest(Object obj) {
        this.latest = obj;
    }

    public C1H9N<T>[] next(Object obj) {
        setLatest(obj);
        return get().LIZIZ;
    }

    public C1H9N<T>[] terminate(Object obj) {
        setLatest(obj);
        this.active = false;
        if (get().LIZ) {
            return C1H9Q.LIZJ;
        }
        return getAndSet(C1H9Q.LIZLLL).LIZIZ;
    }

    public boolean add(C1H9N<T> c1h9n) {
        C1H9Q<T> c1h9q;
        C1H9N[] c1h9nArr;
        do {
            c1h9q = get();
            if (c1h9q.LIZ) {
                this.onTerminated.call(c1h9n);
                return false;
            }
            C1H9N[] c1h9nArr2 = c1h9q.LIZIZ;
            int length = c1h9nArr2.length;
            c1h9nArr = new C1H9N[length + 1];
            System.arraycopy(c1h9nArr2, 0, c1h9nArr, 0, length);
            c1h9nArr[length] = c1h9n;
        } while (!compareAndSet(c1h9q, new C1H9Q(c1h9q.LIZ, c1h9nArr)));
        this.onAdded.call(c1h9n);
        return true;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public void call(Subscriber<? super T> subscriber) {
        C1H9N<T> c1h9n = new C1H9N<>(subscriber);
        addUnsubscriber(subscriber, c1h9n);
        this.onStart.call(c1h9n);
        if (!subscriber.isUnsubscribed() && add(c1h9n) && subscriber.isUnsubscribed()) {
            remove(c1h9n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0020 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void remove(X.C1H9N<T> r12) {
        /*
            r11 = this;
        L0:
            java.lang.Object r9 = r11.get()
            X.1H9Q r9 = (X.C1H9Q) r9
            boolean r0 = r9.LIZ
            if (r0 == 0) goto Lb
            return
        Lb:
            X.1H9N[] r10 = r9.LIZIZ
            int r8 = r10.length
            X.1H9Q r7 = X.C1H9Q.LJ
            r0 = 1
            r6 = 0
            if (r8 != r0) goto L21
            r0 = r10[r6]
            if (r0 != r12) goto L25
        L18:
            if (r7 == r9) goto L20
            boolean r0 = r11.compareAndSet(r9, r7)
            if (r0 == 0) goto L0
        L20:
            return
        L21:
            if (r8 != 0) goto L25
        L23:
            r7 = r9
            goto L18
        L25:
            int r5 = r8 + (-1)
            X.1H9N[] r4 = new X.C1H9N[r5]
            r3 = 0
            r2 = 0
        L2b:
            r1 = r10[r3]
            if (r1 == r12) goto L36
            if (r2 == r5) goto L23
            int r0 = r2 + 1
            r4[r2] = r1
            r2 = r0
        L36:
            int r3 = r3 + 1
            if (r3 < r8) goto L2b
            if (r2 == 0) goto L18
            if (r2 >= r5) goto L44
            X.1H9N[] r0 = new X.C1H9N[r2]
            java.lang.System.arraycopy(r4, r6, r0, r6, r2)
            r4 = r0
        L44:
            X.1H9Q r7 = new X.1H9Q
            boolean r0 = r9.LIZ
            r7.<init>(r0, r4)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.subjects.SubjectSubscriptionManager.remove(X.1H9N):void");
    }

    public void addUnsubscriber(Subscriber<? super T> subscriber, final C1H9N<T> c1h9n) {
        subscriber.add(new C1H9X(new C1H48() { // from class: X.1H9S
            @Override // X.C1H48
            public final void call() {
                this.b.remove(c1h9n);
            }
        }));
    }
}
