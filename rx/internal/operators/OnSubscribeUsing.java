package rx.internal.operators;

import X.C1H48;
import X.C1H4I;
import X.C2355891H3w;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2356081H4p;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* loaded from: classes48.dex */
public final class OnSubscribeUsing<T, Resource> implements Observable.OnSubscribe<T> {
    public final Func0<Resource> a;
    public final InterfaceC2214731BfQ<? super Resource, ? extends Observable<? extends T>> b;
    public final C1H4I<? super Resource> c;
    public final boolean d;

    public static final class DisposeAction<Resource> extends AtomicBoolean implements C1H48, InterfaceC2356081H4p {
        public static final long serialVersionUID = 4262875056400218316L;
        public C1H4I<? super Resource> dispose;
        public Resource resource;

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            call();
        }

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return get();
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [Resource, X.1H4I<? super Resource>] */
        @Override // X.C1H48
        public void call() {
            if (compareAndSet(false, true)) {
                ?? r2 = (Resource) null;
                try {
                    this.dispose.call(this.resource);
                } finally {
                    this.resource = null;
                    this.dispose = null;
                }
            }
        }

        public DisposeAction(C1H4I<? super Resource> c1h4i, Resource resource) {
            this.dispose = c1h4i;
            this.resource = resource;
            lazySet(false);
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Observable<? extends T> observableDoAfterTerminate;
        Subscriber subscriber = (Subscriber) obj;
        try {
            Resource resourceCall = this.a.call();
            DisposeAction disposeAction = new DisposeAction(this.c, resourceCall);
            subscriber.add(disposeAction);
            Throwable th = null;
            try {
                Observable<? extends T> observableCall = this.b.call(resourceCall);
                if (this.d) {
                    observableDoAfterTerminate = observableCall.doOnTerminate(disposeAction);
                } else {
                    observableDoAfterTerminate = observableCall.doAfterTerminate(disposeAction);
                }
                try {
                    observableDoAfterTerminate.unsafeSubscribe(new C2355891H3w(subscriber, subscriber));
                } catch (Throwable th2) {
                    try {
                        disposeAction.call();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    Exceptions.throwIfFatal(th2);
                    Exceptions.throwIfFatal(th);
                    if (th != null) {
                        subscriber.onError(new CompositeException(th2, th));
                    } else {
                        subscriber.onError(th2);
                    }
                }
            } catch (Throwable th4) {
                try {
                    disposeAction.call();
                } catch (Throwable th5) {
                    th = th5;
                }
                Exceptions.throwIfFatal(th4);
                Exceptions.throwIfFatal(th);
                if (th != null) {
                    subscriber.onError(new CompositeException(th4, th));
                } else {
                    subscriber.onError(th4);
                }
            }
        } catch (Throwable th6) {
            Exceptions.throwOrReport(th6, subscriber);
        }
    }

    public OnSubscribeUsing(Func0<Resource> func0, InterfaceC2214731BfQ<? super Resource, ? extends Observable<? extends T>> interfaceC2214731BfQ, C1H4I<? super Resource> c1h4i, boolean z) {
        this.a = func0;
        this.b = interfaceC2214731BfQ;
        this.c = c1h4i;
        this.d = z;
    }
}
