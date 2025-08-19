package com.ss.android.ugc.aweme.relation.mate.list;

import X.C19343610fH;
import X.C382050Erg;
import Y.AConsumerS96S0100000_8;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MateListNetRepo {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(320));

    public static Observable LIZ(C382050Erg param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Observable<MateListResponse> observableDoOnError = ((MateListNetAPi) LIZ.getValue()).getMateList(MapsKt__MapsKt.mapOf(TuplesKt.to("recommend_type", 21), TuplesKt.to("address_book_access", Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ())))).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(288), 27)).doOnError(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(289), 27));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
