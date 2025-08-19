package com.ss.android.ugc.aweme.playlet.tab;

import Y.AConsumerS99S0100000_12;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabApiAwemeSplitExp;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS22S0010000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PlayletTabDataPreloadKt {
    public static final Observable<JsonObject> LIZ(Observable<JsonObject> observable, boolean z) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Lazy lazy = PlayletTabApiAwemeSplitExp.LIZ;
        if (((Boolean) PlayletTabApiAwemeSplitExp.LIZIZ.getValue()).booleanValue()) {
            Observable<JsonObject> observableDoOnNext = observable.doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS22S0010000_12(z, 9), 74));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        Observable<JsonObject> observableDoOnNext2 = observable.doOnNext(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(552), 74));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext2, "doOnNext(...)");
        return observableDoOnNext2;
    }
}
