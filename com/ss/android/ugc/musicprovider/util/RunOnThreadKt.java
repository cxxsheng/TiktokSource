package com.ss.android.ugc.musicprovider.util;

import Y.AConsumerS99S0100000_12;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RunOnThreadKt {
    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Observable.create(new ObservableOnSubscribe() { // from class: X.023T
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(Unit.INSTANCE);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function0) block, (Function0<Unit>) 1131), 114));
    }
}
