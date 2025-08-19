package com.ss.android.ugc.aweme.profile.util;

import Y.AFunctionS479S0100000_48;
import io.reactivex.Observable;
import io.reactivex.functions.Function3;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ObservableUtils {
    public static Observable LIZ(Observable observable, Observable observable2, Observable observable3) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(observable2, "observable2");
        Intrinsics.checkNotNullParameter(observable3, "observable3");
        Observable observableZip = Observable.zip(observable.onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(136), 28)), observable2.onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(137), 28)), observable3.onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(138), 28)), new Function3() { // from class: X.1Dep
            @Override // io.reactivex.functions.Function3
            public final Object apply(Object t1, Object t2, Object t3) {
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                Intrinsics.checkNotNullParameter(t3, "t3");
                return new Triple(t1, t2, t3);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        return observableZip;
    }
}
