package rx.internal.operators;

import X.C1H9I;
import X.C2356191H5a;
import X.InterfaceC1358280lLD;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355561H2p;
import X.InterfaceC2356081H4p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OnSubscribeGroupJoin;
import rx.subjects.PublishSubject;
import rx.subscriptions.RefCountSubscription;

/* loaded from: classes48.dex */
public final class OnSubscribeGroupJoin<T1, T2, D1, D2, R> implements Observable.OnSubscribe<R> {
    public final Observable<T1> a;
    public final Observable<T2> b;
    public final InterfaceC2214731BfQ<? super T1, ? extends Observable<D1>> c;
    public final InterfaceC2214731BfQ<? super T2, ? extends Observable<D2>> d;
    public final InterfaceC1358280lLD<? super T1, ? super Observable<T2>, ? extends R> e;

    public final class ResultManager extends HashMap<Integer, InterfaceC2355561H2p<T2>> implements InterfaceC2356081H4p {
        public static final long serialVersionUID = -3035156013812425335L;
        public final RefCountSubscription cancel;
        public final C2356191H5a group;
        public boolean leftDone;
        public int leftIds;
        public boolean rightDone;
        public int rightIds;
        public final Map<Integer, T2> rightMap = new HashMap();
        public final Subscriber<? super R> subscriber;

        public Map<Integer, InterfaceC2355561H2p<T2>> leftMap() {
            return this;
        }

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.cancel.isUnsubscribed();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            this.cancel.unsubscribe();
        }

        public void init() {
            Subscriber<T1> subscriber = new Subscriber<T1>() { // from class: X.1H9k
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    ArrayList arrayList;
                    synchronized (this.a) {
                        OnSubscribeGroupJoin.ResultManager resultManager = this.a;
                        resultManager.leftDone = true;
                        if (resultManager.rightDone) {
                            OnSubscribeGroupJoin.ResultManager resultManager2 = this.a;
                            resultManager2.leftMap();
                            arrayList = new ArrayList(resultManager2.values());
                            OnSubscribeGroupJoin.ResultManager resultManager3 = this.a;
                            resultManager3.leftMap();
                            resultManager3.clear();
                            this.a.rightMap.clear();
                        } else {
                            arrayList = null;
                        }
                    }
                    this.a.complete(arrayList);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.errorAll(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T1 t1) {
                    final int i;
                    ArrayList arrayList;
                    try {
                        final PublishSubject publishSubjectLIZ = PublishSubject.LIZ();
                        C1H9F c1h9f = new C1H9F(publishSubjectLIZ);
                        synchronized (this.a) {
                            OnSubscribeGroupJoin.ResultManager resultManager = this.a;
                            i = resultManager.leftIds;
                            resultManager.leftIds = i + 1;
                            resultManager.leftMap();
                            resultManager.put(Integer.valueOf(i), c1h9f);
                        }
                        final RefCountSubscription refCountSubscription = this.a.cancel;
                        Observable observableUnsafeCreate = Observable.unsafeCreate(new Observable.OnSubscribe<T>(publishSubjectLIZ, refCountSubscription) { // from class: X.1H9o
                            public final RefCountSubscription a;
                            public final Observable<T> b;

                            @Override // rx.Observable.OnSubscribe, X.C1H4I
                            public final void call(Object obj) {
                                final Subscriber subscriber2 = (Subscriber) obj;
                                final InterfaceC2356081H4p interfaceC2356081H4pLIZ = this.a.LIZ();
                                Subscriber<T> subscriber3 = new Subscriber<T>(subscriber2, interfaceC2356081H4pLIZ) { // from class: X.1H9p
                                    public final Subscriber<? super T> a;
                                    public final InterfaceC2356081H4p b;

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onCompleted() {
                                        this.a.onCompleted();
                                        this.b.unsubscribe();
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onNext(T t2) {
                                        this.a.onNext(t2);
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onError(Throwable th) {
                                        this.a.onError(th);
                                        this.b.unsubscribe();
                                    }

                                    {
                                        super(subscriber2);
                                        this.a = subscriber2;
                                        this.b = interfaceC2356081H4pLIZ;
                                    }
                                };
                                subscriber3.add(interfaceC2356081H4pLIZ);
                                this.b.unsafeSubscribe(subscriber3);
                            }

                            {
                                this.a = refCountSubscription;
                                this.b = publishSubjectLIZ;
                            }
                        });
                        Observable observable = (Observable) OnSubscribeGroupJoin.this.c.call(t1);
                        final OnSubscribeGroupJoin.ResultManager resultManager2 = this.a;
                        InterfaceC2356081H4p interfaceC2356081H4p = new Subscriber<D1>(i) { // from class: X.1H9m
                            public final int a;
                            public boolean b = true;

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onCompleted() {
                                InterfaceC2355561H2p interfaceC2355561H2pRemove;
                                if (this.b) {
                                    this.b = false;
                                    synchronized (this.c) {
                                        OnSubscribeGroupJoin.ResultManager resultManager3 = this.c;
                                        resultManager3.leftMap();
                                        interfaceC2355561H2pRemove = resultManager3.remove(Integer.valueOf(this.a));
                                    }
                                    if (interfaceC2355561H2pRemove != null) {
                                        interfaceC2355561H2pRemove.onCompleted();
                                    }
                                    this.c.group.LIZIZ(this);
                                }
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onNext(D1 d1) {
                                onCompleted();
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onError(Throwable th) {
                                this.c.errorMain(th);
                            }

                            {
                                this.a = i;
                            }
                        };
                        this.a.group.LIZ(interfaceC2356081H4p);
                        observable.unsafeSubscribe(interfaceC2356081H4p);
                        Object objCall = OnSubscribeGroupJoin.this.e.call(t1, observableUnsafeCreate);
                        synchronized (this.a) {
                            arrayList = new ArrayList(this.a.rightMap.values());
                        }
                        this.a.subscriber.onNext(objCall);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            c1h9f.onNext(it.next());
                        }
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, this);
                    }
                }
            };
            Subscriber<T2> subscriber2 = new Subscriber<T2>() { // from class: X.1H9l
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    ArrayList arrayList;
                    synchronized (this.a) {
                        OnSubscribeGroupJoin.ResultManager resultManager = this.a;
                        resultManager.rightDone = true;
                        if (resultManager.leftDone) {
                            OnSubscribeGroupJoin.ResultManager resultManager2 = this.a;
                            resultManager2.leftMap();
                            arrayList = new ArrayList(resultManager2.values());
                            OnSubscribeGroupJoin.ResultManager resultManager3 = this.a;
                            resultManager3.leftMap();
                            resultManager3.clear();
                            this.a.rightMap.clear();
                        } else {
                            arrayList = null;
                        }
                    }
                    this.a.complete(arrayList);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.errorAll(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T2 t2) {
                    final int i;
                    ArrayList arrayList;
                    try {
                        synchronized (this.a) {
                            OnSubscribeGroupJoin.ResultManager resultManager = this.a;
                            i = resultManager.rightIds;
                            resultManager.rightIds = i + 1;
                            resultManager.rightMap.put(Integer.valueOf(i), t2);
                        }
                        Observable observable = (Observable) OnSubscribeGroupJoin.this.d.call(t2);
                        final OnSubscribeGroupJoin.ResultManager resultManager2 = this.a;
                        InterfaceC2356081H4p interfaceC2356081H4p = new Subscriber<D2>(i) { // from class: X.1H9n
                            public final int a;
                            public boolean b = true;

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onCompleted() {
                                if (this.b) {
                                    this.b = false;
                                    synchronized (this.c) {
                                        this.c.rightMap.remove(Integer.valueOf(this.a));
                                    }
                                    this.c.group.LIZIZ(this);
                                }
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onNext(D2 d2) {
                                onCompleted();
                            }

                            @Override // rx.Subscriber, X.InterfaceC2355561H2p
                            public final void onError(Throwable th) {
                                this.c.errorMain(th);
                            }

                            {
                                this.a = i;
                            }
                        };
                        this.a.group.LIZ(interfaceC2356081H4p);
                        observable.unsafeSubscribe(interfaceC2356081H4p);
                        synchronized (this.a) {
                            OnSubscribeGroupJoin.ResultManager resultManager3 = this.a;
                            resultManager3.leftMap();
                            arrayList = new ArrayList(resultManager3.values());
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2355561H2p) it.next()).onNext(t2);
                        }
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, this);
                    }
                }
            };
            this.group.LIZ(subscriber);
            this.group.LIZ(subscriber2);
            OnSubscribeGroupJoin.this.a.unsafeSubscribe(subscriber);
            OnSubscribeGroupJoin.this.b.unsafeSubscribe(subscriber2);
        }

        public void errorMain(Throwable th) {
            synchronized (this) {
                leftMap();
                clear();
                this.rightMap.clear();
            }
            this.subscriber.onError(th);
            this.cancel.unsubscribe();
        }

        public void complete(List<InterfaceC2355561H2p<T2>> list) {
            if (list != null) {
                Iterator<InterfaceC2355561H2p<T2>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onCompleted();
                }
                this.subscriber.onCompleted();
                this.cancel.unsubscribe();
            }
        }

        public void errorAll(Throwable th) {
            ArrayList arrayList;
            synchronized (this) {
                leftMap();
                arrayList = new ArrayList(values());
                leftMap();
                clear();
                this.rightMap.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC2355561H2p) it.next()).onError(th);
            }
            this.subscriber.onError(th);
            this.cancel.unsubscribe();
        }

        public ResultManager(Subscriber<? super R> subscriber) {
            this.subscriber = subscriber;
            C2356191H5a c2356191H5a = new C2356191H5a();
            this.group = c2356191H5a;
            this.cancel = new RefCountSubscription(c2356191H5a);
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        ResultManager resultManager = new ResultManager(new C1H9I(subscriber, true));
        subscriber.add(resultManager);
        resultManager.init();
    }

    public OnSubscribeGroupJoin(Observable<T1> observable, Observable<T2> observable2, InterfaceC2214731BfQ<? super T1, ? extends Observable<D1>> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T2, ? extends Observable<D2>> interfaceC2214731BfQ2, InterfaceC1358280lLD<? super T1, ? super Observable<T2>, ? extends R> interfaceC1358280lLD) {
        this.a = observable;
        this.b = observable2;
        this.c = interfaceC2214731BfQ;
        this.d = interfaceC2214731BfQ2;
        this.e = interfaceC1358280lLD;
    }
}
