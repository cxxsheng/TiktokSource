package com.bytedance.gamecp.cloudgame_impl.helper;

import X.C1631580sS1;
import X.C19613911hm;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameFeedbackHelperKt {
    public static final Disposable LIZ(long j, TimeUnit timeUnit, Function0<Unit> function0) {
        Observable<Long> observableTimer = Observable.timer(j, timeUnit);
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        Disposable disposableSubscribe = observableTimer.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 88), 104), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(202), 104));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
