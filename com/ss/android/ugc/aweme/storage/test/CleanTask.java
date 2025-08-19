package com.ss.android.ugc.aweme.storage.test;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;

/* loaded from: classes5.dex */
public final class CleanTask {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(816), 39)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS362S0000000_9.get$arr$(435), 101), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(817), 101));
    }

    public static void LIZIZ() {
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(818), 39)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS362S0000000_9.get$arr$(436), 101), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(819), 101));
    }
}
