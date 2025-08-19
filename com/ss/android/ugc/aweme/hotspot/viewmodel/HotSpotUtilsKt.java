package com.ss.android.ugc.aweme.hotspot.viewmodel;

import Y.AConsumerS97S0100000_9;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HotSpotUtilsKt {
    public static final <T> void LIZ(Single<T> single, Function1<? super T, Unit> res) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullExpressionValue(single.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9((Function1) res, 203), 26), new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(139), 26)), "subscribe(...)");
    }
}
