package com.ss.android.ugc.aweme.discover.utils;

import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS73S1000000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSeiUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String sei, Function1 callback) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Single.just(sei).map(new AFunctionS455S0100000_22(new ALambdaS73S1000000_22(sei, 4), 7)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(callback, 180), 133), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(237), 133));
    }
}
