package com.bytedance.jedi.model.combine;

import X.C0D8K;
import X.C351270Dj8;
import X.InterfaceC351220Dj3;
import Y.AFunctionS441S0100000_7;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Combine<K, V, REQ, RESP, K1, V1> {
    public static final C351270Dj8 Companion = new C351270Dj8();
    public InterfaceC351220Dj3<K1, V1> _cache;
    public IFetcher<K, V, REQ, RESP> _fetcher;
    public Mapper<K, RESP, K1, V1> _mapper;

    public static final class Mapper<K, V, K1, V1> {
        public Function1<? super K, ? extends K1> LIZ = (Combine$Mapper$_key$1) new Function1<K, K1>() { // from class: com.bytedance.jedi.model.combine.Combine$Mapper$_key$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final K1 invoke(K k) {
                return k;
            }
        };
        public Function1<? super V1, ? extends V> LIZIZ = (Combine$Mapper$_map$1) new Function1<V1, V>() { // from class: com.bytedance.jedi.model.combine.Combine$Mapper$_map$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final V invoke(V1 v1) {
                return v1;
            }
        };
    }

    public final IFetcher<K, V, REQ, RESP> applyStrategy(final Function2<? super Observable<RESP>, ? super Observable<RESP>, ? extends Observable<RESP>> strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new AbstractFetcher<K, V, REQ, RESP>() { // from class: com.bytedance.jedi.model.combine.Combine.applyStrategy.1
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final K convertKeyActual(REQ req) {
                return this._fetcher.convertKeyActual(req);
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<RESP> requestActual(REQ req) {
                Function2<Observable<RESP>, Observable<RESP>, Observable<RESP>> function2 = strategy;
                Observable<RESP> observableRequest = this._fetcher.request(req);
                Combine<K, V, REQ, RESP, K1, V1> combine = this;
                Observable<C0D8K<V>> observableRequest2 = combine._cache.request(combine._mapper.LIZ.invoke(combine._fetcher.convertKeyActual(req)));
                final Combine$applyStrategy$1$requestActual$1 combine$applyStrategy$1$requestActual$1 = (Combine$applyStrategy$1$requestActual$1) new Function1<C0D8K<? extends V1>, Boolean>() { // from class: com.bytedance.jedi.model.combine.Combine$applyStrategy$1$requestActual$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
                        boolean z;
                        C0D8K it = (C0D8K) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.LIZ() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                Observable<C0D8K<V>> observableFilter = observableRequest2.filter(new Predicate() { // from class: X.0Dj9
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object obj) {
                        Function1 tmp0 = combine$applyStrategy$1$requestActual$1;
                        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                        return ((Boolean) tmp0.invoke(obj)).booleanValue();
                    }
                });
                final Combine<K, V, REQ, RESP, K1, V1> combine2 = this;
                Observable<RESP> map = observableFilter.map(new AFunctionS441S0100000_7((Object) new Function1<C0D8K<? extends V1>, RESP>() { // from class: com.bytedance.jedi.model.combine.Combine$applyStrategy$1$requestActual$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        C0D8K it = (C0D8K) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Function1<? super V1, ? extends V> function1 = combine2._mapper.LIZIZ;
                        Object objLIZ = it.LIZ();
                        Intrinsics.checkNotNull(objLIZ);
                        return function1.invoke(objLIZ);
                    }
                }, 30));
                Intrinsics.checkNotNullExpressionValue(map, "fun applyStrategy(strate…q, resp)\n\n        }\n    }");
                return function2.invoke(observableRequest, map);
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final V convertValActual(REQ req, RESP resp) {
                return this._fetcher.convertValActual(req, resp);
            }
        };
    }

    public Combine(IFetcher<K, V, REQ, RESP> iFetcher, InterfaceC351220Dj3<K1, V1> interfaceC351220Dj3, Mapper<K, RESP, K1, V1> mapper) {
        this._fetcher = iFetcher;
        this._cache = interfaceC351220Dj3;
        this._mapper = mapper;
    }
}
