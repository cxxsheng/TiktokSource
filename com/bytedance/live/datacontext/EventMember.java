package com.bytedance.live.datacontext;

import X.C1606460rnV;
import X.C1616800s4B;
import X.C1649580sv3;
import X.InterfaceC1616790s4A;
import Y.AActionS592S0100000_32;
import Y.AFunctionS464S0100000_32;
import com.bytedance.live.datacontext.EventMember;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes27.dex */
public final class EventMember<T> implements InterfaceC1616790s4A<T> {
    public final C1606460rnV<T> LIZ;
    public final PublishSubject LIZIZ;
    public final CompositeDisposable LIZJ;
    public final InterceptorSet<T> LIZLLL;
    public final PublishSubject LJ;
    public final C1616800s4B LJFF;

    public static final class InterceptorSet<T> implements Disposable {
        public final ArrayDeque<C1649580sv3> a = new ArrayDeque<>();
        public boolean b;

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.b;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.a.clear();
            this.b = true;
        }

        public final void LIZ(Function1<? super T, Boolean> interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (this.b) {
                return;
            }
            this.a.addLast(new C1649580sv3(interceptor, false));
        }

        public final void LIZIZ(Function1<? super T, ? extends Single<Boolean>> interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (this.b) {
                return;
            }
            this.a.addLast(new C1649580sv3(interceptor, true));
        }

        public final void LIZLLL(Function1<? super T, ?> interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            if (this.b) {
                return;
            }
            Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(this.a).iterator();
            while (it.hasNext()) {
                if (((C1649580sv3) it.next()).LIZ == interceptor) {
                    it.remove();
                    return;
                }
            }
        }

        public final Observable<T> LIZJ(T event) {
            Object aLambdaS916S0100000_32;
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.a.isEmpty()) {
                Observable<T> observableJust = Observable.just(event);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                return observableJust;
            }
            ArrayDeque<C1649580sv3> arrayDeque = this.a;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayDeque, 10));
            Iterator<C1649580sv3> it = arrayDeque.iterator();
            while (it.hasNext()) {
                C1649580sv3 next = it.next();
                if (next.LIZIZ) {
                    aLambdaS916S0100000_32 = next.LIZ;
                    Intrinsics.checkNotNull(aLambdaS916S0100000_32, "null cannot be cast to non-null type kotlin.Function1<T of com.bytedance.live.datacontext.EventMember.InterceptorSet.filterEventAsync$lambda$1, io.reactivex.Single<kotlin.Boolean>{ com.bytedance.revenue.platform.api.core.rx.Single_jvmAndroidSharedKt.Single<kotlin.Boolean> }>{ com.bytedance.live.datacontext.EventKt.AsyncInterceptor<T of com.bytedance.live.datacontext.EventMember.InterceptorSet.filterEventAsync$lambda$1> }");
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS916S0100000_32, 1);
                } else {
                    aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(next, 988);
                }
                arrayList.add(aLambdaS916S0100000_32);
            }
            Observable observableFromIterable = Observable.fromIterable(arrayList);
            Intrinsics.checkNotNullExpressionValue(observableFromIterable, "fromIterable(iterable)");
            Observable<T> observableOnErrorReturnItem = observableFromIterable.concatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS893S0100000_9(event, 26), 52)).onErrorReturnItem(Boolean.FALSE);
            final AFLambdaS390S0000000_32 aFLambdaS390S0000000_32 = AFLambdaS390S0000000_32.get$arr$(330);
            Observable<T> observable = (Observable<T>) observableOnErrorReturnItem.all(new Predicate(aFLambdaS390S0000000_32) { // from class: X.0sv4
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS390S0000000_32, "function");
                    this.a = aFLambdaS390S0000000_32;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).flatMapObservable(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(event, 987), 52));
            Intrinsics.checkNotNullExpressionValue(observable, "event: T): Observable<T>…      }\n                }");
            return observable;
        }
    }

    @Override // X.InterfaceC1616790s4A
    public final C1616800s4B LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1616790s4A
    public final InterceptorSet LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1616790s4A
    public final PublishSubject onEvent() {
        return this.LJ;
    }

    @Override // X.InterfaceC1616790s4A
    public final void LIZ(T event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.onNext(event);
    }

    public EventMember(C1606460rnV<T> config) throws Throwable {
        Observable eventObservable$lambda$2;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = new CompositeDisposable();
        InterceptorSet<T> interceptorSet = new InterceptorSet<>();
        this.LIZLLL = interceptorSet;
        if (config.LIZLLL) {
            eventObservable$lambda$2 = publishSubjectCreate.concatMap(new AFunctionS464S0100000_32((Function1) new EventMember$eventObservable$1$1(interceptorSet), 52));
        } else {
            eventObservable$lambda$2 = publishSubjectCreate.flatMap(new AFunctionS464S0100000_32((Function1) new EventMember$eventObservable$1$2(interceptorSet), 52));
        }
        Scheduler scheduler = config.LIZJ;
        eventObservable$lambda$2 = scheduler != null ? eventObservable$lambda$2.observeOn(scheduler) : eventObservable$lambda$2;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create()");
        Intrinsics.checkNotNullExpressionValue(eventObservable$lambda$2, "eventObservable$lambda$2");
        eventObservable$lambda$2.subscribe(publishSubjectCreate2);
        config.LIZ.subscribe(new AActionS592S0100000_32(this, 42));
        this.LJ = publishSubjectCreate2;
        this.LJFF = new Observer<T>(this) { // from class: X.0s4B
            public final /* synthetic */ EventMember<T> a;

            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            {
                this.a = this;
            }

            @Override // io.reactivex.Observer
            public final void onNext(T t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.LIZIZ.onNext(t2);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.LIZIZ.onSubscribe(d);
                this.a.LIZJ.add(d);
            }
        };
    }
}
