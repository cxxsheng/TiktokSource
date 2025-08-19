package com.bytedance.jedi.model.fetcher;

import X.AbstractC351290DjA;
import X.C0D8K;
import X.InterfaceC350890DiW;
import X.InterfaceC350900DiX;
import X.InterfaceC350920DiZ;
import X.InterfaceC351220Dj3;
import Y.AFunctionS441S0100000_7;
import com.bytedance.jedi.model.traceable.ITracePoint;
import com.bytedance.jedi.model.traceable.TraceableObservedImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IBatchFetcher$Companion$DataSourceImpl<K, V, RESP> extends AbstractC351290DjA<K, V> implements InterfaceC350890DiW<Pair<? extends K, ? extends V>> {
    public final /* synthetic */ TraceableObservedImpl<K, V> LIZIZ;

    @Override // X.InterfaceC350890DiW
    public final void LIZ(InterfaceC350920DiZ<Pair<K, V>> traceable) {
        Intrinsics.checkNotNullParameter(traceable, "traceable");
        this.LIZIZ.LIZ(traceable);
    }

    @Override // X.InterfaceC350890DiW
    public final Observable<InterfaceC350920DiZ<Pair<K, V>>> LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<List<Pair<K, V>>> LJFF() {
        ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
        Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.fetcher.IBatchFetcher<K of com.bytedance.jedi.model.fetcher.IBatchFetcherKt.toInheritance, V of com.bytedance.jedi.model.fetcher.IBatchFetcherKt.toInheritance, RESP of com.bytedance.jedi.model.fetcher.IBatchFetcherKt.toInheritance>");
        Observable<List<Pair<K, V>>> observable = (Observable<List<Pair<K, V>>>) ((InterfaceC350900DiX) iTracePointLIZJ).request().map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(this, 508), 32));
        Intrinsics.checkNotNullExpressionValue(observable, "@RestrictTo(RestrictTo.S…ctual(it) }\n            }");
        return observable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBatchFetcher$Companion$DataSourceImpl(AbstractBatchFetcher inheritance) {
        super(inheritance);
        Intrinsics.checkNotNullParameter(inheritance, "inheritance");
        this.LIZIZ = new TraceableObservedImpl<>(inheritance);
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable<C0D8K<V>> request(K k) {
        Observable<C0D8K<V>> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
        return observableEmpty;
    }

    @Override // X.InterfaceC351220Dj3
    public final Observable LJ(InterfaceC351220Dj3... exclude) {
        Intrinsics.checkNotNullParameter(exclude, "exclude");
        Observable<InterfaceC350920DiZ<Pair<K, V>>> observableLIZLLL = LIZLLL();
        final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(exclude, (InterfaceC351220Dj3<?, ?>[]) 507);
        Observable<R> map = observableLIZLLL.filter(new Predicate() { // from class: X.0Dj6
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                Function1 tmp0 = aLambdaS891S0100000_7;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                return ((Boolean) tmp0.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(320), 31));
        Intrinsics.checkNotNullExpressionValue(map, "K, V, RESP>(inheritance:…    .map { it.payload() }");
        Observable observableObserveOn = AbstractC351290DjA.LJI(map).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "K, V, RESP>(inheritance:…dSchedulers.mainThread())");
        return observableObserveOn;
    }
}
