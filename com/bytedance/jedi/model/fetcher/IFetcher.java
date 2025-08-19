package com.bytedance.jedi.model.fetcher;

import X.AbstractC351290DjA;
import X.C0D8K;
import X.InterfaceC350890DiW;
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
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface IFetcher<K, V, REQ, RESP> extends ITracePoint<Pair<? extends K, ? extends V>> {
    public static final Companion Companion = Companion.LIZ;

    K convertKeyActual(REQ req);

    V convertValActual(REQ req, RESP resp);

    Observable<RESP> request(REQ req);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static final class DataSourceImpl<K, V, REQ, RESP> extends AbstractC351290DjA<K, V> implements InterfaceC350890DiW<Pair<? extends K, ? extends V>> {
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
                Observable<List<Pair<K, V>>> observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
                return observableEmpty;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DataSourceImpl(AbstractFetcher inheritance) {
                super(inheritance);
                Intrinsics.checkNotNullParameter(inheritance, "inheritance");
                this.LIZIZ = new TraceableObservedImpl<>(inheritance);
            }

            @Override // X.InterfaceC351220Dj3
            public final Observable<C0D8K<V>> request(K k) {
                if (k != null) {
                    ITracePoint<Pair<K, V>> iTracePointLIZJ = LIZJ();
                    Intrinsics.checkNotNull(iTracePointLIZJ, "null cannot be cast to non-null type com.bytedance.jedi.model.fetcher.IFetcher<K of com.bytedance.jedi.model.fetcher.IFetcherKt.toInheritance, V of com.bytedance.jedi.model.fetcher.IFetcherKt.toInheritance, REQ of com.bytedance.jedi.model.fetcher.IFetcherKt.toInheritance, RESP of com.bytedance.jedi.model.fetcher.IFetcherKt.toInheritance>");
                    IFetcher iFetcher = (IFetcher) iTracePointLIZJ;
                    Observable<C0D8K<V>> observable = (Observable<C0D8K<V>>) iFetcher.request(k).map(new AFunctionS441S0100000_7((Function1) new ALambdaS480S0200000_7(iFetcher, (IFetcher<int, V, REQ, RESP>) k, 187), 34));
                    if (observable != null) {
                        return observable;
                    }
                }
                Observable<C0D8K<V>> observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
                return observableEmpty;
            }

            @Override // X.InterfaceC351220Dj3
            public final Observable LJ(InterfaceC351220Dj3... exclude) {
                Intrinsics.checkNotNullParameter(exclude, "exclude");
                Observable<InterfaceC350920DiZ<Pair<K, V>>> observableLIZLLL = LIZLLL();
                final ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(exclude, (InterfaceC351220Dj3<?, ?>[]) 509);
                Observable<R> map = observableLIZLLL.filter(new Predicate() { // from class: X.0Dj7
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object obj) {
                        Function1 tmp0 = aLambdaS891S0100000_7;
                        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                        return ((Boolean) tmp0.invoke(obj)).booleanValue();
                    }
                }).map(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(321), 33));
                Intrinsics.checkNotNullExpressionValue(map, "K, V, REQ, RESP>(inherit…    .map { it.payload() }");
                Observable observableObserveOn = AbstractC351290DjA.LJI(map).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "K, V, REQ, RESP>(inherit…dSchedulers.mainThread())");
                return observableObserveOn;
            }
        }
    }
}
