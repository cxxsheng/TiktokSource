package rx.internal.operators;

import X.C1H69;
import X.C1H6A;
import X.C1H7O;
import X.C1H7R;
import X.C1H8C;
import X.C1H8D;
import X.C2271441Doh;
import X.C2271451Doi;
import X.C2271461Doj;
import X.C2271471Dok;
import X.C2271481Dol;
import X.C2355771H3k;
import X.C2356191H5a;
import X.C2356611H6q;
import X.C2356621H6r;
import X.C2356631H6s;
import X.InterfaceC1358280lLD;
import X.InterfaceC2271421Dof;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OperatorZip;

/* loaded from: classes48.dex */
public final class OperatorZip<R> implements InterfaceC2356021H4j<R, Observable<?>[]> {
    public final InterfaceC2271421Dof<? extends R> a;

    public static final class Zip<R> extends AtomicLong {
        public static final int THRESHOLD = (int) (C1H6A.c * 0.7d);
        public static final long serialVersionUID = 5995274816189928317L;
        public final InterfaceC2355561H2p<? super R> child;
        public final C2356191H5a childSubscription;
        public int emitted;
        public AtomicLong requested;
        public volatile Object[] subscribers;
        public final InterfaceC2271421Dof<? extends R> zipFunction;

        public void tick() throws Throwable {
            Object[] objArr = this.subscribers;
            if (objArr != null && getAndIncrement() == 0) {
                int length = objArr.length;
                InterfaceC2355561H2p<? super R> interfaceC2355561H2p = this.child;
                AtomicLong atomicLong = this.requested;
                while (true) {
                    Object[] objArr2 = new Object[length];
                    boolean z = true;
                    for (int i = 0; i < length; i++) {
                        Object objLIZIZ = ((C1H69) objArr[i]).a.LIZIZ();
                        if (objLIZIZ == null) {
                            z = false;
                        } else if (NotificationLite.LIZJ(objLIZIZ)) {
                            interfaceC2355561H2p.onCompleted();
                            this.childSubscription.unsubscribe();
                            return;
                        } else {
                            if (objLIZIZ == NotificationLite.LIZIZ) {
                                objLIZIZ = null;
                            }
                            objArr2[i] = objLIZIZ;
                        }
                    }
                    if (z && atomicLong.get() > 0) {
                        try {
                            interfaceC2355561H2p.onNext(this.zipFunction.call(objArr2));
                            atomicLong.decrementAndGet();
                            this.emitted++;
                            for (Object obj : objArr) {
                                C1H6A c1h6a = ((C1H69) obj).a;
                                c1h6a.LIZJ();
                                if (NotificationLite.LIZJ(c1h6a.LIZIZ())) {
                                    interfaceC2355561H2p.onCompleted();
                                    this.childSubscription.unsubscribe();
                                    return;
                                }
                            }
                            if (this.emitted > THRESHOLD) {
                                for (Object obj2 : objArr) {
                                    ((Subscriber) obj2).request(this.emitted);
                                }
                                this.emitted = 0;
                            }
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, interfaceC2355561H2p, objArr2);
                            return;
                        }
                    } else if (decrementAndGet() <= 0) {
                        return;
                    }
                }
            }
        }

        public Zip(Subscriber<? super R> subscriber, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
            C2356191H5a c2356191H5a = new C2356191H5a();
            this.childSubscription = c2356191H5a;
            this.child = subscriber;
            this.zipFunction = interfaceC2271421Dof;
            subscriber.add(c2356191H5a);
        }

        public void start(Observable[] observableArr, AtomicLong atomicLong) {
            Object[] objArr = new Object[observableArr.length];
            for (int i = 0; i < observableArr.length; i++) {
                C1H69 c1h69 = new C1H69(this);
                objArr[i] = c1h69;
                this.childSubscription.LIZ(c1h69);
            }
            this.requested = atomicLong;
            this.subscribers = objArr;
            for (int i2 = 0; i2 < observableArr.length; i2++) {
                observableArr[i2].unsafeSubscribe((Subscriber) objArr[i2]);
            }
        }
    }

    public OperatorZip() {
        this.a = new C2271451Doi();
    }

    public static final class ZipProducer<R> extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = -1216676403723546796L;
        public final Zip<R> zipper;

        public ZipProducer(Zip<R> zip) {
            this.zipper = zip;
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) throws Throwable {
            C2355771H3k.LIZIZ(this, j);
            this.zipper.tick();
        }
    }

    public OperatorZip(InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        this.a = interfaceC2271421Dof;
    }

    public OperatorZip(C1H8C c1h8c) {
        this.a = new C2271481Dol();
    }

    public OperatorZip(Object obj) {
        this.a = new C2271471Dok();
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final Zip zip = new Zip(subscriber, this.a);
        final ZipProducer zipProducer = new ZipProducer(zip);
        Subscriber<Observable[]> subscriber2 = new Subscriber<Observable[]>(subscriber, zip, zipProducer) { // from class: X.1H61
            public final Subscriber<? super R> a;
            public final OperatorZip.Zip<R> b;
            public final OperatorZip.ZipProducer<R> c;
            public boolean d;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.d) {
                    this.a.onCompleted();
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                Observable[] observableArr = (Observable[]) obj2;
                if (observableArr != null && observableArr.length != 0) {
                    this.d = true;
                    this.b.start(observableArr, this.c);
                } else {
                    this.a.onCompleted();
                }
            }

            {
                this.a = subscriber;
                this.b = zip;
                this.c = zipProducer;
            }
        };
        subscriber.add(subscriber2);
        subscriber.setProducer(zipProducer);
        return subscriber2;
    }

    public OperatorZip(C1H8D c1h8d) {
        this.a = new C2271441Doh();
    }

    public OperatorZip(int i) {
        this.a = new C2271461Doj();
    }

    public OperatorZip(InterfaceC1358280lLD interfaceC1358280lLD) {
        this.a = new C2356611H6q(interfaceC1358280lLD);
    }

    public OperatorZip(C1H7R c1h7r) {
        this.a = new C2356621H6r(c1h7r);
    }

    public OperatorZip(C1H7O c1h7o) {
        this.a = new C2356631H6s(c1h7o);
    }
}
