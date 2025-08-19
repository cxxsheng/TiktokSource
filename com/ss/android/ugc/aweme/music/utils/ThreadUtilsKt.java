package com.ss.android.ugc.aweme.music.utils;

import Y.AConsumerS124S0100000_37;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ThreadUtilsKt {
    public static final void LIZ(ExecutorService executorService, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (executorService != null) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.023S
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onNext(Unit.INSTANCE);
                }
            }).observeOn(Schedulers.from(executorService)).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(block, (Function0<Unit>) 378), 35));
        }
    }
}
