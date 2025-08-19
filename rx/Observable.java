package rx;

import X.AbstractC2356771H7g;
import X.AbstractC2356781H7h;
import X.C0LL4;
import X.C11IH;
import X.C1H3D;
import X.C1H3E;
import X.C1H3F;
import X.C1H3G;
import X.C1H3J;
import X.C1H3L;
import X.C1H3N;
import X.C1H3S;
import X.C1H3U;
import X.C1H3V;
import X.C1H3X;
import X.C1H48;
import X.C1H4G;
import X.C1H4I;
import X.C1H4J;
import X.C1H4K;
import X.C1H4Q;
import X.C1H4S;
import X.C1H4W;
import X.C1H4X;
import X.C1H4Y;
import X.C1H53;
import X.C1H55;
import X.C1H5G;
import X.C1H5K;
import X.C1H5M;
import X.C1H5S;
import X.C1H63;
import X.C1H6A;
import X.C1H6K;
import X.C1H6Q;
import X.C1H76;
import X.C1H79;
import X.C1H7B;
import X.C1H7C;
import X.C1H7D;
import X.C1H7E;
import X.C1H7G;
import X.C1H7L;
import X.C1H7O;
import X.C1H7R;
import X.C1H7W;
import X.C1H80;
import X.C1H81;
import X.C1H82;
import X.C1H84;
import X.C1H86;
import X.C1H8B;
import X.C1H8C;
import X.C1H8D;
import X.C1H8G;
import X.C1H8L;
import X.C1H8N;
import X.C1H8R;
import X.C1H8V;
import X.C1H96;
import X.C1H99;
import X.C1H9A;
import X.C1H9C;
import X.C1HA9;
import X.C20344014cF;
import X.C2271441Doh;
import X.C2271451Doi;
import X.C2271461Doj;
import X.C2271471Dok;
import X.C2271481Dol;
import X.C2355541H2n;
import X.C2355601H2t;
import X.C2355681H3b;
import X.C2355701H3d;
import X.C2355711H3e;
import X.C2355741H3h;
import X.C2355761H3j;
import X.C2355821H3p;
import X.C2355841H3r;
import X.C2355921H3z;
import X.C2356011H4i;
import X.C2356111H4s;
import X.C2356151H4w;
import X.C2356161H4x;
import X.C2356171H4y;
import X.C2356181H4z;
import X.C2356241H5f;
import X.C2356261H5h;
import X.C2356311H5m;
import X.C2356331H5o;
import X.C2356341H5p;
import X.C2356351H5q;
import X.C2356381H5t;
import X.C2356391H5u;
import X.C2356411H5w;
import X.C2356431H5y;
import X.C2356511H6g;
import X.C2356541H6j;
import X.C2356611H6q;
import X.C2356621H6r;
import X.C2356631H6s;
import X.C2356651H6u;
import X.C2356731H7c;
import X.C2356791H7i;
import X.C2356801H7j;
import X.C2356821H7l;
import X.C2356861H7p;
import X.C2356881H7r;
import X.C2356911H7u;
import X.C2356921H7v;
import X.C2356931H7w;
import X.C2356941H7x;
import X.C2356951H7y;
import X.C2356961H7z;
import X.C2357051H8i;
import X.C2357271H9e;
import X.C2357421H9t;
import X.C2357671HAs;
import X.C550601yX;
import X.InterfaceC1358280lLD;
import X.InterfaceC1631290sRY;
import X.InterfaceC1631370sRg;
import X.InterfaceC1632450sTQ;
import X.InterfaceC1632610sTg;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2271421Dof;
import X.InterfaceC2347871Gog;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355911H3y;
import X.InterfaceC2356001H4h;
import X.InterfaceC2356021H4j;
import X.InterfaceC2356081H4p;
import X.InterfaceC2357091H8m;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import rx.Notification;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.exceptions.Exceptions;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
import rx.exceptions.OnErrorThrowable;
import rx.exceptions.UnsubscribeFailedException;
import rx.functions.Func0;
import rx.internal.operators.CachedObservable;
import rx.internal.operators.EmptyObservableHolder;
import rx.internal.operators.NeverObservableHolder;
import rx.internal.operators.OnSubscribeAmb;
import rx.internal.operators.OnSubscribeCombineLatest;
import rx.internal.operators.OnSubscribeCreate;
import rx.internal.operators.OnSubscribeDetach;
import rx.internal.operators.OnSubscribeFlatMapCompletable;
import rx.internal.operators.OnSubscribeFlatMapSingle;
import rx.internal.operators.OnSubscribeFromArray;
import rx.internal.operators.OnSubscribeFromIterable;
import rx.internal.operators.OnSubscribeGroupJoin;
import rx.internal.operators.OnSubscribeJoin;
import rx.internal.operators.OnSubscribePublishMulticast;
import rx.internal.operators.OnSubscribeRange;
import rx.internal.operators.OnSubscribeUsing;
import rx.internal.operators.OperatorBufferWithSize;
import rx.internal.operators.OperatorEagerConcatMap;
import rx.internal.operators.OperatorElementAt;
import rx.internal.operators.OperatorGroupBy;
import rx.internal.operators.OperatorMerge;
import rx.internal.operators.OperatorPublish;
import rx.internal.operators.OperatorReplay;
import rx.internal.operators.OperatorWindowWithSize;
import rx.internal.operators.OperatorZip;
import rx.internal.producers.SingleDelayedProducer;
import rx.internal.util.InternalObservableUtils;
import rx.internal.util.ScalarSynchronousObservable;
import rx.internal.util.UtilityFunctions;
import rx.plugins.RxJavaHooks$9;
import rx.schedulers.Schedulers;

/* loaded from: classes48.dex */
public class Observable<T> {
    public final OnSubscribe<T> onSubscribe;

    public interface OnSubscribe<T> extends C1H4I<Subscriber<? super T>> {
        @Override // X.C1H4I
        /* synthetic */ void call(T t2);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, Observable<? extends T8> observable8, Observable<? extends T9> observable9, InterfaceC1631290sRY<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC1631290sRY) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9), (InterfaceC2271421Dof) new C2271441Doh());
    }

    public static <T> Observable<T> concat(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.concatMap(UtilityFunctions.LIZ());
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.concatMapDelayError(UtilityFunctions.LIZ());
    }

    public static <T> Observable<T> merge(Observable<? extends Observable<? extends T>> observable) {
        if (observable.getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) observable).LIZ(UtilityFunctions.LIZ());
        }
        return (Observable<T>) observable.lift(C2356931H7w.LIZ);
    }

    public static <T> Observable<T> merge(Observable<? extends Observable<? extends T>> observable, int i) {
        if (observable.getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) observable).LIZ(UtilityFunctions.LIZ());
        }
        return (Observable<T>) observable.lift(OperatorMerge.LIZ(i, false));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        return merge(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7});
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        return merge(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8});
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        return merge(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9});
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends Observable<? extends T>> observable, int i) {
        return (Observable<T>) observable.lift(OperatorMerge.LIZ(i, true));
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        return mergeDelayError(just(observable, observable2, observable3, observable4));
    }

    public static <R> Observable<R> zip(Iterable<? extends Observable<?>> iterable, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Observable<?>> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return just(arrayList.toArray(new Observable[arrayList.size()])).lift(new OperatorZip((InterfaceC2271421Dof) interfaceC2271421Dof));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, Observable<? extends T8> observable8, InterfaceC1631370sRg<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC1631370sRg) {
        return just(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8}).lift(new OperatorZip((C1H8C) null));
    }

    public final Observable<List<T>> buffer(int i, int i2) {
        return (Observable<List<T>>) lift(new OperatorBufferWithSize(i, i2));
    }

    public final <TOpening, TClosing> Observable<List<T>> buffer(Observable<? extends TOpening> observable, InterfaceC2214731BfQ<? super TOpening, ? extends Observable<? extends TClosing>> interfaceC2214731BfQ) {
        return (Observable<List<T>>) lift(new C2356261H5h(observable, interfaceC2214731BfQ));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9));
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, int i, long j, TimeUnit timeUnit) {
        return replay(interfaceC2214731BfQ, i, j, timeUnit, Schedulers.computation());
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize < 0");
        }
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this, i, j, timeUnit, scheduler), interfaceC2214731BfQ);
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, long j, TimeUnit timeUnit) {
        return replay(interfaceC2214731BfQ, j, timeUnit, Schedulers.computation());
    }

    public final C1H7D<T> replay(int i, long j, TimeUnit timeUnit) {
        return replay(i, j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        return concat(just(t2, t3, t4, t5, t6, t7, t8, t9, t10), this);
    }

    public final C1H7D<T> replay() {
        C1H8G c1h8g = OperatorReplay.d;
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new C1H8L(atomicReference, c1h8g), this, atomicReference, c1h8g);
    }

    public final C1H7D<T> replay(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize < 0");
        }
        C2356821H7l c2356821H7l = new C2356821H7l(i, timeUnit.toMillis(j), scheduler);
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new C1H8L(atomicReference, c2356821H7l), this, atomicReference, c2356821H7l);
    }

    public final C1H7D<T> replay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        C2356821H7l c2356821H7l = new C2356821H7l(UserPublishActiveness.INVALID_VALUE, timeUnit.toMillis(j), scheduler);
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorReplay(new C1H8L(atomicReference, c2356821H7l), this, atomicReference, c2356821H7l);
    }

    public final <T1, T2, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, C1H7R<? super T, ? super T1, ? super T2, R> c1h7r) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2}, null, new C2356621H6r(c1h7r)));
    }

    public final Observable<Observable<T>> window(int i, int i2) {
        if (i <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count > 0 required but it was ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (i2 <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skip > 0 required but it was ");
            sb2.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        return (Observable<Observable<T>>) lift(new OperatorWindowWithSize(i, i2));
    }

    public final <TOpening, TClosing> Observable<Observable<T>> window(Observable<? extends TOpening> observable, InterfaceC2214731BfQ<? super TOpening, ? extends Observable<? extends TClosing>> interfaceC2214731BfQ) {
        return (Observable<Observable<T>>) lift(new C2357051H8i(observable, interfaceC2214731BfQ));
    }

    public static <T> Observable<T> empty() {
        return EmptyObservableHolder.instance();
    }

    public static <T> Observable<T> never() {
        return NeverObservableHolder.instance();
    }

    public final Observable<T> asObservable() {
        return (Observable<T>) lift(C2356941H7x.LIZ);
    }

    public final <T2> Observable<T2> dematerialize() {
        return (Observable<T2>) lift(C1H82.LIZ);
    }

    public final Observable<T> distinct() {
        return (Observable<T>) lift(C2355761H3j.LIZ);
    }

    public final Observable<T> distinctUntilChanged() {
        return (Observable<T>) lift(C2355841H3r.LIZ);
    }

    public final Observable<T> ignoreElements() {
        return (Observable<T>) lift(C1H3J.LIZ);
    }

    public final Observable<Boolean> isEmpty() {
        return lift(InternalObservableUtils.IS_EMPTY);
    }

    public final Observable<Notification<T>> materialize() {
        return (Observable<Notification<T>>) lift(C2356951H7y.LIZ);
    }

    public final Observable<Observable<T>> nest() {
        return just(this);
    }

    public final Observable<T> onBackpressureBuffer() {
        return (Observable<T>) lift(C1H81.LIZ);
    }

    public final Observable<T> onBackpressureDrop() {
        return (Observable<T>) lift(C2356791H7i.LIZ);
    }

    public final Observable<T> onBackpressureLatest() {
        return (Observable<T>) lift(C1H84.LIZ);
    }

    public final Observable<T> retry() {
        return C2356311H5m.LIZIZ(this, C2356311H5m.f);
    }

    public final Observable<T> serialize() {
        return (Observable<T>) lift(C1H3V.LIZ);
    }

    public final Observable<T> single() {
        return (Observable<T>) lift(C1H4X.LIZ);
    }

    public final C11IH<T> toBlocking() {
        return (C11IH<T>) new Object() { // from class: X.11IH
        };
    }

    public final Observable<List<T>> toList() {
        return (Observable<List<T>>) lift(C1H3N.LIZ);
    }

    public final Observable<T> cache() {
        return CachedObservable.LIZ(this, 16);
    }

    public final Observable<Integer> count() {
        return reduce(0, InternalObservableUtils.COUNTER);
    }

    public final Observable<Long> countLong() {
        return reduce(0L, InternalObservableUtils.LONG_COUNTER);
    }

    public final Observable<T> first() {
        return take(1).single();
    }

    public final Observable<T> onTerminateDetach() {
        return unsafeCreate(new OnSubscribeDetach(this));
    }

    public final InterfaceC2356081H4p subscribe() {
        C1H63 c1h63 = C2356861H7p.LIZ;
        return subscribe((Subscriber) new C1H4J(c1h63, InternalObservableUtils.ERROR_NOT_IMPLEMENTED, c1h63));
    }

    public final Observable<C550601yX<T>> timeInterval() {
        return timeInterval(Schedulers.computation());
    }

    public final Observable<C20344014cF<T>> timestamp() {
        return timestamp(Schedulers.computation());
    }

    public C2356011H4i<T> toSingle() {
        return new C2356011H4i<>(new InterfaceC2356001H4h<T>(this) { // from class: X.1H4c
            public final Observable<T> a;

            {
                this.a = this;
            }

            @Override // X.C1H4I
            public final void call(Object obj) {
                final AbstractC2355961H4d abstractC2355961H4d = (AbstractC2355961H4d) obj;
                Subscriber<? super T> subscriber = new Subscriber<Object>() { // from class: X.1H4b
                    public boolean a;
                    public boolean b;
                    public Object c;

                    @Override // rx.Subscriber
                    public final void onStart() {
                        request(2L);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (!this.a) {
                            if (this.b) {
                                abstractC2355961H4d.LIZIZ(this.c);
                            } else {
                                abstractC2355961H4d.LIZ(new NoSuchElementException("Observable emitted no items"));
                            }
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        abstractC2355961H4d.LIZ(th);
                        unsubscribe();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        if (this.b) {
                            this.a = true;
                            abstractC2355961H4d.LIZ(new IllegalArgumentException("Observable emitted too many elements"));
                            unsubscribe();
                        } else {
                            this.b = true;
                            this.c = obj2;
                        }
                    }
                };
                abstractC2355961H4d.a.LIZ(subscriber);
                this.a.unsafeSubscribe(subscriber);
            }
        });
    }

    public final Observable<List<T>> toSortedList() {
        return (Observable<List<T>>) lift(new C1H3L(10));
    }

    public final Observable<T> last() {
        return takeLast(1).single();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1H8M] */
    public final C1H7D<T> publish() {
        final AtomicReference atomicReference = new AtomicReference();
        return new OperatorPublish(new OnSubscribe<Object>() { // from class: X.1H8M
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0002, code lost:
            
                continue;
             */
            @Override // rx.Observable.OnSubscribe, X.C1H4I
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void call(java.lang.Object r8) {
                /*
                    r7 = this;
                    rx.Subscriber r8 = (rx.Subscriber) r8
                L2:
                    java.util.concurrent.atomic.AtomicReference r0 = r1
                    java.lang.Object r2 = r0.get()
                    X.1H8H r2 = (X.C1H8H) r2
                    r6 = 0
                    if (r2 == 0) goto L45
                    boolean r0 = r2.isUnsubscribed()
                    if (r0 != 0) goto L45
                    r5 = r2
                L14:
                    rx.internal.operators.OperatorPublish$InnerProducer r4 = new rx.internal.operators.OperatorPublish$InnerProducer
                    r4.<init>(r5, r8)
                L19:
                    java.util.concurrent.atomic.AtomicReference<rx.internal.operators.OperatorPublish$InnerProducer[]> r0 = r5.d
                    java.lang.Object r3 = r0.get()
                    rx.internal.operators.OperatorPublish$InnerProducer[] r3 = (rx.internal.operators.OperatorPublish.InnerProducer[]) r3
                    rx.internal.operators.OperatorPublish$InnerProducer[] r0 = X.C1H8H.i
                    if (r3 == r0) goto L2
                    int r1 = r3.length
                    int r0 = r1 + 1
                    rx.internal.operators.OperatorPublish$InnerProducer[] r2 = new rx.internal.operators.OperatorPublish.InnerProducer[r0]
                    java.lang.System.arraycopy(r3, r6, r2, r6, r1)
                    r2[r1] = r4
                    java.util.concurrent.atomic.AtomicReference<rx.internal.operators.OperatorPublish$InnerProducer[]> r1 = r5.d
                L31:
                    boolean r0 = r1.compareAndSet(r3, r2)
                    if (r0 == 0) goto L3e
                    r8.add(r4)
                    r8.setProducer(r4)
                    return
                L3e:
                    java.lang.Object r0 = r1.get()
                    if (r0 == r3) goto L31
                    goto L19
                L45:
                    X.1H8H r5 = new X.1H8H
                    java.util.concurrent.atomic.AtomicReference r0 = r1
                    r5.<init>(r0)
                    X.1H8u r1 = new X.1H8u
                    r1.<init>(r5)
                    X.1H9X r0 = new X.1H9X
                    r0.<init>(r1)
                    r5.add(r0)
                    java.util.concurrent.atomic.AtomicReference r1 = r1
                L5b:
                    boolean r0 = r1.compareAndSet(r2, r5)
                    if (r0 != 0) goto L14
                    java.lang.Object r0 = r1.get()
                    if (r0 == r2) goto L5b
                    goto L2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1H8M.call(java.lang.Object):void");
            }
        }, this, atomicReference);
    }

    public final Observable<T> repeat() {
        return unsafeCreate(new C2356311H5m(this, C2356311H5m.f, false, true, Schedulers.trampoline()));
    }

    public final Observable<T> share() {
        C1H7D<T> c1h7dPublish = publish();
        c1h7dPublish.getClass();
        return unsafeCreate(new C2357421H9t(c1h7dPublish));
    }

    public final Observable<T> sorted() {
        return (Observable<T>) toSortedList().flatMapIterable(UtilityFunctions.LIZ());
    }

    public final InterfaceC2355911H3y<T> test() {
        C2355601H2t c2355601H2t = new C2355601H2t(Long.MAX_VALUE);
        C2355921H3z c2355921H3z = new C2355921H3z(c2355601H2t);
        c2355921H3z.add(c2355601H2t);
        subscribe((InterfaceC2355561H2p) c2355921H3z);
        return c2355921H3z;
    }

    public C1H53 toCompletable() {
        try {
            return new C1H53(new C1H55() { // from class: X.1H7S
                @Override // X.C1H4I
                public final void call(InterfaceC2356841H7n interfaceC2356841H7n) {
                    final InterfaceC2356841H7n interfaceC2356841H7n2 = interfaceC2356841H7n;
                    Subscriber<Object> subscriber = new Subscriber<Object>() { // from class: X.1H7U
                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(Object obj) {
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onCompleted() {
                            interfaceC2356841H7n2.onCompleted();
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onError(Throwable th) {
                            interfaceC2356841H7n2.onError(th);
                        }
                    };
                    interfaceC2356841H7n2.onSubscribe(subscriber);
                    this.a.unsafeSubscribe(subscriber);
                }
            });
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C2356161H4x.LIZ(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final void forEach(C1H4I<? super T> c1h4i) {
        subscribe(c1h4i);
    }

    public Observable(OnSubscribe<T> onSubscribe) {
        this.onSubscribe = onSubscribe;
    }

    public static <S, T> Observable<T> create(AbstractC2356781H7h<S, T> abstractC2356781H7h) {
        return unsafeCreate(abstractC2356781H7h);
    }

    public static <T> Observable<T> just(T t2) {
        return new ScalarSynchronousObservable(t2);
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.lift(C2356921H7v.LIZ);
    }

    public static <T> Observable<T> switchOnNext(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.lift(C2356961H7z.LIZ);
    }

    public static <T> Observable<T> switchOnNextDelayError(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.lift(C1H80.LIZ);
    }

    public final Observable<T> ambWith(Observable<? extends T> observable) {
        return amb(this, observable);
    }

    public final Observable<List<T>> buffer(int i) {
        return buffer(i, i);
    }

    public final Observable<T> cache(int i) {
        return cacheWithInitialCapacity(i);
    }

    public final Observable<T> cacheWithInitialCapacity(int i) {
        return CachedObservable.LIZ(this, i);
    }

    public <R> Observable<R> compose(C1H7E<? super T, ? extends R> c1h7e) {
        return (Observable) c1h7e.call(this);
    }

    public final <R> Observable<R> concatMapEager(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        return concatMapEager(interfaceC2214731BfQ, C1H6A.c);
    }

    public final Observable<T> concatWith(Observable<? extends T> observable) {
        return concat(this, observable);
    }

    public final <R> Observable<R> flatMapIterable(InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ) {
        return flatMapIterable(interfaceC2214731BfQ, C1H6A.c);
    }

    public final Observable<T> limit(int i) {
        return take(i);
    }

    public final Observable<T> mergeWith(Observable<? extends T> observable) {
        return merge(this, observable);
    }

    public final Observable<T> startWith(Observable<T> observable) {
        return concat(observable, this);
    }

    public final InterfaceC2356081H4p subscribe(Subscriber<? super T> subscriber) {
        return subscribe(subscriber, this);
    }

    public final <V> Observable<T> timeout(InterfaceC2214731BfQ<? super T, ? extends Observable<V>> interfaceC2214731BfQ) {
        return timeout((Func0) null, interfaceC2214731BfQ, (Observable) null);
    }

    public final <R> R to(InterfaceC2214731BfQ<? super Observable<T>, R> interfaceC2214731BfQ) {
        return interfaceC2214731BfQ.call(this);
    }

    public final Observable<Observable<T>> window(int i) {
        return window(i, i);
    }

    public static <T> Observable<T> amb(Iterable<? extends Observable<? extends T>> iterable) {
        return unsafeCreate(new OnSubscribeAmb(iterable));
    }

    public static <T> Observable<T> concatEager(Observable<? extends Observable<? extends T>> observable) {
        return (Observable<T>) observable.concatMapEager(UtilityFunctions.LIZ());
    }

    public static <S, T> Observable<T> create(AbstractC2356771H7g<S, T> abstractC2356771H7g) {
        return unsafeCreate(abstractC2356771H7g);
    }

    public static <T> Observable<T> defer(final Func0<Observable<T>> func0) {
        return unsafeCreate(new OnSubscribe<T>(func0) { // from class: X.1H4F
            public final Func0<? extends Observable<? extends T>> a;

            {
                this.a = func0;
            }

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                try {
                    this.a.call().unsafeSubscribe(new C2355891H3w(subscriber, subscriber));
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber);
                }
            }
        });
    }

    public static <T> Observable<T> error(final Throwable th) {
        return unsafeCreate(new OnSubscribe<T>(th) { // from class: X.1H4O
            public final Throwable a;

            {
                this.a = th;
            }

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                ((Subscriber) obj).onError(this.a);
            }
        });
    }

    public static <T> Observable<T> fromCallable(final Callable<? extends T> callable) {
        return unsafeCreate(new OnSubscribe<T>(callable) { // from class: X.1H3W
            public final Callable<? extends T> a;

            {
                this.a = callable;
            }

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(subscriber);
                subscriber.setProducer(singleDelayedProducer);
                try {
                    singleDelayedProducer.setValue(this.a.call());
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber);
                }
            }
        });
    }

    public static <T> Observable<T> unsafeCreate(OnSubscribe<T> onSubscribe) {
        C2356151H4w c2356151H4w = C2356161H4x.LIZIZ;
        if (c2356151H4w != null) {
            c2356151H4w.call(onSubscribe);
            onSubscribe = onSubscribe;
        }
        return new Observable<>(onSubscribe);
    }

    public final Observable<Boolean> all(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return lift(new C1H3E(interfaceC2214731BfQ));
    }

    public final <B> Observable<List<T>> buffer(Observable<B> observable) {
        return buffer(observable, 16);
    }

    public final <R> Observable<R> cast(final Class<R> cls) {
        return lift(new InterfaceC2356021H4j<R, T>(cls) { // from class: X.1H3o
            public final Class<R> a;

            {
                this.a = cls;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, this.a) { // from class: X.1H3n
                    public final Subscriber<? super R> a;
                    public final Class<R> b;
                    public boolean c;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (this.c) {
                            return;
                        }
                        this.a.onCompleted();
                    }

                    @Override // rx.Subscriber
                    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                        this.a.setProducer(interfaceC2355971H4e);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        if (this.c) {
                            C2356161H4x.LIZ(th);
                        } else {
                            this.c = true;
                            this.a.onError(th);
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) throws Throwable {
                        try {
                            this.a.onNext(this.b.cast(t2));
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            unsubscribe();
                            onError(OnErrorThrowable.addValueAsLastCause(th, t2));
                        }
                    }

                    {
                        this.a = subscriber;
                        this.b = cls;
                    }
                };
                subscriber.add(subscriber2);
                return subscriber2;
            }
        });
    }

    public final Observable<Boolean> contains(Object obj) {
        return exists(InternalObservableUtils.equalsWith(obj));
    }

    public final Observable<T> defaultIfEmpty(T t2) {
        return switchIfEmpty(just(t2));
    }

    public final <U> Observable<T> distinct(InterfaceC2214731BfQ<? super T, ? extends U> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C1H3G(interfaceC2214731BfQ));
    }

    public final <U> Observable<T> distinctUntilChanged(InterfaceC2214731BfQ<? super T, ? extends U> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2355821H3p(interfaceC2214731BfQ));
    }

    public final Observable<T> doAfterTerminate(C1H48 c1h48) {
        return (Observable<T>) lift(new C2356651H6u(c1h48));
    }

    public final Observable<T> doOnEach(InterfaceC2355561H2p<? super T> interfaceC2355561H2p) {
        return unsafeCreate(new C1H3S(this, interfaceC2355561H2p));
    }

    public final Observable<T> doOnRequest(C1H4I<? super Long> c1h4i) {
        return (Observable<T>) lift(new C1H4G(c1h4i));
    }

    public final Observable<T> doOnSubscribe(final C1H48 c1h48) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(c1h48) { // from class: X.1H4B
            public final C1H48 a;

            {
                this.a = c1h48;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                this.a.call();
                return new C2355891H3w(subscriber, subscriber);
            }
        });
    }

    public final Observable<T> doOnUnsubscribe(final C1H48 c1h48) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(c1h48) { // from class: X.1H4U
            public final C1H48 a;

            {
                this.a = c1h48;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                subscriber.add(new C1H9X(this.a));
                return new C2355891H3w(subscriber, subscriber);
            }
        });
    }

    public final Observable<T> elementAt(int i) {
        return (Observable<T>) lift(new OperatorElementAt(i, null, false));
    }

    public final Observable<Boolean> exists(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return lift(new C1H3D(interfaceC2214731BfQ, false));
    }

    public final Observable<T> filter(final InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return unsafeCreate(new OnSubscribe<T>(this, interfaceC2214731BfQ) { // from class: X.1H3R
            public final Observable<T> a;
            public final InterfaceC2214731BfQ<? super T, Boolean> b;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, this.b) { // from class: X.1H3C
                    public final Subscriber<? super T> a;
                    public final InterfaceC2214731BfQ<? super T, Boolean> b;
                    public boolean c;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (this.c) {
                            return;
                        }
                        this.a.onCompleted();
                    }

                    @Override // rx.Subscriber
                    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                        super.setProducer(interfaceC2355971H4e);
                        this.a.setProducer(interfaceC2355971H4e);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        if (this.c) {
                            C2356161H4x.LIZ(th);
                        } else {
                            this.c = true;
                            this.a.onError(th);
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) throws Throwable {
                        try {
                            if (this.b.call(t2).booleanValue()) {
                                this.a.onNext(t2);
                            } else {
                                request(1L);
                            }
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            unsubscribe();
                            onError(OnErrorThrowable.addValueAsLastCause(th, t2));
                        }
                    }

                    {
                        this.a = subscriber;
                        this.b = interfaceC2214731BfQ;
                        request(0L);
                    }
                };
                subscriber.add(subscriber2);
                this.a.unsafeSubscribe(subscriber2);
            }

            {
                this.a = this;
                this.b = interfaceC2214731BfQ;
            }
        });
    }

    public final Observable<T> finallyDo(C1H48 c1h48) {
        return (Observable<T>) lift(new C2356651H6u(c1h48));
    }

    public final Observable<T> last(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return filter(interfaceC2214731BfQ).takeLast(1).single();
    }

    public final <R> Observable<R> lift(final InterfaceC2356021H4j<? extends R, ? super T> interfaceC2356021H4j) {
        final OnSubscribe<T> onSubscribe = this.onSubscribe;
        return unsafeCreate(new OnSubscribe<R>(onSubscribe, interfaceC2356021H4j) { // from class: X.1H4r
            public final Observable.OnSubscribe<T> a;
            public final InterfaceC2356021H4j<? extends R, ? super T> b;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) throws Throwable {
                Subscriber subscriber = (Subscriber) obj;
                try {
                    InterfaceC2356021H4j<? extends R, ? super T> interfaceC2356021H4j2 = this.b;
                    RxJavaHooks$9 rxJavaHooks$9 = C2356161H4x.LJIILIIL;
                    if (rxJavaHooks$9 != null) {
                        rxJavaHooks$9.call((InterfaceC2356021H4j) interfaceC2356021H4j2);
                        interfaceC2356021H4j2 = interfaceC2356021H4j2;
                    }
                    Subscriber subscriber2 = (Subscriber) interfaceC2356021H4j2.call(subscriber);
                    try {
                        subscriber2.onStart();
                        this.a.call(subscriber2);
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        subscriber2.onError(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    subscriber.onError(th2);
                }
            }

            {
                this.a = onSubscribe;
                this.b = interfaceC2356021H4j;
            }
        });
    }

    public final <R> Observable<R> map(final InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ) {
        return unsafeCreate(new OnSubscribe<R>(this, interfaceC2214731BfQ) { // from class: X.1H3m
            public final Observable<T> a;
            public final InterfaceC2214731BfQ<? super T, ? extends R> b;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, this.b) { // from class: X.1H3l
                    public final Subscriber<? super R> a;
                    public final InterfaceC2214731BfQ<? super T, ? extends R> b;
                    public boolean c;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (this.c) {
                            return;
                        }
                        this.a.onCompleted();
                    }

                    @Override // rx.Subscriber
                    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                        this.a.setProducer(interfaceC2355971H4e);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        if (this.c) {
                            C2356161H4x.LIZ(th);
                        } else {
                            this.c = true;
                            this.a.onError(th);
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) throws Throwable {
                        try {
                            this.a.onNext(this.b.call(t2));
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            unsubscribe();
                            onError(OnErrorThrowable.addValueAsLastCause(th, t2));
                        }
                    }

                    {
                        this.a = subscriber;
                        this.b = interfaceC2214731BfQ;
                    }
                };
                subscriber.add(subscriber2);
                this.a.unsafeSubscribe(subscriber2);
            }

            {
                this.a = this;
                this.b = interfaceC2214731BfQ;
            }
        });
    }

    public final <R> Observable<R> ofType(Class<R> cls) {
        return filter(InternalObservableUtils.isInstanceOf(cls)).cast(cls);
    }

    public final Observable<T> onBackpressureBuffer(long j) {
        return (Observable<T>) lift(new C2356881H7r(j, null, C2356911H7u.LIZ));
    }

    public final Observable<T> onBackpressureDrop(C1H4I<? super T> c1h4i) {
        return (Observable<T>) lift(new C2356801H7j(c1h4i));
    }

    public final Observable<T> onErrorResumeNext(final Observable<? extends T> observable) {
        return (Observable<T>) lift(new C2356391H5u(new InterfaceC2214731BfQ<Throwable, Observable<Object>>() { // from class: X.1H7P
            @Override // X.InterfaceC2214731BfQ
            public final Observable<Object> call(Throwable th) {
                return this.a;
            }
        }));
    }

    public final Observable<T> onErrorReturn(final InterfaceC2214731BfQ<? super Throwable, ? extends T> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2356391H5u(new InterfaceC2214731BfQ<Throwable, Observable<Object>>() { // from class: X.1H7J
            @Override // X.InterfaceC2214731BfQ
            public final Observable<Object> call(Throwable th) {
                return Observable.just(interfaceC2214731BfQ.call(th));
            }
        }));
    }

    public final Observable<T> onExceptionResumeNext(final Observable<? extends T> observable) {
        return (Observable<T>) lift(new C2356391H5u(new InterfaceC2214731BfQ<Throwable, Observable<Object>>() { // from class: X.1H6t
            @Override // X.InterfaceC2214731BfQ
            public final Observable<Object> call(Throwable th) {
                Throwable th2 = th;
                if (th2 instanceof Exception) {
                    return this.a;
                }
                return Observable.error(th2);
            }
        }));
    }

    public final <R> Observable<R> publish(final InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ) {
        return unsafeCreate(new OnSubscribe<Object>(this) { // from class: X.1H6N
            public final /* synthetic */ boolean a = false;
            public final /* synthetic */ Observable c;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                final Subscriber subscriber = (Subscriber) obj;
                final OnSubscribePublishMulticast onSubscribePublishMulticast = new OnSubscribePublishMulticast(C1H6A.c, this.a);
                Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H6i
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        onSubscribePublishMulticast.unsubscribe();
                        subscriber.onCompleted();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        subscriber.onNext(obj2);
                    }

                    @Override // rx.Subscriber
                    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                        subscriber.setProducer(interfaceC2355971H4e);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        onSubscribePublishMulticast.unsubscribe();
                        subscriber.onError(th);
                    }
                };
                subscriber.add(onSubscribePublishMulticast);
                subscriber.add(subscriber2);
                ((Observable) interfaceC2214731BfQ.call(Observable.unsafeCreate(onSubscribePublishMulticast))).unsafeSubscribe(subscriber2);
                this.c.unsafeSubscribe(onSubscribePublishMulticast.subscriber());
            }

            {
                this.c = this;
            }
        });
    }

    public final Observable<T> repeat(long j) {
        return C2356311H5m.LIZ(this, j, Schedulers.trampoline());
    }

    public final Observable<T> retry(final InterfaceC1358280lLD<Integer, Throwable, Boolean> interfaceC1358280lLD) {
        return (Observable<T>) nest().lift(new InterfaceC2356021H4j<T, Observable<T>>(interfaceC1358280lLD) { // from class: X.1H5n
            public final InterfaceC1358280lLD<Integer, Throwable, Boolean> a;

            {
                this.a = interfaceC1358280lLD;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                C1HAL c1halCreateWorker = Schedulers.trampoline().createWorker();
                subscriber.add(c1halCreateWorker);
                C2357211H8y c2357211H8y = new C2357211H8y();
                subscriber.add(c2357211H8y);
                C2356591H6o c2356591H6o = new C2356591H6o();
                subscriber.setProducer(c2356591H6o);
                return new C2356971H8a(subscriber, this.a, c1halCreateWorker, c2357211H8y, c2356591H6o);
            }
        });
    }

    public final Observable<T> retryWhen(InterfaceC2214731BfQ<? super Observable<? extends Throwable>, ? extends Observable<?>> interfaceC2214731BfQ) {
        return C2356311H5m.LIZIZ(this, InternalObservableUtils.createRetryDematerializer(interfaceC2214731BfQ));
    }

    public final Observable<T> scan(InterfaceC1358280lLD<T, T, T> interfaceC1358280lLD) {
        return (Observable<T>) lift(new C1H7W(C1H7W.c, interfaceC1358280lLD));
    }

    public final Observable<T> single(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return filter(interfaceC2214731BfQ).single();
    }

    public final Observable<T> singleOrDefault(T t2) {
        return (Observable<T>) lift(new C1H4W(true, t2));
    }

    public final <U> Observable<T> skipUntil(final Observable<U> observable) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(observable) { // from class: X.1H3Q
            public final Observable<U> a;

            {
                this.a = observable;
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                final C1H9I c1h9i = new C1H9I(subscriber, true);
                final AtomicBoolean atomicBoolean = new AtomicBoolean();
                Subscriber<? super U> subscriber2 = new Subscriber<Object>() { // from class: X.1H30
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        unsubscribe();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        c1h9i.onError(th);
                        c1h9i.unsubscribe();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        atomicBoolean.set(true);
                        unsubscribe();
                    }
                };
                subscriber.add(subscriber2);
                this.a.unsafeSubscribe(subscriber2);
                return new Subscriber<Object>(subscriber) { // from class: X.1H2z
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        c1h9i.onCompleted();
                        unsubscribe();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        c1h9i.onError(th);
                        unsubscribe();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        if (atomicBoolean.get()) {
                            c1h9i.onNext(obj2);
                        } else {
                            request(1L);
                        }
                    }
                };
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1H4R] */
    public final Observable<T> skipWhile(final InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C1H4Q(new InterfaceC1358280lLD<Object, Integer, Boolean>() { // from class: X.1H4R
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.InterfaceC1358280lLD
            public final Boolean call(Object obj, Integer num) {
                return interfaceC2214731BfQ.call(obj);
            }
        }));
    }

    public final Observable<T> sorted(InterfaceC1358280lLD<? super T, ? super T, Integer> interfaceC1358280lLD) {
        return (Observable<T>) toSortedList(interfaceC1358280lLD).flatMapIterable(UtilityFunctions.LIZ());
    }

    public final Observable<T> subscribeOn(Scheduler scheduler) {
        return subscribeOn(scheduler, !(this.onSubscribe instanceof OnSubscribeCreate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> switchMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        return switchOnNext(map(interfaceC2214731BfQ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> switchMapDelayError(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        return switchOnNextDelayError(map(interfaceC2214731BfQ));
    }

    public final Observable<T> takeFirst(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return filter(interfaceC2214731BfQ).take(1);
    }

    public final Observable<T> takeUntil(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C1H3F(interfaceC2214731BfQ));
    }

    public final Observable<T> takeWhile(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2355741H3h(interfaceC2214731BfQ));
    }

    public final <K> Observable<Map<K, T>> toMap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ) {
        return unsafeCreate(new C2356351H5q(this, interfaceC2214731BfQ, UtilityFunctions.LIZ(), null));
    }

    public final Observable<T> unsubscribeOn(Scheduler scheduler) {
        return (Observable<T>) lift(new C1H4Y(scheduler));
    }

    public static <T> Observable<T> concatEager(Iterable<? extends Observable<? extends T>> iterable) {
        return from(iterable).concatMapEager(UtilityFunctions.LIZ());
    }

    public final <R> Observable<R> concatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).LIZ(interfaceC2214731BfQ);
        }
        return unsafeCreate(new C2356731H7c(this, interfaceC2214731BfQ, 0));
    }

    public final <R> Observable<R> concatMapDelayError(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).LIZ(interfaceC2214731BfQ);
        }
        return unsafeCreate(new C2356731H7c(this, interfaceC2214731BfQ, 2));
    }

    public final <R> Observable<R> concatMapIterable(InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ) {
        int i = C1H6A.c;
        if (this instanceof ScalarSynchronousObservable) {
            return unsafeCreate(new C2355701H3d(((ScalarSynchronousObservable) this).a, interfaceC2214731BfQ));
        }
        return unsafeCreate(new C2355711H3e(this, interfaceC2214731BfQ, i));
    }

    public final <U> Observable<T> delaySubscription(Func0<? extends Observable<U>> func0) {
        return unsafeCreate(new C2356241H5f(this, func0));
    }

    public final Observable<T> distinctUntilChanged(InterfaceC1358280lLD<? super T, ? super T, Boolean> interfaceC1358280lLD) {
        return (Observable<T>) lift(new C2355821H3p(interfaceC1358280lLD));
    }

    public final Observable<T> doOnCompleted(C1H48 c1h48) {
        C1H63 c1h63 = C2356861H7p.LIZ;
        return unsafeCreate(new C1H3S(this, new C1H4K(c1h63, c1h63, c1h48)));
    }

    public final Observable<T> doOnEach(final C1H4I<Notification<? super T>> c1h4i) {
        return unsafeCreate(new C1H3S(this, new InterfaceC2355561H2p<T>(c1h4i) { // from class: X.1H6c
            public final C1H4I<Notification<? super T>> a;

            @Override // X.InterfaceC2355561H2p
            public final void onCompleted() {
                this.a.call(Notification.LIZLLL);
            }

            {
                this.a = c1h4i;
            }

            @Override // X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a.call(new Notification<>(Notification.Kind.OnError, null, th));
            }

            @Override // X.InterfaceC2355561H2p
            public final void onNext(T t2) {
                this.a.call(new Notification<>(Notification.Kind.OnNext, t2, null));
            }
        }));
    }

    public final Observable<T> doOnError(C1H4I<? super Throwable> c1h4i) {
        C1H63 c1h63 = C2356861H7p.LIZ;
        return unsafeCreate(new C1H3S(this, new C1H4K(c1h63, c1h4i, c1h63)));
    }

    public final Observable<T> doOnNext(C1H4I<? super T> c1h4i) {
        C1H63 c1h63 = C2356861H7p.LIZ;
        return unsafeCreate(new C1H3S(this, new C1H4K(c1h4i, c1h63, c1h63)));
    }

    public final Observable<T> doOnTerminate(final C1H48 c1h48) {
        return unsafeCreate(new C1H3S(this, new C1H4K(C2356861H7p.LIZ, new C1H4I<T>(c1h48) { // from class: X.1H6l
            public final C1H48 a;

            {
                this.a = c1h48;
            }

            @Override // X.C1H4I
            public final void call(T t2) {
                this.a.call();
            }
        }, c1h48)));
    }

    public final Observable<T> first(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return takeFirst(interfaceC2214731BfQ).single();
    }

    public final Observable<T> firstOrDefault(T t2) {
        return take(1).singleOrDefault(t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        if (getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) this).LIZ(interfaceC2214731BfQ);
        }
        return merge(map(interfaceC2214731BfQ));
    }

    public final Observable<T> flatMapCompletable(InterfaceC2214731BfQ<? super T, ? extends C1H53> interfaceC2214731BfQ) {
        return flatMapCompletable(interfaceC2214731BfQ, false, UserPublishActiveness.INVALID_VALUE);
    }

    public final <R> Observable<R> flatMapSingle(InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> interfaceC2214731BfQ) {
        return flatMapSingle(interfaceC2214731BfQ, false, UserPublishActiveness.INVALID_VALUE);
    }

    public final <K> Observable<C2356111H4s<K, T>> groupBy(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ) {
        return (Observable<C2356111H4s<K, T>>) lift(new OperatorGroupBy(interfaceC2214731BfQ, UtilityFunctions.LIZ(), C1H6A.c, null));
    }

    public final Observable<T> lastOrDefault(T t2) {
        return takeLast(1).singleOrDefault(t2);
    }

    public final Observable<T> onErrorResumeNext(InterfaceC2214731BfQ<? super Throwable, ? extends Observable<? extends T>> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2356391H5u(interfaceC2214731BfQ));
    }

    public final Observable<T> reduce(final InterfaceC1358280lLD<T, T, T> interfaceC1358280lLD) {
        return unsafeCreate(new OnSubscribe<T>(this, interfaceC1358280lLD) { // from class: X.1H4u
            public final Observable<T> a;
            public final InterfaceC1358280lLD<T, T, T> b;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                final Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, this.b) { // from class: X.1H4t
                    public static final Object e = new Object();
                    public final Subscriber<? super T> a;
                    public final InterfaceC1358280lLD<T, T, T> b;
                    public T c = (T) e;
                    public boolean d;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        if (this.d) {
                            return;
                        }
                        this.d = true;
                        T t2 = this.c;
                        if (t2 != e) {
                            this.a.onNext(t2);
                            this.a.onCompleted();
                        } else {
                            this.a.onError(new NoSuchElementException());
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        if (!this.d) {
                            this.d = true;
                            this.a.onError(th);
                        } else {
                            C2356161H4x.LIZ(th);
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) throws Throwable {
                        if (this.d) {
                            return;
                        }
                        T t3 = this.c;
                        if (t3 == e) {
                            this.c = t2;
                            return;
                        }
                        try {
                            this.c = this.b.call(t3, t2);
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            unsubscribe();
                            onError(th);
                        }
                    }

                    {
                        this.a = subscriber;
                        this.b = interfaceC1358280lLD;
                        request(0L);
                    }
                };
                subscriber.add(subscriber2);
                subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H4v
                    @Override // X.InterfaceC2355971H4e
                    public final void request(long j) {
                        C2356121H4t c2356121H4t = subscriber2;
                        c2356121H4t.getClass();
                        if (j >= 0) {
                            if (j != 0) {
                                c2356121H4t.request(Long.MAX_VALUE);
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("n >= 0 required but it was ");
                            sb.append(j);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    }
                });
                this.a.unsafeSubscribe(subscriber2);
            }

            {
                this.a = this;
                this.b = interfaceC1358280lLD;
            }
        });
    }

    public final Observable<T> retry(long j) {
        if (j >= 0) {
            if (j == 0) {
                return this;
            }
            return C2356311H5m.LIZIZ(this, new C2356541H6j(j));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    public final InterfaceC2356081H4p subscribe(final InterfaceC2355561H2p<? super T> interfaceC2355561H2p) {
        if (interfaceC2355561H2p instanceof Subscriber) {
            return subscribe((Subscriber) interfaceC2355561H2p);
        }
        if (interfaceC2355561H2p != null) {
            return subscribe((Subscriber) new Subscriber<T>(interfaceC2355561H2p) { // from class: X.1H2s
                public final InterfaceC2355561H2p<? super T> a;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    this.a.onCompleted();
                }

                {
                    this.a = interfaceC2355561H2p;
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T t2) {
                    this.a.onNext(t2);
                }
            });
        }
        throw new NullPointerException("observer is null");
    }

    public final Observable<T> switchIfEmpty(final Observable<? extends T> observable) {
        if (observable != null) {
            return unsafeCreate(new OnSubscribe<T>(this, observable) { // from class: X.1H8X
                public final Observable<? extends T> a;
                public final Observable<? extends T> b;

                @Override // rx.Observable.OnSubscribe, X.C1H4I
                public final void call(Object obj) {
                    final Subscriber subscriber = (Subscriber) obj;
                    final C2357211H8y c2357211H8y = new C2357211H8y();
                    final C2356591H6o c2356591H6o = new C2356591H6o();
                    final Observable<? extends T> observable2 = this.b;
                    Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, c2357211H8y, c2356591H6o, observable2) { // from class: X.1H8Y
                        public final Subscriber<? super T> b;
                        public final C2357211H8y c;
                        public final C2356591H6o d;
                        public final Observable<? extends T> e;
                        public volatile boolean g;
                        public boolean a = true;
                        public final AtomicInteger f = new AtomicInteger();

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onCompleted() {
                            if (!this.a) {
                                this.b.onCompleted();
                            } else {
                                if (this.b.isUnsubscribed()) {
                                    return;
                                }
                                this.g = false;
                                LIZ(null);
                            }
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onError(Throwable th) {
                            this.b.onError(th);
                        }

                        @Override // rx.Subscriber
                        public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                            this.d.LIZJ(interfaceC2355971H4e);
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(T t2) {
                            this.a = false;
                            this.b.onNext(t2);
                            this.d.LIZIZ(1L);
                        }

                        public final void LIZ(Observable<? extends T> observable3) {
                            if (this.f.getAndIncrement() == 0) {
                                while (!this.b.isUnsubscribed()) {
                                    if (!this.g) {
                                        if (observable3 == null) {
                                            final Subscriber<? super T> subscriber3 = this.b;
                                            final C2356591H6o c2356591H6o2 = this.d;
                                            Subscriber<T> subscriber4 = new Subscriber<T>(subscriber3, c2356591H6o2) { // from class: X.1H8c
                                                public final C2356591H6o a;
                                                public final Subscriber<? super T> b;

                                                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                                public final void onCompleted() {
                                                    this.b.onCompleted();
                                                }

                                                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                                public final void onError(Throwable th) {
                                                    this.b.onError(th);
                                                }

                                                @Override // rx.Subscriber
                                                public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                                                    this.a.LIZJ(interfaceC2355971H4e);
                                                }

                                                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                                public final void onNext(T t2) {
                                                    this.b.onNext(t2);
                                                    this.a.LIZIZ(1L);
                                                }

                                                {
                                                    this.b = subscriber3;
                                                    this.a = c2356591H6o2;
                                                }
                                            };
                                            this.c.LIZ(subscriber4);
                                            this.g = true;
                                            this.e.unsafeSubscribe(subscriber4);
                                        } else {
                                            this.g = true;
                                            observable3.unsafeSubscribe(this);
                                            observable3 = null;
                                        }
                                    }
                                    if (this.f.decrementAndGet() == 0) {
                                        return;
                                    }
                                }
                            }
                        }

                        {
                            this.b = subscriber;
                            this.c = c2357211H8y;
                            this.d = c2356591H6o;
                            this.e = observable2;
                        }
                    };
                    c2357211H8y.LIZ(subscriber2);
                    subscriber.add(c2357211H8y);
                    subscriber.setProducer(c2356591H6o);
                    subscriber2.LIZ(this.a);
                }

                {
                    this.a = this;
                    this.b = observable;
                }
            });
        }
        throw new NullPointerException("alternate is null");
    }

    public final Observable<T> takeLast(final int i) {
        if (i == 0) {
            return ignoreElements();
        }
        if (i == 1) {
            return unsafeCreate(new OnSubscribe<T>(this) { // from class: X.1H6R
                public final Observable<T> a;

                {
                    this.a = this;
                }

                @Override // rx.Observable.OnSubscribe, X.C1H4I
                public final void call(Object obj) {
                    final Subscriber subscriber = (Subscriber) obj;
                    new C1H6U<T, T>(subscriber) { // from class: X.1H6X
                        public static final Object e = new Object();

                        @Override // X.C1H6U, rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onCompleted() {
                            Object obj2 = this.c;
                            if (obj2 == e) {
                                this.a.onCompleted();
                            } else {
                                LIZ(obj2);
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(T t2) {
                            this.c = t2;
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [R, java.lang.Object] */
                        {
                            this.c = e;
                        }
                    }.LIZIZ(this.a);
                }
            });
        }
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(i) { // from class: X.1H5U
            public final int a;

            {
                if (i >= 0) {
                    this.a = i;
                    return;
                }
                throw new IndexOutOfBoundsException("count cannot be negative");
            }

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                final C1H5T c1h5t = new C1H5T(subscriber, this.a);
                subscriber.add(c1h5t);
                subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H5V
                    @Override // X.InterfaceC2355971H4e
                    public final void request(long j) {
                        C1H5T c1h5t2 = c1h5t;
                        if (j > 0) {
                            C2355771H3k.LJFF(c1h5t2.b, j, c1h5t2.c, c1h5t2.a, c1h5t2);
                        } else {
                            c1h5t2.getClass();
                        }
                    }
                });
                return c1h5t;
            }
        });
    }

    public final <E> Observable<T> takeUntil(final Observable<? extends E> observable) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(observable) { // from class: X.1H3P
            public final Observable<? extends E> a;

            {
                this.a = observable;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.1H35, X.1H4p, java.lang.Object] */
            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                final C1H9I c1h9i = new C1H9I(subscriber, false);
                final ?? r2 = new Subscriber<Object>(c1h9i) { // from class: X.1H35
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        try {
                            c1h9i.onCompleted();
                        } finally {
                            c1h9i.unsubscribe();
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        c1h9i.onNext(obj2);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        try {
                            c1h9i.onError(th);
                        } finally {
                            c1h9i.unsubscribe();
                        }
                    }
                };
                Subscriber<? super Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H34
                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        r2.onCompleted();
                    }

                    @Override // rx.Subscriber
                    public final void onStart() {
                        request(Long.MAX_VALUE);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        onCompleted();
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        r2.onError(th);
                    }
                };
                c1h9i.add(r2);
                c1h9i.add(subscriber2);
                subscriber.add(c1h9i);
                this.a.unsafeSubscribe(subscriber2);
                return r2;
            }
        });
    }

    public final Observable<C550601yX<T>> timeInterval(Scheduler scheduler) {
        return (Observable<C550601yX<T>>) lift(new C1H7L(scheduler));
    }

    public final Observable<C20344014cF<T>> timestamp(Scheduler scheduler) {
        return (Observable<C20344014cF<T>>) lift(new C1H7B(scheduler));
    }

    public final <K> Observable<Map<K, Collection<T>>> toMultimap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ) {
        return unsafeCreate(new C2356341H5p(this, interfaceC2214731BfQ, UtilityFunctions.LIZ()));
    }

    public final Observable<List<T>> toSortedList(InterfaceC1358280lLD<? super T, ? super T, Integer> interfaceC1358280lLD) {
        return (Observable<List<T>>) lift(new C1H3L(interfaceC1358280lLD, 10));
    }

    public static <T> Observable<T> create(OnSubscribe<T> onSubscribe) {
        C2356151H4w c2356151H4w = C2356161H4x.LIZIZ;
        if (c2356151H4w != null) {
            c2356151H4w.call(onSubscribe);
            onSubscribe = onSubscribe;
        }
        return new Observable<>(onSubscribe);
    }

    public static <T> Observable<T> from(Iterable<? extends T> iterable) {
        return unsafeCreate(new OnSubscribeFromIterable(iterable));
    }

    public static <T> Observable<T> merge(Iterable<? extends Observable<? extends T>> iterable) {
        return merge(from(iterable));
    }

    public final <U> Observable<T> debounce(InterfaceC2214731BfQ<? super T, ? extends Observable<U>> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2356411H5w(interfaceC2214731BfQ));
    }

    public final <U> Observable<T> delaySubscription(Observable<U> observable) {
        if (observable != null) {
            return unsafeCreate(new C2356381H5t(this, observable));
        }
        throw null;
    }

    public final Observable<T> observeOn(Scheduler scheduler) {
        return observeOn(scheduler, C1H6A.c);
    }

    public final Observable<T> rebatchRequests(final int i) {
        if (i > 0) {
            return (Observable<T>) lift(new InterfaceC2356021H4j<Object, Object>() { // from class: X.1H5e
                @Override // X.InterfaceC2214731BfQ
                public final Object call(Object obj) {
                    C2356201H5b c2356201H5b = new C2356201H5b(Schedulers.immediate(), (Subscriber) obj, false, i);
                    Subscriber<? super T> subscriber = c2356201H5b.a;
                    subscriber.setProducer(new C2356211H5c(c2356201H5b));
                    subscriber.add(c2356201H5b.b);
                    subscriber.add(c2356201H5b);
                    return c2356201H5b;
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n > 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final Observable<T> repeat(Scheduler scheduler) {
        return unsafeCreate(new C2356311H5m(this, C2356311H5m.f, false, true, scheduler));
    }

    public final Observable<T> repeatWhen(InterfaceC2214731BfQ<? super Observable<? extends Void>, ? extends Observable<?>> interfaceC2214731BfQ) {
        return unsafeCreate(new C2356311H5m(this, InternalObservableUtils.createRepeatDematerializer(interfaceC2214731BfQ), false, true, Schedulers.trampoline()));
    }

    public final C1H7D<T> replay(final int i) {
        if (i == Integer.MAX_VALUE) {
            C1H8G c1h8g = OperatorReplay.d;
            AtomicReference atomicReference = new AtomicReference();
            return new OperatorReplay(new C1H8L(atomicReference, c1h8g), this, atomicReference, c1h8g);
        }
        Func0<InterfaceC2357091H8m<Object>> func0 = new Func0<InterfaceC2357091H8m<Object>>() { // from class: X.1H7m
            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return new OperatorReplay.SizeBoundReplayBuffer(i);
            }
        };
        AtomicReference atomicReference2 = new AtomicReference();
        return new OperatorReplay(new C1H8L(atomicReference2, func0), this, atomicReference2, func0);
    }

    public final <U> Observable<T> sample(Observable<U> observable) {
        return (Observable<T>) lift(new C1H5M(observable));
    }

    public final Observable<T> skip(int i) {
        return (Observable<T>) lift(new C1H6K(i));
    }

    public final Observable<T> skipLast(int i) {
        return (Observable<T>) lift(new C1H76(i));
    }

    public final Observable<T> startWith(Iterable<T> iterable) {
        return concat(from(iterable), this);
    }

    public final InterfaceC2356081H4p subscribe(C1H4I<? super T> c1h4i) {
        if (c1h4i != null) {
            return subscribe((Subscriber) new C1H4J(c1h4i, InternalObservableUtils.ERROR_NOT_IMPLEMENTED, C2356861H7p.LIZ));
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Observable<T> take(int i) {
        return (Observable<T>) lift(new C1H96(i));
    }

    public final InterfaceC2355911H3y<T> test(long j) {
        C2355601H2t c2355601H2t = new C2355601H2t(j);
        C2355921H3z c2355921H3z = new C2355921H3z(c2355601H2t);
        c2355921H3z.add(c2355601H2t);
        subscribe((InterfaceC2355561H2p) c2355921H3z);
        return c2355921H3z;
    }

    public final Observable<List<T>> toSortedList(int i) {
        return (Observable<List<T>>) lift(new C1H3L(i));
    }

    public static <T> Observable<T> from(Future<? extends T> future) {
        return unsafeCreate(new C1H4S(future));
    }

    public static <T> Observable<T> merge(Observable<? extends T>[] observableArr) {
        return merge(from(observableArr));
    }

    public final <U> Observable<T> delay(InterfaceC2214731BfQ<? super T, ? extends Observable<U>> interfaceC2214731BfQ) {
        return (Observable<T>) lift(new C2356331H5o(interfaceC2214731BfQ));
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ) {
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this), interfaceC2214731BfQ);
    }

    public final Observable<T> startWith(T t2) {
        return concat(just(t2), this);
    }

    public final Observable<List<T>> takeLastBuffer(int i) {
        return takeLast(i).toList();
    }

    public final InterfaceC2356081H4p unsafeSubscribe(Subscriber<? super T> subscriber) {
        try {
            subscriber.onStart();
            OnSubscribe<T> onSubscribe = this.onSubscribe;
            C2356171H4y c2356171H4y = C2356161H4x.LJ;
            if (c2356171H4y != null) {
                c2356171H4y.call(this, onSubscribe);
                onSubscribe = onSubscribe;
            }
            onSubscribe.call(subscriber);
            C2356181H4z c2356181H4z = C2356161H4x.LJIIIIZZ;
            if (c2356181H4z != null) {
                c2356181H4z.call(subscriber);
                return subscriber;
            }
            return subscriber;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            try {
                C2356161H4x.LIZIZ(th);
                subscriber.onError(th);
                return C2357671HAs.LIZ;
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error occurred attempting to subscribe [");
                sb.append(th.getMessage());
                sb.append("] and then again while trying to pass to onError.");
                OnErrorFailedException onErrorFailedException = new OnErrorFailedException(StringBuilderCache.release(sb), th2);
                C2356161H4x.LIZIZ(onErrorFailedException);
                throw onErrorFailedException;
            }
        }
    }

    public static <T> Observable<T> from(T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return empty();
        }
        if (length == 1) {
            return just(tArr[0]);
        }
        return unsafeCreate(new OnSubscribeFromArray(tArr));
    }

    public static <T> Observable<T> concat(Iterable<? extends Observable<? extends T>> iterable) {
        return concat(from(iterable));
    }

    public static <T> Observable<T> concatDelayError(Iterable<? extends Observable<? extends T>> iterable) {
        return concatDelayError(from(iterable));
    }

    public final <TClosing> Observable<List<T>> buffer(Func0<? extends Observable<? extends TClosing>> func0) {
        return (Observable<List<T>>) lift(new C1H3X(func0));
    }

    public final C1H7D<T> replay(Scheduler scheduler) {
        C1H7D<T> c1h7dReplay = replay();
        return new C1H7C(new C1H3U(c1h7dReplay.observeOn(scheduler)), c1h7dReplay);
    }

    public final <U> Observable<Observable<T>> window(Observable<U> observable) {
        return (Observable<Observable<T>>) lift(new C1H8R(observable));
    }

    public static <T> Observable<T> mergeDelayError(Iterable<? extends Observable<? extends T>> iterable) {
        return mergeDelayError(from(iterable));
    }

    public final <TClosing> Observable<Observable<T>> window(Func0<? extends Observable<? extends TClosing>> func0) {
        return (Observable<Observable<T>>) lift(new C1H8N(func0));
    }

    public static <T> Observable<Boolean> sequenceEqual(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return sequenceEqual(observable, observable2, InternalObservableUtils.OBJECT_EQUALS);
    }

    public final Observable<T> flatMapCompletable(InterfaceC2214731BfQ<? super T, ? extends C1H53> interfaceC2214731BfQ, boolean z) {
        return flatMapCompletable(interfaceC2214731BfQ, z, UserPublishActiveness.INVALID_VALUE);
    }

    public final <R> Observable<R> flatMapSingle(InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> interfaceC2214731BfQ, boolean z) {
        return flatMapSingle(interfaceC2214731BfQ, z, UserPublishActiveness.INVALID_VALUE);
    }

    public final void forEach(C1H4I<? super T> c1h4i, C1H4I<Throwable> c1h4i2) {
        subscribe(c1h4i, c1h4i2);
    }

    public final Observable<T> observeOn(Scheduler scheduler, boolean z) {
        return observeOn(scheduler, z, C1H6A.c);
    }

    public final Observable<T> repeat(long j, Scheduler scheduler) {
        return C2356311H5m.LIZ(this, j, scheduler);
    }

    public final Observable<T> throttleLast(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit);
    }

    public final Observable<T> throttleWithTimeout(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit);
    }

    public final <T2, R> Observable<R> zipWith(Observable<? extends T2> observable, InterfaceC1358280lLD<? super T, ? super T2, ? extends R> interfaceC1358280lLD) {
        return zip(this, observable, interfaceC1358280lLD);
    }

    public static <T, R> Observable<R> combineLatest(Iterable<? extends Observable<? extends T>> iterable, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        return unsafeCreate(new OnSubscribeCombineLatest(iterable, interfaceC2271421Dof));
    }

    public static <T, R> Observable<R> combineLatestDelayError(Iterable<? extends Observable<? extends T>> iterable, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        return unsafeCreate(new OnSubscribeCombineLatest(iterable, interfaceC2271421Dof, C1H6A.c, true));
    }

    public static <T> Observable<T> from(Future<? extends T> future, Scheduler scheduler) {
        return unsafeCreate(new C1H4S(future)).subscribeOn(scheduler);
    }

    public static <T> Observable<T> just(T t2, T t3) {
        return from(new Object[]{t2, t3});
    }

    public static <T> Observable<T> merge(Observable<? extends T>[] observableArr, int i) {
        return merge(from(observableArr), i);
    }

    public static Observable<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.computation());
    }

    public static <R> Observable<R> zip(Observable<?>[] observableArr, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        return just(observableArr).lift(new OperatorZip((InterfaceC2271421Dof) interfaceC2271421Dof));
    }

    public final <R> Observable<R> collect(final Func0<R> func0, final InterfaceC2347871Gog<R, ? super T> interfaceC2347871Gog) {
        return unsafeCreate(new OnSubscribe<R>(this, func0, interfaceC2347871Gog) { // from class: X.1H5r
            public final Observable<T> a;
            public final Func0<R> b;
            public final InterfaceC2347871Gog<R, ? super T> c;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) throws Throwable {
                final Subscriber subscriber = (Subscriber) obj;
                try {
                    final R rCall = this.b.call();
                    final InterfaceC2347871Gog<R, ? super T> interfaceC2347871Gog2 = this.c;
                    new C1H6W<T, R>(subscriber, rCall, interfaceC2347871Gog2) { // from class: X.1H64
                        public final InterfaceC2347871Gog<R, ? super T> f;

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(T t2) throws Throwable {
                            if (this.e) {
                                return;
                            }
                            try {
                                this.f.getClass();
                            } catch (Throwable th) {
                                Exceptions.throwIfFatal(th);
                                unsubscribe();
                                onError(th);
                            }
                        }

                        {
                            this.c = rCall;
                            this.b = true;
                            this.f = interfaceC2347871Gog2;
                        }
                    }.LIZIZ(this.a);
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    subscriber.onError(th);
                }
            }

            {
                this.a = this;
                this.b = func0;
                this.c = interfaceC2347871Gog;
            }
        });
    }

    public final Observable<T> debounce(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit, Schedulers.computation());
    }

    public final <U, V> Observable<T> delay(Func0<? extends Observable<U>> func0, InterfaceC2214731BfQ<? super T, ? extends Observable<V>> interfaceC2214731BfQ) {
        return (Observable<T>) delaySubscription(func0).lift(new C2356331H5o(interfaceC2214731BfQ));
    }

    public final Observable<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> elementAtOrDefault(int i, T t2) {
        return (Observable<T>) lift(new OperatorElementAt(i, t2, true));
    }

    public final Observable<T> firstOrDefault(T t2, InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return takeFirst(interfaceC2214731BfQ).singleOrDefault(t2);
    }

    public final <K, R> Observable<C2356111H4s<K, R>> groupBy(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ2) {
        return lift(new OperatorGroupBy(interfaceC2214731BfQ, interfaceC2214731BfQ2, C1H6A.c, null));
    }

    public final Observable<T> lastOrDefault(T t2, InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return filter(interfaceC2214731BfQ).takeLast(1).singleOrDefault(t2);
    }

    public final Observable<T> observeOn(Scheduler scheduler, int i) {
        return observeOn(scheduler, false, i);
    }

    public final <R> Observable<R> reduce(final R r, final InterfaceC1358280lLD<R, ? super T, R> interfaceC1358280lLD) {
        return unsafeCreate(new OnSubscribe<R>(this, r, interfaceC1358280lLD) { // from class: X.1H6S
            public final Observable<T> a;
            public final R b;
            public final InterfaceC1358280lLD<R, ? super T, R> c;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                final Subscriber subscriber = (Subscriber) obj;
                final R r2 = this.b;
                final InterfaceC1358280lLD<R, ? super T, R> interfaceC1358280lLD2 = this.c;
                new C1H6U<T, R>(subscriber, r2, interfaceC1358280lLD2) { // from class: X.1H6T
                    public final InterfaceC1358280lLD<R, ? super T, R> e;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(T t2) throws Throwable {
                        try {
                            this.c = this.e.call(this.c, t2);
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            unsubscribe();
                            this.a.onError(th);
                        }
                    }

                    {
                        this.c = r2;
                        this.b = true;
                        this.e = interfaceC1358280lLD2;
                    }
                }.LIZIZ(this.a);
            }

            {
                this.a = this;
                this.b = r;
                this.c = interfaceC1358280lLD;
            }
        });
    }

    public final C1H7D<T> replay(long j, TimeUnit timeUnit) {
        return replay(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> sample(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> skip(long j, TimeUnit timeUnit) {
        return skip(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> skipLast(long j, TimeUnit timeUnit) {
        return skipLast(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> take(long j, TimeUnit timeUnit) {
        return take(j, timeUnit, Schedulers.computation());
    }

    public final Observable<T> takeLast(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit, Schedulers.computation());
    }

    public final Observable<List<T>> takeLastBuffer(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit).toList();
    }

    public final Observable<T> throttleFirst(long j, TimeUnit timeUnit) {
        return throttleFirst(j, timeUnit, Schedulers.computation());
    }

    public final <U, V> Observable<T> timeout(Func0<? extends Observable<U>> func0, InterfaceC2214731BfQ<? super T, ? extends Observable<V>> interfaceC2214731BfQ) {
        return timeout(func0, interfaceC2214731BfQ, (Observable) null);
    }

    public final <K, V> Observable<Map<K, Collection<V>>> toMultimap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2) {
        return unsafeCreate(new C2356341H5p(this, interfaceC2214731BfQ, interfaceC2214731BfQ2));
    }

    public final <R> Observable<R> withLatestFrom(Iterable<Observable<?>> iterable, InterfaceC2271421Dof<R> interfaceC2271421Dof) {
        return unsafeCreate(new C1H6Q(this, null, iterable, interfaceC2271421Dof));
    }

    public final <T2, R> Observable<R> zipWith(Iterable<? extends T2> iterable, InterfaceC1358280lLD<? super T, ? super T2, ? extends R> interfaceC1358280lLD) {
        return lift(new C2355681H3b(iterable, interfaceC1358280lLD));
    }

    public static <T, R> Observable<R> combineLatest(List<? extends Observable<? extends T>> list, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        return unsafeCreate(new OnSubscribeCombineLatest(list, interfaceC2271421Dof));
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return concat(just(observable, observable2));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return concatDelayError(just(observable, observable2));
    }

    public static <T> Observable<T> create(C1H4I<Object> c1h4i, Emitter$BackpressureMode emitter$BackpressureMode) {
        return unsafeCreate(new OnSubscribeCreate(c1h4i, emitter$BackpressureMode));
    }

    public static <T> Observable<T> merge(Iterable<? extends Observable<? extends T>> iterable, int i) {
        return merge(from(iterable), i);
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return mergeDelayError(just(observable, observable2));
    }

    public static <R> Observable<R> zip(Observable<? extends Observable<?>> observable, InterfaceC2271421Dof<? extends R> interfaceC2271421Dof) {
        return observable.toList().map(InternalObservableUtils.TO_ARRAY).lift(new OperatorZip((InterfaceC2271421Dof) interfaceC2271421Dof));
    }

    public final Observable<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.computation());
    }

    public final <U, R> Observable<R> flatMapIterable(InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends U>> interfaceC2214731BfQ, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD) {
        return flatMap(new C1H7G(interfaceC2214731BfQ), interfaceC1358280lLD);
    }

    public final Observable<T> onBackpressureBuffer(long j, C1H48 c1h48) {
        return (Observable<T>) lift(new C2356881H7r(j, c1h48, C2356911H7u.LIZ));
    }

    public final Observable<T> repeatWhen(InterfaceC2214731BfQ<? super Observable<? extends Void>, ? extends Observable<?>> interfaceC2214731BfQ, Scheduler scheduler) {
        return unsafeCreate(new C2356311H5m(this, InternalObservableUtils.createRepeatDematerializer(interfaceC2214731BfQ), false, true, scheduler));
    }

    public final Observable<T> retryWhen(InterfaceC2214731BfQ<? super Observable<? extends Throwable>, ? extends Observable<?>> interfaceC2214731BfQ, Scheduler scheduler) {
        return unsafeCreate(new C2356311H5m(this, InternalObservableUtils.createRetryDematerializer(interfaceC2214731BfQ), true, false, scheduler));
    }

    public final <R> Observable<R> scan(R r, InterfaceC1358280lLD<R, ? super T, R> interfaceC1358280lLD) {
        return lift(new C1H7W(r, interfaceC1358280lLD));
    }

    public final Observable<T> singleOrDefault(T t2, InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        return filter(interfaceC2214731BfQ).singleOrDefault(t2);
    }

    public final Observable<T> subscribeOn(final Scheduler scheduler, final boolean z) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).LIZIZ(scheduler);
        }
        return unsafeCreate(new OnSubscribe<T>(this, scheduler, z) { // from class: X.1H5B
            public final Scheduler a;
            public final Observable<T> b;
            public final boolean c;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                C1HAL c1halCreateWorker = this.a.createWorker();
                C1H5C c1h5c = new C1H5C(subscriber, this.c, c1halCreateWorker, this.b);
                subscriber.add(c1h5c);
                subscriber.add(c1halCreateWorker);
                c1halCreateWorker.LIZIZ(c1h5c);
            }

            {
                this.a = scheduler;
                this.b = this;
                this.c = z;
            }
        });
    }

    public final <V> Observable<T> timeout(InterfaceC2214731BfQ<? super T, ? extends Observable<V>> interfaceC2214731BfQ, Observable<? extends T> observable) {
        return timeout((Func0) null, interfaceC2214731BfQ, observable);
    }

    public final <R> Observable<R> withLatestFrom(Observable<?>[] observableArr, InterfaceC2271421Dof<R> interfaceC2271421Dof) {
        return unsafeCreate(new C1H6Q(this, observableArr, null, interfaceC2271421Dof));
    }

    public static <T> Observable<T> concatEager(Iterable<? extends Observable<? extends T>> iterable, int i) {
        return from(iterable).concatMapEager(UtilityFunctions.LIZ(), i);
    }

    public static Observable<Long> interval(long j, TimeUnit timeUnit) {
        return interval(j, j, timeUnit, Schedulers.computation());
    }

    public static Observable<Integer> range(int i, int i2) {
        if (i2 >= 0) {
            if (i2 == 0) {
                return empty();
            }
            if (i <= (UserPublishActiveness.INVALID_VALUE - i2) + 1) {
                if (i2 == 1) {
                    return just(Integer.valueOf(i));
                }
                return unsafeCreate(new OnSubscribeRange(i, (i2 - 1) + i));
            }
            throw new IllegalArgumentException("start + count can not exceed Integer.MAX_VALUE");
        }
        throw new IllegalArgumentException("Count can not be negative");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, int i) {
        if (getClass() == ScalarSynchronousObservable.class) {
            return ((ScalarSynchronousObservable) this).LIZ(interfaceC2214731BfQ);
        }
        return merge(map(interfaceC2214731BfQ), i);
    }

    public final <R> Observable<R> flatMapIterable(InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ, int i) {
        if (this instanceof ScalarSynchronousObservable) {
            return unsafeCreate(new C2355701H3d(((ScalarSynchronousObservable) this).a, interfaceC2214731BfQ));
        }
        return unsafeCreate(new C2355711H3e(this, interfaceC2214731BfQ, i));
    }

    public final <K, V> Observable<Map<K, V>> toMap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2) {
        return unsafeCreate(new C2356351H5q(this, interfaceC2214731BfQ, interfaceC2214731BfQ2, null));
    }

    public final <U, R> Observable<R> withLatestFrom(Observable<? extends U> observable, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD) {
        return lift(new C1H5G(observable, interfaceC1358280lLD));
    }

    public static <T> Observable<T> concatEager(Observable<? extends Observable<? extends T>> observable, int i) {
        return (Observable<T>) observable.concatMapEager(UtilityFunctions.LIZ(), i);
    }

    public static <T> Observable<T> mergeDelayError(Iterable<? extends Observable<? extends T>> iterable, int i) {
        return mergeDelayError(from(iterable), i);
    }

    public static <T> InterfaceC2356081H4p subscribe(final Subscriber<? super T> subscriber, Observable<T> observable) throws Throwable {
        if (subscriber != null) {
            if (observable.onSubscribe != null) {
                subscriber.onStart();
                if (!(subscriber instanceof C2355541H2n)) {
                    subscriber = new Subscriber<T>(subscriber) { // from class: X.1H2n
                        public final Subscriber<? super T> a;
                        public boolean b;

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onCompleted() {
                            UnsubscribeFailedException unsubscribeFailedException;
                            if (!this.b) {
                                this.b = true;
                                try {
                                    this.a.onCompleted();
                                    try {
                                        unsubscribe();
                                    } finally {
                                    }
                                } catch (Throwable th) {
                                    try {
                                        Exceptions.throwIfFatal(th);
                                        C2356161H4x.LIZ(th);
                                        throw new OnCompletedFailedException(th.getMessage(), th);
                                    } catch (Throwable th2) {
                                        try {
                                            unsubscribe();
                                            throw th2;
                                        } finally {
                                        }
                                    }
                                }
                            }
                        }

                        {
                            super(subscriber);
                            this.a = subscriber;
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onNext(T t2) {
                            try {
                                if (!this.b) {
                                    this.a.onNext(t2);
                                }
                            } catch (Throwable th) {
                                Exceptions.throwOrReport(th, this);
                            }
                        }

                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                        public final void onError(Throwable th) throws Throwable {
                            Exceptions.throwIfFatal(th);
                            if (!this.b) {
                                this.b = true;
                                C1H51.LJFF.LIZIZ().getClass();
                                try {
                                    this.a.onError(th);
                                    try {
                                        unsubscribe();
                                    } catch (Throwable th2) {
                                        C2356161H4x.LIZ(th2);
                                        throw new OnErrorFailedException(th2);
                                    }
                                } catch (OnErrorNotImplementedException e) {
                                    try {
                                        unsubscribe();
                                        throw e;
                                    } catch (Throwable th3) {
                                        C2356161H4x.LIZ(th3);
                                        throw new OnErrorNotImplementedException("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th, th3)));
                                    }
                                } catch (Throwable th4) {
                                    C2356161H4x.LIZ(th4);
                                    try {
                                        unsubscribe();
                                        throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th, th4)));
                                    } catch (Throwable th5) {
                                        C2356161H4x.LIZ(th5);
                                        throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th, th4, th5)));
                                    }
                                }
                            }
                        }
                    };
                }
                try {
                    OnSubscribe<T> onSubscribe = observable.onSubscribe;
                    C2356171H4y c2356171H4y = C2356161H4x.LJ;
                    if (c2356171H4y != null) {
                        c2356171H4y.call(observable, onSubscribe);
                        onSubscribe = onSubscribe;
                    }
                    onSubscribe.call(subscriber);
                    C2356181H4z c2356181H4z = C2356161H4x.LJIIIIZZ;
                    if (c2356181H4z != null) {
                        c2356181H4z.call(subscriber);
                        return subscriber;
                    }
                    return subscriber;
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    if (subscriber.isUnsubscribed()) {
                        C2356161H4x.LIZIZ(th);
                        C2356161H4x.LIZ(th);
                    } else {
                        try {
                            C2356161H4x.LIZIZ(th);
                            subscriber.onError(th);
                        } catch (Throwable th2) {
                            Exceptions.throwIfFatal(th2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Error occurred attempting to subscribe [");
                            sb.append(th.getMessage());
                            sb.append("] and then again while trying to pass to onError.");
                            OnErrorFailedException onErrorFailedException = new OnErrorFailedException(StringBuilderCache.release(sb), th2);
                            C2356161H4x.LIZIZ(onErrorFailedException);
                            throw onErrorFailedException;
                        }
                    }
                    return C2357671HAs.LIZ;
                }
            }
            throw new IllegalStateException("onSubscribe function can not be null.");
        }
        throw new IllegalArgumentException("subscriber can not be null");
    }

    public final <R> Observable<R> concatMapEager(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, int i) {
        if (i >= 1) {
            return lift(new OperatorEagerConcatMap(interfaceC2214731BfQ, i, UserPublishActiveness.INVALID_VALUE));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("capacityHint > 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final Observable<List<T>> toSortedList(InterfaceC1358280lLD<? super T, ? super T, Integer> interfaceC1358280lLD, int i) {
        return (Observable<List<T>>) lift(new C1H3L(interfaceC1358280lLD, i));
    }

    public final <U, R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> interfaceC2214731BfQ, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD) {
        return merge(lift(new C1H5K(interfaceC2214731BfQ, interfaceC1358280lLD)));
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, int i) {
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this, i), interfaceC2214731BfQ);
    }

    public final Observable<T> startWith(T t2, T t3) {
        return concat(just(t2, t3), this);
    }

    public final InterfaceC2356081H4p subscribe(C1H4I<? super T> c1h4i, C1H4I<Throwable> c1h4i2) {
        if (c1h4i != null) {
            if (c1h4i2 != null) {
                return subscribe((Subscriber) new C1H4J(c1h4i, c1h4i2, C2356861H7p.LIZ));
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Observable<T> timeout(long j, TimeUnit timeUnit) {
        return timeout(j, timeUnit, null, Schedulers.computation());
    }

    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit) {
        return window(j, j, timeUnit, Schedulers.computation());
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return concatEager(Arrays.asList(observable, observable2));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2) {
        return merge(new Observable[]{observable, observable2});
    }

    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit) {
        return buffer(j, timeUnit, UserPublishActiveness.INVALID_VALUE, Schedulers.computation());
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, Scheduler scheduler) {
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this), InternalObservableUtils.createReplaySelectorAndObserveOn(interfaceC2214731BfQ, scheduler));
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public final <B> Observable<List<T>> buffer(Observable<B> observable, int i) {
        return (Observable<List<T>>) lift(new C1H3X(observable, i));
    }

    public final C1H7D<T> replay(int i, Scheduler scheduler) {
        C1H7D<T> c1h7dReplay = replay(i);
        return new C1H7C(new C1H3U(c1h7dReplay.observeOn(scheduler)), c1h7dReplay);
    }

    public static Observable<Long> interval(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return interval(j, j, timeUnit, scheduler);
    }

    public static <T, Resource> Observable<T> using(Func0<Resource> func0, InterfaceC2214731BfQ<? super Resource, ? extends Observable<? extends T>> interfaceC2214731BfQ, C1H4I<? super Resource> c1h4i) {
        return using(func0, interfaceC2214731BfQ, c1h4i, false);
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        return concat(just(observable, observable2, observable3));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        return concatDelayError(just(observable, observable2, observable3));
    }

    private <R> Observable<R> mapNotification(final InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ, final InterfaceC2214731BfQ<? super Throwable, ? extends R> interfaceC2214731BfQ2, final Func0<? extends R> func0) {
        return lift(new InterfaceC2356021H4j<R, T>(interfaceC2214731BfQ, interfaceC2214731BfQ2, func0) { // from class: X.1H5k
            public final InterfaceC2214731BfQ<? super T, ? extends R> a;
            public final InterfaceC2214731BfQ<? super Throwable, ? extends R> b;
            public final Func0<? extends R> c;

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                final C1H67 c1h67 = new C1H67(subscriber, this.a, this.b, this.c);
                subscriber.add(c1h67);
                subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H68
                    @Override // X.InterfaceC2355971H4e
                    public final void request(long j) {
                        C1H67 c1h672 = c1h67;
                        c1h672.getClass();
                        if (j >= 0) {
                            if (j == 0) {
                                return;
                            }
                            while (true) {
                                long j2 = c1h672.e.get();
                                if ((j2 & Long.MIN_VALUE) != 0) {
                                    long j3 = Long.MAX_VALUE & j2;
                                    if (c1h672.e.compareAndSet(j2, Long.MIN_VALUE | C2355771H3k.LIZ(j3, j))) {
                                        if (j3 != 0) {
                                            return;
                                        }
                                        if (!c1h672.a.isUnsubscribed()) {
                                            c1h672.a.onNext(c1h672.i);
                                        }
                                        if (c1h672.a.isUnsubscribed()) {
                                            return;
                                        }
                                        c1h672.a.onCompleted();
                                        return;
                                    }
                                } else {
                                    if (c1h672.e.compareAndSet(j2, C2355771H3k.LIZ(j2, j))) {
                                        AtomicReference<InterfaceC2355971H4e> atomicReference = c1h672.g;
                                        InterfaceC2355971H4e interfaceC2355971H4e = atomicReference.get();
                                        if (interfaceC2355971H4e != null) {
                                            interfaceC2355971H4e.request(j);
                                            return;
                                        }
                                        C2355771H3k.LIZIZ(c1h672.f, j);
                                        InterfaceC2355971H4e interfaceC2355971H4e2 = atomicReference.get();
                                        if (interfaceC2355971H4e2 == null) {
                                            return;
                                        }
                                        long andSet = c1h672.f.getAndSet(0L);
                                        if (andSet == 0) {
                                            return;
                                        }
                                        interfaceC2355971H4e2.request(andSet);
                                        return;
                                    }
                                }
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("n >= 0 required but it was ");
                            sb.append(j);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    }
                });
                return c1h67;
            }

            {
                this.a = interfaceC2214731BfQ;
                this.b = interfaceC2214731BfQ2;
                this.c = func0;
            }
        });
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        return mergeDelayError(just(observable, observable2, observable3));
    }

    public static Observable<Integer> range(int i, int i2, Scheduler scheduler) {
        return range(i, i2).subscribeOn(scheduler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super Throwable, ? extends Observable<? extends R>> interfaceC2214731BfQ2, Func0<? extends Observable<? extends R>> func0) {
        return merge(mapNotification(interfaceC2214731BfQ, interfaceC2214731BfQ2, func0));
    }

    public final Observable<T> flatMapCompletable(InterfaceC2214731BfQ<? super T, ? extends C1H53> interfaceC2214731BfQ, boolean z, int i) {
        return unsafeCreate(new OnSubscribeFlatMapCompletable(this, interfaceC2214731BfQ, z, i));
    }

    public final <U, R> Observable<R> flatMapIterable(InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends U>> interfaceC2214731BfQ, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD, int i) {
        return flatMap(new C1H7G(interfaceC2214731BfQ), interfaceC1358280lLD, i);
    }

    public final <R> Observable<R> flatMapSingle(InterfaceC2214731BfQ<? super T, ? extends C2356011H4i<? extends R>> interfaceC2214731BfQ, boolean z, int i) {
        return unsafeCreate(new OnSubscribeFlatMapSingle(this, interfaceC2214731BfQ, z, i));
    }

    public final void forEach(C1H4I<? super T> c1h4i, C1H4I<Throwable> c1h4i2, C1H48 c1h48) {
        subscribe(c1h4i, c1h4i2, c1h48);
    }

    public final Observable<T> throttleLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return sample(j, timeUnit, scheduler);
    }

    public final Observable<T> throttleWithTimeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return debounce(j, timeUnit, scheduler);
    }

    public static <T> Observable<T> from(Future<? extends T> future, long j, TimeUnit timeUnit) {
        return unsafeCreate(new C1H4S(future, j, timeUnit));
    }

    public static Observable<Long> interval(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, Schedulers.computation());
    }

    public static Observable<Long> timer(final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return unsafeCreate(new OnSubscribe<Long>(j, timeUnit, scheduler) { // from class: X.1H45
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                final Subscriber subscriber = (Subscriber) obj;
                C1HAL c1halCreateWorker = this.c.createWorker();
                subscriber.add(c1halCreateWorker);
                c1halCreateWorker.LIZJ(new C1H48() { // from class: X.1H42
                    @Override // X.C1H48
                    public final void call() {
                        try {
                            subscriber.onNext(0L);
                            subscriber.onCompleted();
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, subscriber);
                        }
                    }
                }, this.a, this.b);
            }

            {
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
            }
        });
    }

    public final Observable<T> debounce(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H9A(j, timeUnit, scheduler));
    }

    public final Observable<T> observeOn(final Scheduler scheduler, final boolean z, final int i) {
        if (this instanceof ScalarSynchronousObservable) {
            return ((ScalarSynchronousObservable) this).LIZIZ(scheduler);
        }
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(scheduler, z, i) { // from class: X.1H5d
            public final Scheduler a;
            public final boolean b;
            public final int c;

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                Scheduler scheduler2 = this.a;
                if (!(scheduler2 instanceof C2357231H9a) && !(scheduler2 instanceof C1HAW)) {
                    C2356201H5b c2356201H5b = new C2356201H5b(scheduler2, subscriber, this.b, this.c);
                    Subscriber<? super T> subscriber2 = c2356201H5b.a;
                    subscriber2.setProducer(new C2356211H5c(c2356201H5b));
                    subscriber2.add(c2356201H5b.b);
                    subscriber2.add(c2356201H5b);
                    return c2356201H5b;
                }
                return subscriber;
            }

            {
                this.a = scheduler;
                this.b = z;
                this.c = i <= 0 ? C1H6A.c : i;
            }
        });
    }

    public final Observable<T> sample(final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(j, timeUnit, scheduler) { // from class: X.1H4C
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                C1H9I c1h9i = new C1H9I(subscriber, true);
                C1HAL c1halCreateWorker = this.c.createWorker();
                subscriber.add(c1halCreateWorker);
                C1H4D c1h4d = new C1H4D(c1h9i);
                subscriber.add(c1h4d);
                long j2 = this.a;
                c1halCreateWorker.LIZLLL(c1h4d, j2, j2, this.b);
                return c1h4d;
            }

            {
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
            }
        });
    }

    public final Observable<T> skip(final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return unsafeCreate(new OnSubscribe<T>(j, timeUnit, this, scheduler) { // from class: X.1H43
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;
            public final Observable<T> d;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                C1HAL c1halCreateWorker = this.c.createWorker();
                C1H41 c1h41 = new C1H41(subscriber);
                c1h41.add(c1halCreateWorker);
                subscriber.add(c1h41);
                c1halCreateWorker.LIZJ(c1h41, this.a, this.b);
                this.d.unsafeSubscribe(c1h41);
            }

            {
                this.d = this;
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
            }
        });
    }

    public final Observable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H79(j, timeUnit, scheduler));
    }

    public final Observable<T> take(final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        return (Observable<T>) lift(new InterfaceC2356021H4j<T, T>(j, timeUnit, scheduler) { // from class: X.1H44
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;

            @Override // X.InterfaceC2214731BfQ
            public final Object call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                C1HAL c1halCreateWorker = this.c.createWorker();
                subscriber.add(c1halCreateWorker);
                C1H40 c1h40 = new C1H40(new C1H9I(subscriber, true));
                c1halCreateWorker.LIZJ(c1h40, this.a, this.b);
                return c1h40;
            }

            {
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
            }
        });
    }

    public final Observable<List<T>> takeLastBuffer(int i, long j, TimeUnit timeUnit) {
        return takeLast(i, j, timeUnit).toList();
    }

    public final Observable<T> throttleFirst(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H99(j, timeUnit, scheduler));
    }

    public final <K, V> Observable<Map<K, V>> toMap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2, Func0<? extends Map<K, V>> func0) {
        return unsafeCreate(new C2356351H5q(this, interfaceC2214731BfQ, interfaceC2214731BfQ2, func0));
    }

    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit) {
        return window(j, j2, timeUnit, UserPublishActiveness.INVALID_VALUE, Schedulers.computation());
    }

    public static <T1, T2, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, InterfaceC1358280lLD<? super T1, ? super T2, ? extends R> interfaceC1358280lLD) {
        return combineLatest(Arrays.asList(observable, observable2), (InterfaceC2271421Dof) new C2356611H6q(interfaceC1358280lLD));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4) {
        return from(new Object[]{t2, t3, t4});
    }

    public static <T> Observable<Boolean> sequenceEqual(Observable<? extends T> observable, Observable<? extends T> observable2, final InterfaceC1358280lLD<? super T, ? super T, Boolean> interfaceC1358280lLD) {
        Object obj = C1H8B.LIZ;
        return zip(concat(observable, just(obj)), concat(observable2, just(obj)), new InterfaceC1358280lLD<Object, Object, Boolean>() { // from class: X.1H7K
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.InterfaceC1358280lLD
            public final Boolean call(Object obj2, Object obj3) {
                boolean z;
                Object obj4 = C1H8B.LIZ;
                boolean z2 = true;
                if (obj2 == obj4) {
                    z = true;
                } else {
                    z = false;
                }
                if (obj3 != obj4) {
                    z2 = false;
                }
                if (z) {
                    if (z2) {
                        return Boolean.TRUE;
                    }
                } else if (!z2) {
                    return interfaceC1358280lLD.call(obj2, obj3);
                }
                return Boolean.FALSE;
            }
        }).all(UtilityFunctions.LIZ());
    }

    public static Observable<Long> timer(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, Schedulers.computation());
    }

    public static <T1, T2, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, InterfaceC1358280lLD<? super T1, ? super T2, ? extends R> interfaceC1358280lLD) {
        return just(new Observable[]{observable, observable2}).lift(new OperatorZip((InterfaceC1358280lLD) interfaceC1358280lLD));
    }

    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, int i) {
        return (Observable<List<T>>) lift(new C1HA9(j, j, timeUnit, i, Schedulers.computation()));
    }

    public final <R> Observable<R> concatMapEager(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, int i, int i2) {
        if (i >= 1) {
            if (i2 >= 1) {
                return lift(new OperatorEagerConcatMap(interfaceC2214731BfQ, i, i2));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maxConcurrent > 0 required but it was ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("capacityHint > 0 required but it was ");
        sb2.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public final Observable<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H9C(j, timeUnit, scheduler));
    }

    public final <K, R> Observable<C2356111H4s<K, R>> groupBy(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ2, InterfaceC2214731BfQ<C1H4I<K>, Map<K, Object>> interfaceC2214731BfQ3) {
        if (interfaceC2214731BfQ3 != null) {
            return lift(new OperatorGroupBy(interfaceC2214731BfQ, interfaceC2214731BfQ2, C1H6A.c, interfaceC2214731BfQ3));
        }
        throw new NullPointerException("evictingMapFactory cannot be null");
    }

    public final Observable<T> onBackpressureBuffer(long j, C1H48 c1h48, C1H86 c1h86) {
        return (Observable<T>) lift(new C2356881H7r(j, c1h48, c1h86));
    }

    public final Observable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H5S(j, timeUnit, scheduler));
    }

    public final Observable<List<T>> takeLastBuffer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(j, timeUnit, scheduler).toList();
    }

    public final Observable<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout(j, timeUnit, null, scheduler);
    }

    public final <K, V> Observable<Map<K, Collection<V>>> toMultimap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2, Func0<? extends Map<K, Collection<V>>> func0) {
        return unsafeCreate(new C2356341H5p(this, interfaceC2214731BfQ, interfaceC2214731BfQ2, func0, C2356511H6g.a));
    }

    public final Observable<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return unsafeCreate(new C2356431H5y(j, timeUnit, this, scheduler));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        return merge(new Observable[]{observable, observable2, observable3});
    }

    public final Observable<List<T>> buffer(long j, long j2, TimeUnit timeUnit) {
        return buffer(j, j2, timeUnit, Schedulers.computation());
    }

    public final Observable<T> takeLast(int i, long j, TimeUnit timeUnit) {
        return takeLast(i, j, timeUnit, Schedulers.computation());
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        return concatEager(Arrays.asList(observable, observable2, observable3));
    }

    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return buffer(j, j, timeUnit, scheduler);
    }

    public final <U, R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends U>> interfaceC2214731BfQ, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD, int i) {
        return merge(lift(new C1H5K(interfaceC2214731BfQ, interfaceC1358280lLD)), i);
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, int i, Scheduler scheduler) {
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this, i), InternalObservableUtils.createReplaySelectorAndObserveOn(interfaceC2214731BfQ, scheduler));
    }

    public final Observable<T> startWith(T t2, T t3, T t4) {
        return concat(just(t2, t3, t4), this);
    }

    public final InterfaceC2356081H4p subscribe(C1H4I<? super T> c1h4i, C1H4I<Throwable> c1h4i2, C1H48 c1h48) {
        if (c1h4i != null) {
            if (c1h4i2 != null) {
                if (c1h48 != null) {
                    return subscribe((Subscriber) new C1H4J(c1h4i, c1h4i2, c1h48));
                }
                throw new IllegalArgumentException("onComplete can not be null");
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Observable<T> timeout(long j, TimeUnit timeUnit, Observable<? extends T> observable) {
        return timeout(j, timeUnit, observable, Schedulers.computation());
    }

    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, int i) {
        return window(j, timeUnit, i, Schedulers.computation());
    }

    public final <U, V> Observable<T> timeout(final Func0<? extends Observable<U>> func0, final InterfaceC2214731BfQ<? super T, ? extends Observable<V>> interfaceC2214731BfQ, final Observable<? extends T> observable) {
        if (interfaceC2214731BfQ != null) {
            return (Observable<T>) lift(new C1H8V<T>(func0, interfaceC2214731BfQ, observable) { // from class: X.1H8S
                {
                    super(new InterfaceC2357161H8t<T>() { // from class: X.1H8d
                        @Override // X.C1H7R
                        public final InterfaceC2356081H4p LIZ(Object obj, Object obj2, Object obj3) {
                            final C1H8W c1h8w = (C1H8W) obj;
                            final Long l = (Long) obj2;
                            Func0 func02 = func0;
                            if (func02 != null) {
                                try {
                                    return ((Observable) func02.call()).unsafeSubscribe(new Subscriber<Object>() { // from class: X.1H8q
                                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                        public final void onCompleted() {
                                            c1h8w.LIZ(l.longValue());
                                        }

                                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                        public final void onError(Throwable th) {
                                            c1h8w.onError(th);
                                        }

                                        @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                        public final void onNext(Object obj4) {
                                            c1h8w.LIZ(l.longValue());
                                        }
                                    });
                                } catch (Throwable th) {
                                    Exceptions.throwOrReport(th, c1h8w);
                                    return C2357671HAs.LIZ;
                                }
                            }
                            return C2357671HAs.LIZ;
                        }
                    }, new InterfaceC2357151H8s<T>() { // from class: X.1H8e
                        @Override // X.C1H7O
                        public final InterfaceC2356081H4p LIZ(Object obj, Object obj2, Object obj3, Object obj4) {
                            final C1H8W c1h8w = (C1H8W) obj;
                            final Long l = (Long) obj2;
                            try {
                                return ((Observable) interfaceC2214731BfQ.call(obj3)).unsafeSubscribe(new Subscriber<Object>() { // from class: X.1H8r
                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onCompleted() {
                                        c1h8w.LIZ(l.longValue());
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onError(Throwable th) {
                                        c1h8w.onError(th);
                                    }

                                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                                    public final void onNext(Object obj5) {
                                        c1h8w.LIZ(l.longValue());
                                    }
                                });
                            } catch (Throwable th) {
                                Exceptions.throwOrReport(th, c1h8w);
                                return C2357671HAs.LIZ;
                            }
                        }
                    }, observable, Schedulers.immediate());
                }
            });
        }
        throw new NullPointerException("timeoutSelector is null");
    }

    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, timeUnit, UserPublishActiveness.INVALID_VALUE, scheduler);
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static Observable<Long> timer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return interval(j, j2, timeUnit, scheduler);
    }

    public static Observable<Long> interval(final long j, final long j2, final TimeUnit timeUnit, final Scheduler scheduler) {
        return unsafeCreate(new OnSubscribe<Long>(j, j2, timeUnit, scheduler) { // from class: X.1H4A
            public final long a;
            public final long b;
            public final TimeUnit c;
            public final Scheduler d;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                final Subscriber subscriber = (Subscriber) obj;
                final C1HAL c1halCreateWorker = this.d.createWorker();
                subscriber.add(c1halCreateWorker);
                c1halCreateWorker.LIZLLL(new C1H48() { // from class: X.1H49
                    public long a;

                    @Override // X.C1H48
                    public final void call() {
                        try {
                            Subscriber subscriber2 = subscriber;
                            long j3 = this.a;
                            this.a = 1 + j3;
                            subscriber2.onNext(Long.valueOf(j3));
                        } catch (Throwable th) {
                            try {
                                c1halCreateWorker.unsubscribe();
                            } finally {
                                Exceptions.throwOrReport(th, subscriber);
                            }
                        }
                    }
                }, this.a, this.b, this.c);
            }

            {
                this.a = j;
                this.b = j2;
                this.c = timeUnit;
                this.d = scheduler;
            }
        });
    }

    public static <T, Resource> Observable<T> using(Func0<Resource> func0, InterfaceC2214731BfQ<? super Resource, ? extends Observable<? extends T>> interfaceC2214731BfQ, C1H4I<? super Resource> c1h4i, boolean z) {
        return unsafeCreate(new OnSubscribeUsing(func0, interfaceC2214731BfQ, c1h4i, z));
    }

    public final <T2, D1, D2, R> Observable<R> groupJoin(Observable<T2> observable, InterfaceC2214731BfQ<? super T, ? extends Observable<D1>> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T2, ? extends Observable<D2>> interfaceC2214731BfQ2, InterfaceC1358280lLD<? super T, ? super Observable<T2>, ? extends R> interfaceC1358280lLD) {
        return unsafeCreate(new OnSubscribeGroupJoin(this, observable, interfaceC2214731BfQ, interfaceC2214731BfQ2, interfaceC1358280lLD));
    }

    public final <TRight, TLeftDuration, TRightDuration, R> Observable<R> join(Observable<TRight> observable, InterfaceC2214731BfQ<T, Observable<TLeftDuration>> interfaceC2214731BfQ, InterfaceC2214731BfQ<TRight, Observable<TRightDuration>> interfaceC2214731BfQ2, InterfaceC1358280lLD<T, TRight, R> interfaceC1358280lLD) {
        return unsafeCreate(new OnSubscribeJoin(this, observable, interfaceC2214731BfQ, interfaceC2214731BfQ2, interfaceC1358280lLD));
    }

    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, j2, timeUnit, UserPublishActiveness.INVALID_VALUE, scheduler);
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5) {
        return from(new Object[]{t2, t3, t4, t5});
    }

    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, int i, Scheduler scheduler) {
        return (Observable<List<T>>) lift(new C1HA9(j, j, timeUnit, i, scheduler));
    }

    public final <R> Observable<R> replay(InterfaceC2214731BfQ<? super Observable<T>, ? extends Observable<R>> interfaceC2214731BfQ, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return OperatorReplay.LIZIZ(InternalObservableUtils.createReplaySupplier(this, j, timeUnit, scheduler), interfaceC2214731BfQ);
    }

    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, int i, Scheduler scheduler) {
        return window(j, j, timeUnit, i, scheduler);
    }

    public final Observable<List<T>> buffer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<List<T>>) lift(new C1HA9(j, j2, timeUnit, UserPublishActiveness.INVALID_VALUE, scheduler));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Observable<R> flatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super Throwable, ? extends Observable<? extends R>> interfaceC2214731BfQ2, Func0<? extends Observable<? extends R>> func0, int i) {
        return merge(mapNotification(interfaceC2214731BfQ, interfaceC2214731BfQ2, func0), i);
    }

    public final Observable<T> takeLast(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<T>) lift(new C1H5S(i, j, timeUnit, scheduler));
    }

    public final Observable<T> timeout(final long j, final TimeUnit timeUnit, final Observable<? extends T> observable, final Scheduler scheduler) {
        return (Observable<T>) lift(new C1H8V<T>(j, timeUnit, observable, scheduler) { // from class: X.1H8U
            {
                super(new InterfaceC2357161H8t<T>() { // from class: X.1H8o
                    @Override // X.C1H7R
                    public final InterfaceC2356081H4p LIZ(Object obj, Object obj2, Object obj3) {
                        final C1H8W c1h8w = (C1H8W) obj;
                        final Long l = (Long) obj2;
                        return ((C1HAL) obj3).LIZJ(new C1H48() { // from class: X.1H93
                            @Override // X.C1H48
                            public final void call() {
                                c1h8w.LIZ(l.longValue());
                            }
                        }, j, timeUnit);
                    }
                }, new InterfaceC2357151H8s<T>() { // from class: X.1H8p
                    @Override // X.C1H7O
                    public final InterfaceC2356081H4p LIZ(Object obj, Object obj2, Object obj3, Object obj4) {
                        final C1H8W c1h8w = (C1H8W) obj;
                        final Long l = (Long) obj2;
                        return ((C1HAL) obj4).LIZJ(new C1H48() { // from class: X.1H94
                            @Override // X.C1H48
                            public final void call() {
                                c1h8w.LIZ(l.longValue());
                            }
                        }, j, timeUnit);
                    }
                }, observable, scheduler);
            }
        });
    }

    public final <K, V> Observable<Map<K, Collection<V>>> toMultimap(InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2, Func0<? extends Map<K, Collection<V>>> func0, InterfaceC2214731BfQ<? super K, ? extends Collection<V>> interfaceC2214731BfQ3) {
        return unsafeCreate(new C2356341H5p(this, interfaceC2214731BfQ, interfaceC2214731BfQ2, func0, interfaceC2214731BfQ3));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4));
    }

    public final Observable<List<T>> takeLastBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(i, j, timeUnit, scheduler).toList();
    }

    public static <T1, T2, T3, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, C1H7R<? super T1, ? super T2, ? super T3, ? extends R> c1h7r) {
        return combineLatest(Arrays.asList(observable, observable2, observable3), (InterfaceC2271421Dof) new C2356621H6r(c1h7r));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        return merge(new Observable[]{observable, observable2, observable3, observable4});
    }

    public static <T1, T2, T3, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, C1H7R<? super T1, ? super T2, ? super T3, ? extends R> c1h7r) {
        return just(new Observable[]{observable, observable2, observable3}).lift(new OperatorZip((C1H7R) c1h7r));
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5) {
        return concat(just(t2, t3, t4, t5), this);
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        return concat(just(observable, observable2, observable3, observable4));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4) {
        return concatDelayError(just(observable, observable2, observable3, observable4));
    }

    public final <T1, T2, T3, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, C1H7O<? super T, ? super T1, ? super T2, ? super T3, R> c1h7o) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3}, null, new C2356631H6s(c1h7o)));
    }

    public static <T1, T2, T3, T4, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, C1H7O<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> c1h7o) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4), (InterfaceC2271421Dof) new C2356631H6s(c1h7o));
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        return concat(just(observable, observable2, observable3, observable4, observable5));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        return concatDelayError(just(observable, observable2, observable3, observable4, observable5));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6) {
        return from(new Object[]{t2, t3, t4, t5, t6});
    }

    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit, int i, Scheduler scheduler) {
        return (Observable<Observable<T>>) lift(new C2357271H9e(j, j2, timeUnit, i, scheduler));
    }

    public final <T1, T2, T3, T4, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, Observable<T4> observable4, C0LL4<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> c0ll4) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3, observable4}, null, new C2271451Doi()));
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        return mergeDelayError(just(observable, observable2, observable3, observable4, observable5));
    }

    public static <T1, T2, T3, T4, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, C1H7O<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> c1h7o) {
        return just(new Observable[]{observable, observable2, observable3, observable4}).lift(new OperatorZip((C1H7O) c1h7o));
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        arrayList.add(observable5);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4, observable5));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5) {
        return merge(new Observable[]{observable, observable2, observable3, observable4, observable5});
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5, T t6) {
        return concat(just(t2, t3, t4, t5, t6), this);
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5, T t6, T t7) {
        return concat(just(t2, t3, t4, t5, t6, t7), this);
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        arrayList.add(observable5);
        arrayList.add(observable6);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static <T1, T2, T3, T4, T5, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, C0LL4<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> c0ll4) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4, observable5), (InterfaceC2271421Dof) new C2271451Doi());
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        return concat(just(observable, observable2, observable3, observable4, observable5, observable6));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        return concatDelayError(just(observable, observable2, observable3, observable4, observable5, observable6));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7) {
        return from(new Object[]{t2, t3, t4, t5, t6, t7});
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        return mergeDelayError(just(observable, observable2, observable3, observable4, observable5, observable6));
    }

    public static <T1, T2, T3, T4, T5, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, C0LL4<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> c0ll4) {
        return just(new Observable[]{observable, observable2, observable3, observable4, observable5}).lift(new OperatorZip());
    }

    public final <T1, T2, T3, T4, T5, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, Observable<T4> observable4, Observable<T5> observable5, InterfaceC1632610sTg<? super T, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, R> interfaceC1632610sTg) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3, observable4, observable5}, null, new C2271461Doj()));
    }

    public static <T> Observable<T> concatEager(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        return concatEager(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6));
    }

    public static <T> Observable<T> merge(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6) {
        return merge(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6});
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        return concat(just(t2, t3, t4, t5, t6, t7, t8), this);
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        return concat(just(observable, observable2, observable3, observable4, observable5, observable6, observable7));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        return concatDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7));
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        return mergeDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7));
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        arrayList.add(observable5);
        arrayList.add(observable6);
        arrayList.add(observable7);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, InterfaceC1632610sTg<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC1632610sTg) {
        return just(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6}).lift(new OperatorZip(0));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        return from(new Object[]{t2, t3, t4, t5, t6, t7, t8});
    }

    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, InterfaceC1632610sTg<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC1632610sTg) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6), (InterfaceC2271421Dof) new C2271461Doj());
    }

    public final <T1, T2, T3, T4, T5, T6, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, Observable<T4> observable4, Observable<T5> observable5, Observable<T6> observable6, InterfaceC1632450sTQ<? super T, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, R> interfaceC1632450sTQ) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3, observable4, observable5, observable6}, null, new C2271471Dok()));
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        arrayList.add(observable5);
        arrayList.add(observable6);
        arrayList.add(observable7);
        arrayList.add(observable8);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        return concat(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        return concatDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8));
    }

    public final <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, Observable<T4> observable4, Observable<T5> observable5, Observable<T6> observable6, Observable<T7> observable7, InterfaceC1631370sRg<? super T, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, R> interfaceC1631370sRg) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7}, null, new C2271481Dol()));
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8) {
        return mergeDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, InterfaceC1632450sTQ<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC1632450sTQ) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7), (InterfaceC2271421Dof) new C2271471Dok());
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        return from(new Object[]{t2, t3, t4, t5, t6, t7, t8, t9});
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, InterfaceC1632450sTQ<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC1632450sTQ) {
        return just(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7}).lift(new OperatorZip((Object) null));
    }

    public final Observable<T> startWith(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        return concat(just(t2, t3, t4, t5, t6, t7, t8, t9), this);
    }

    public static <T> Observable<T> amb(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(observable);
        arrayList.add(observable2);
        arrayList.add(observable3);
        arrayList.add(observable4);
        arrayList.add(observable5);
        arrayList.add(observable6);
        arrayList.add(observable7);
        arrayList.add(observable8);
        arrayList.add(observable9);
        return unsafeCreate(new OnSubscribeAmb(arrayList));
    }

    public final <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> withLatestFrom(Observable<T1> observable, Observable<T2> observable2, Observable<T3> observable3, Observable<T4> observable4, Observable<T5> observable5, Observable<T6> observable6, Observable<T7> observable7, Observable<T8> observable8, InterfaceC1631290sRY<? super T, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, R> interfaceC1631290sRY) {
        return unsafeCreate(new C1H6Q(this, new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8}, null, new C2271441Doh()));
    }

    public static <T> Observable<T> concat(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        return concat(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9));
    }

    public static <T> Observable<T> concatDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        return concatDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9));
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        return from(new Object[]{t2, t3, t4, t5, t6, t7, t8, t9, t10});
    }

    public static <T> Observable<T> mergeDelayError(Observable<? extends T> observable, Observable<? extends T> observable2, Observable<? extends T> observable3, Observable<? extends T> observable4, Observable<? extends T> observable5, Observable<? extends T> observable6, Observable<? extends T> observable7, Observable<? extends T> observable8, Observable<? extends T> observable9) {
        return mergeDelayError(just(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> combineLatest(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, Observable<? extends T8> observable8, InterfaceC1631370sRg<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC1631370sRg) {
        return combineLatest(Arrays.asList(observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8), (InterfaceC2271421Dof) new C2271481Dol());
    }

    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10, T t11) {
        return from(new Object[]{t2, t3, t4, t5, t6, t7, t8, t9, t10, t11});
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> zip(Observable<? extends T1> observable, Observable<? extends T2> observable2, Observable<? extends T3> observable3, Observable<? extends T4> observable4, Observable<? extends T5> observable5, Observable<? extends T6> observable6, Observable<? extends T7> observable7, Observable<? extends T8> observable8, Observable<? extends T9> observable9, InterfaceC1631290sRY<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC1631290sRY) {
        return just(new Observable[]{observable, observable2, observable3, observable4, observable5, observable6, observable7, observable8, observable9}).lift(new OperatorZip((C1H8D) null));
    }
}
