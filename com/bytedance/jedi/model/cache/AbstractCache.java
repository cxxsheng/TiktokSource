package com.bytedance.jedi.model.cache;

import X.C0D8K;
import X.C0D8L;
import X.C346080Dal;
import X.C351210Dj2;
import X.InterfaceC351220Dj3;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class AbstractCache<K, V> implements ICache<K, V> {
    public final Lazy dataSource$delegate = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC351220Dj3<K, V>>(this) { // from class: com.bytedance.jedi.model.cache.AbstractCache$dataSource$2
        public final /* synthetic */ AbstractCache<K, V> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            AbstractCache<K, V> abstractCache = this.this$0;
            Intrinsics.checkNotNullParameter(abstractCache, "<this>");
            C351210Dj2 c351210Dj2 = new C351210Dj2(abstractCache);
            C346080Dal.LIZ(abstractCache, c351210Dj2);
            return c351210Dj2;
        }
    });

    public abstract void clearActual();

    public abstract V getActual(K k);

    public abstract List<Pair<K, V>> getAllActual();

    public abstract void putActual(K k, V v);

    @Override // com.bytedance.jedi.model.cache.ICache
    public final void clear() {
        clearActual();
    }

    @Override // com.bytedance.jedi.model.cache.ICache
    public final Observable<List<Pair<K, V>>> getAll() {
        Observable<List<Pair<K, V>>> observableJust = Observable.just(getAllActual());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(getAllActual())");
        return observableJust;
    }

    public final InterfaceC351220Dj3<K, V> getDataSource$model_release() {
        return (InterfaceC351220Dj3) this.dataSource$delegate.getValue();
    }

    @Override // com.bytedance.jedi.model.cache.ICache
    public final Observable<C0D8K<V>> get(K k) {
        Observable<C0D8K<V>> observableJust = Observable.just(C0D8L.LIZ(getActual(k)));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(getActual(k).optional())");
        return observableJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    @Override // com.bytedance.jedi.model.cache.ICache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void put(K r4, V r5) {
        /*
            r3 = this;
            r3.putActual(r4, r5)
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.Map<?, X.0DiZ<?>>> r0 = X.C350940Dib.LIZ
            X.0Dj3 r2 = X.C350690DiC.LIZ(r3)
            boolean r0 = r2 instanceof X.InterfaceC350890DiW
            if (r0 == 0) goto L3f
            X.0DiW r2 = (X.InterfaceC350890DiW) r2
            if (r2 == 0) goto L3f
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.Map<?, X.0DiZ<?>>> r1 = X.C350940Dib.LIZ
            java.lang.Object r0 = r1.get(r3)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r4)
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.jedi.model.traceable.ITraceable<kotlin.Pair<K of com.bytedance.jedi.model.cache.PointcutKt.fire$lambda$0, V of com.bytedance.jedi.model.cache.PointcutKt.fire$lambda$0?>>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0DiZ r1 = (X.InterfaceC350920DiZ) r1
        L3c:
            r2.LIZ(r1)
        L3f:
            return
        L40:
            X.0DiU r1 = X.C350880DiV.LIZJ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r5)
            X.0DiZ r1 = X.C350870DiU.LIZ(r1, r0)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.cache.AbstractCache.put(java.lang.Object, java.lang.Object):void");
    }
}
