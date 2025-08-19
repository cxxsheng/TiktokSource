package rx.internal.operators;

import X.C1H48;
import X.C1H9X;
import X.C2357451H9w;
import X.InterfaceC2355971H4e;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.internal.operators.OnSubscribeAmb;

/* loaded from: classes48.dex */
public final class OnSubscribeAmb<T> implements Observable.OnSubscribe<T> {
    public final Iterable<? extends Observable<? extends T>> a;

    public static final class Selection<T> extends AtomicReference<C2357451H9w<T>> {
        public final Collection<C2357451H9w<T>> ambSubscribers = new ConcurrentLinkedQueue();

        public void unsubscribeLosers() {
            C2357451H9w<T> c2357451H9w = get();
            if (c2357451H9w != null) {
                unsubscribeOthers(c2357451H9w);
            }
        }

        public void unsubscribeOthers(C2357451H9w<T> c2357451H9w) {
            for (C2357451H9w<T> c2357451H9w2 : this.ambSubscribers) {
                if (c2357451H9w2 != c2357451H9w) {
                    c2357451H9w2.unsubscribe();
                }
            }
            this.ambSubscribers.clear();
        }
    }

    public OnSubscribeAmb(Iterable<? extends Observable<? extends T>> iterable) {
        this.a = iterable;
    }

    public static <T> void LIZ(Collection<C2357451H9w<T>> collection) {
        if (!collection.isEmpty()) {
            Iterator<C2357451H9w<T>> it = collection.iterator();
            while (it.hasNext()) {
                it.next().unsubscribe();
            }
            collection.clear();
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final Selection selection = new Selection();
        subscriber.add(new C1H9X(new C1H48() { // from class: X.1HA7
            @Override // X.C1H48
            public final void call() {
                Subscriber subscriber2 = selection.get();
                if (subscriber2 != null) {
                    subscriber2.unsubscribe();
                }
                OnSubscribeAmb.LIZ(selection.ambSubscribers);
            }
        }));
        for (Observable<? extends T> observable : this.a) {
            if (subscriber.isUnsubscribed()) {
                break;
            }
            Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, selection) { // from class: X.1H9w
                public final Subscriber<? super T> a;
                public final OnSubscribeAmb.Selection<T> b;
                public boolean c;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (LIZ()) {
                        this.a.onCompleted();
                    }
                }

                public final boolean LIZ() {
                    if (this.c) {
                        return true;
                    }
                    if (this.b.get() == this) {
                        this.c = true;
                        return true;
                    }
                    if (this.b.compareAndSet(null, this)) {
                        this.b.unsubscribeOthers(this);
                        this.c = true;
                        return true;
                    }
                    this.b.unsubscribeLosers();
                    return false;
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    if (LIZ()) {
                        this.a.onError(th);
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T t2) {
                    if (LIZ()) {
                        this.a.onNext(t2);
                    }
                }

                {
                    this.a = subscriber;
                    this.b = selection;
                    request(0L);
                }
            };
            selection.ambSubscribers.add(subscriber2);
            C2357451H9w<T> c2357451H9w = selection.get();
            if (c2357451H9w != null) {
                selection.unsubscribeOthers(c2357451H9w);
                return;
            }
            observable.unsafeSubscribe(subscriber2);
        }
        if (subscriber.isUnsubscribed()) {
            LIZ(selection.ambSubscribers);
        }
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1HA2
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                Subscriber subscriber3 = selection.get();
                if (subscriber3 != null) {
                    subscriber3.request(j);
                    return;
                }
                for (Subscriber subscriber4 : selection.ambSubscribers) {
                    if (!subscriber4.isUnsubscribed()) {
                        if (selection.get() == subscriber4) {
                            subscriber4.request(j);
                            return;
                        }
                        subscriber4.request(j);
                    }
                }
            }
        });
    }
}
