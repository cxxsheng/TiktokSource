package io.reactivex.rxkotlin;

import Y.AActionS592S0100000_32;
import Y.AConsumerS115S0100000_28;
import io.reactivex.Observable;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SubscribersKt {
    public static final Function1<Object, Unit> LIZ = AFLambdaS390S0000000_32.get$arr$(335);
    public static final Function1<Throwable, Unit> LIZIZ = AFLambdaS390S0000000_32.get$arr$(334);
    public static final Function0<Unit> LIZJ = AFLambdaS330S0000000_32.get$arr$(437);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.AConsumerS115S0100000_28] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Y.AConsumerS115S0100000_28] */
    /* JADX WARN: Type inference failed for: r1v2, types: [Y.AActionS592S0100000_32] */
    @SchedulerSupport("none")
    @CheckReturnValue
    public static final <T> Disposable LIZ(Observable<T> observable, Function1<? super Throwable, Unit> function1, Function0<Unit> function0, Function1<? super T, Unit> function12) {
        Consumer<? super T> consumer;
        Consumer<? super Throwable> consumer2;
        Action action;
        if (function12 == LIZ) {
            consumer = Functions.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(consumer, "Functions.emptyConsumer()");
        } else {
            if (function12 != null) {
                function12 = new AConsumerS115S0100000_28((Function1) function12, 144);
            }
            consumer = (Consumer) function12;
        }
        if (function1 == LIZIZ) {
            consumer2 = Functions.LJFF;
            Intrinsics.checkExpressionValueIsNotNull(consumer2, "Functions.ON_ERROR_MISSING");
        } else {
            if (function1 != null) {
                function1 = new AConsumerS115S0100000_28((Function1) function1, 144);
            }
            consumer2 = (Consumer) function1;
        }
        if (function0 == LIZJ) {
            action = Functions.LIZJ;
            Intrinsics.checkExpressionValueIsNotNull(action, "Functions.EMPTY_ACTION");
        } else {
            if (function0 != null) {
                function0 = new AActionS592S0100000_32((Function0) function0, 48);
            }
            action = (Action) function0;
        }
        Disposable disposableSubscribe = observable.subscribe(consumer, consumer2, action);
        Intrinsics.checkExpressionValueIsNotNull(disposableSubscribe, "subscribe(onNext.asConsu…ete.asOnCompleteAction())");
        return disposableSubscribe;
    }
}
