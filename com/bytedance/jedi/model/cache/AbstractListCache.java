package com.bytedance.jedi.model.cache;

import X.C0D8K;
import X.C0D8L;
import X.InterfaceC350960Did;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class AbstractListCache<K, V> implements InterfaceC350960Did<K, V> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7((AbstractListCache) this, 1059));

    public void LIZ() {
    }

    public abstract List<V> LJFF(K k);

    public abstract List<Pair<K, List<V>>> LJI();

    public abstract void LJII(K k, List<? extends V> list);

    @Override // X.InterfaceC350960Did
    public final Observable<List<Pair<K, List<V>>>> getAll() {
        Observable<List<Pair<K, List<V>>>> observableJust = Observable.just(LJI());
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(getAllActual())");
        return observableJust;
    }

    @Override // X.InterfaceC350960Did
    public final Observable<C0D8K<List<V>>> get(K k) {
        Observable<C0D8K<List<V>>> observableJust = Observable.just(C0D8L.LIZ(LJFF(k)));
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(getActual(k).optional())");
        return observableJust;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    @Override // X.InterfaceC350960Did
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(K r4, java.util.List<? extends V> r5) {
        /*
            r3 = this;
            r3.LIZ()
            r3.LJII(r4, r5)
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.Map<?, X.0DiZ<?>>> r0 = X.C350940Dib.LIZ
            X.0Dj3 r2 = X.C350690DiC.LIZIZ(r3)
            boolean r0 = r2 instanceof X.InterfaceC350890DiW
            if (r0 == 0) goto L4a
            X.0DiW r2 = (X.InterfaceC350890DiW) r2
            if (r2 == 0) goto L4a
            java.util.Map<com.bytedance.jedi.model.traceable.ITracePoint<?>, java.util.Map<?, X.0DiZ<?>>> r1 = X.C350940Dib.LIZ
            java.lang.Object r0 = r1.get(r3)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r1.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r1.get(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r4)
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.jedi.model.traceable.ITraceable<kotlin.Pair<K of com.bytedance.jedi.model.cache.PointcutKt.fire$lambda$1, kotlin.collections.List<V of com.bytedance.jedi.model.cache.PointcutKt.fire$lambda$1>?>>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0DiZ r1 = (X.InterfaceC350920DiZ) r1
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r5)
            X.0DiV r0 = r1.LIZLLL(r0)
        L47:
            r2.LIZ(r0)
        L4a:
            return
        L4b:
            X.0DiU r1 = X.C350880DiV.LIZJ
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r5)
            X.0DiZ r0 = X.C350870DiU.LIZ(r1, r0)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.jedi.model.cache.AbstractListCache.LIZLLL(java.lang.Object, java.util.List):void");
    }
}
