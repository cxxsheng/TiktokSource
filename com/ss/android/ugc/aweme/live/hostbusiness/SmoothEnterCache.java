package com.ss.android.ugc.aweme.live.hostbusiness;

import X.C903160ZOl;
import Y.AConsumerS109S0100000_22;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SmoothEnterCache {
    public static C903160ZOl LIZIZ;
    public static Disposable LIZJ;
    public static Pair<Long, Long> LIZLLL;
    public static final SmoothEnterCache LIZ = new SmoothEnterCache();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(929));

    public static boolean LIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public final void LIZIZ(C903160ZOl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZIZ = data;
        Disposable disposable = LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZJ = Observable.just(this).delay(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(233), 229));
    }
}
