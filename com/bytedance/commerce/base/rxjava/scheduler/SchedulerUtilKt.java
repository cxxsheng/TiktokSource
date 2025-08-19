package com.bytedance.commerce.base.rxjava.scheduler;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SchedulerUtilKt {
    public static final Completable io2main(Completable completable) {
        Completable completableCompose = completable.compose(IO2MainTransformer.Companion.create());
        Intrinsics.checkExpressionValueIsNotNull(completableCompose, "compose(IO2MainTransformer.create<Any>())");
        return completableCompose;
    }

    public static final <T> Observable<T> io2main(Observable<T> observable) {
        Observable<T> observable2 = (Observable<T>) observable.compose(IO2MainTransformer.Companion.create());
        Intrinsics.checkExpressionValueIsNotNull(observable2, "compose(IO2MainTransformer.create())");
        return observable2;
    }

    public static final <T> Maybe<T> io2main(Maybe<T> maybe) {
        Maybe<T> maybe2 = (Maybe<T>) maybe.LJI(IO2MainTransformer.Companion.create());
        Intrinsics.checkExpressionValueIsNotNull(maybe2, "compose(IO2MainTransformer.create())");
        return maybe2;
    }

    public static final <T> Flowable<T> io2main(Flowable<T> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.LIZLLL(IO2MainTransformer.Companion.create());
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "compose(IO2MainTransformer.create())");
        return flowable2;
    }

    public static final <T> Single<T> io2main(Single<T> single) {
        Single<T> single2 = (Single<T>) single.compose(IO2MainTransformer.Companion.create());
        Intrinsics.checkExpressionValueIsNotNull(single2, "compose(IO2MainTransformer.create())");
        return single2;
    }
}
