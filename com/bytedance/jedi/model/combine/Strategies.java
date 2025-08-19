package com.bytedance.jedi.model.combine;

import io.reactivex.Observable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Strategies {
    public static final Strategies INSTANCE = new Strategies();

    public final <V> Function2<Observable<V>, Observable<V>, Observable<V>> fetcherOnly() {
        return (AnonymousClass1) new Function2<Observable<V>, Observable<V>, Observable<V>>() { // from class: com.bytedance.jedi.model.combine.Strategies.fetcherOnly.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                Observable fetcher = (Observable) obj;
                Intrinsics.checkNotNullParameter(fetcher, "fetcher");
                Intrinsics.checkNotNullParameter((Observable) obj2, "<anonymous parameter 1>");
                return fetcher;
            }
        };
    }

    public final <V> Function2<Observable<V>, Observable<V>, Observable<V>> cacheFirst() {
        return AFLambdaS420S0000000_7.get$arr$(34);
    }

    public final <V> Function2<Observable<V>, Observable<V>, Observable<V>> cacheFirstThenFetcher() {
        return AFLambdaS420S0000000_7.get$arr$(35);
    }

    public final <V> Function2<Observable<V>, Observable<V>, Observable<V>> cacheOnly() {
        return AFLambdaS420S0000000_7.get$arr$(36);
    }
}
