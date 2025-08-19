package com.bytedance.commerce.base.rxjava.scheduler;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class IO2MainTransformer<T> implements CommonTransformer<T> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final <T> CommonTransformer<T> create() {
            return new IO2MainTransformer();
        }
    }

    @Override // X.InterfaceC1631300sRZ
    public final Completable LIZ(Completable completable) {
        Completable completableObserveOn = completable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkExpressionValueIsNotNull(completableObserveOn, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
        return completableObserveOn;
    }

    @Override // X.InterfaceC1632150sSw
    public final Flowable LIZIZ(Flowable flowable) {
        Flowable<T> flowableObserveOn = flowable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkExpressionValueIsNotNull(flowableObserveOn, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
        return flowableObserveOn;
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> maybe) {
        Maybe<T> maybeObserveOn = maybe.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkExpressionValueIsNotNull(maybeObserveOn, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
        return maybeObserveOn;
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        Observable<T> observableObserveOn = observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkExpressionValueIsNotNull(observableObserveOn, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
        return observableObserveOn;
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<T> apply(Single<T> single) {
        Single<T> singleObserveOn = single.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkExpressionValueIsNotNull(singleObserveOn, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
        return singleObserveOn;
    }
}
