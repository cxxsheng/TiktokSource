package com.bytedance.jedi.model.fetcher;

import X.C346080Dal;
import X.C350690DiC;
import X.C350870DiU;
import X.C350880DiV;
import X.InterfaceC350890DiW;
import X.InterfaceC351220Dj3;
import Y.AConsumerS95S0100000_7;
import com.bytedance.jedi.model.fetcher.IFetcher;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class AbstractFetcher<K, V, REQ, RESP> implements IFetcher<K, V, REQ, RESP> {
    public final Lazy dataSource$delegate = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC351220Dj3<K, V>>(this) { // from class: com.bytedance.jedi.model.fetcher.AbstractFetcher$dataSource$2
        public final /* synthetic */ AbstractFetcher<K, V, REQ, RESP> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            AbstractFetcher<K, V, REQ, RESP> abstractFetcher = this.this$0;
            Intrinsics.checkNotNullParameter(abstractFetcher, "<this>");
            IFetcher.Companion.DataSourceImpl dataSourceImpl = new IFetcher.Companion.DataSourceImpl(abstractFetcher);
            C346080Dal.LIZ(abstractFetcher, dataSourceImpl);
            return dataSourceImpl;
        }
    });

    @Override // com.bytedance.jedi.model.fetcher.IFetcher
    public abstract K convertKeyActual(REQ req);

    @Override // com.bytedance.jedi.model.fetcher.IFetcher
    public abstract V convertValActual(REQ req, RESP resp);

    public abstract Observable<RESP> requestActual(REQ req);

    public final InterfaceC351220Dj3<K, V> getDataSource$model_release() {
        return (InterfaceC351220Dj3) this.dataSource$delegate.getValue();
    }

    @Override // com.bytedance.jedi.model.fetcher.IFetcher
    public final Observable<RESP> request(final REQ req) {
        Observable<RESP> observable = requestActual(req);
        Intrinsics.checkNotNullParameter(observable, "observable");
        Observable<RESP> observableDoOnNext = observable.doOnNext(new AConsumerS95S0100000_7((Object) new Function1<Object, Unit>() { // from class: com.bytedance.jedi.model.fetcher.PointcutKt$fire$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                InterfaceC350890DiW interfaceC350890DiW;
                Object objConvertValActual = this.convertValActual(req, obj);
                if (objConvertValActual != null) {
                    IFetcher<Object, Object, Object, Object> iFetcher = this;
                    Object obj2 = req;
                    InterfaceC351220Dj3 interfaceC351220Dj3LIZJ = C350690DiC.LIZJ(iFetcher);
                    if ((interfaceC351220Dj3LIZJ instanceof InterfaceC350890DiW) && (interfaceC350890DiW = (InterfaceC350890DiW) interfaceC351220Dj3LIZJ) != null) {
                        interfaceC350890DiW.LIZ(C350870DiU.LIZ(C350880DiV.LIZJ, TuplesKt.to(iFetcher.convertKeyActual(obj2), objConvertValActual)));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 104));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "K, V, REQ, RESP> IFetche…q) to v))\n        }\n    }");
        return observableDoOnNext;
    }
}
