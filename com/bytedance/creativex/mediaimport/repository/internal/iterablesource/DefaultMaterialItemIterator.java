package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0IFC;
import X.C0M96;
import X.C567770M8m;
import X.InterfaceC567640M7z;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultMaterialItemIterator extends AbstractMaterialIterator<InterfaceC568000M9j, C0IFC, Unit> implements InterfaceC567640M7z<InterfaceC568000M9j> {
    public final C0M96<InterfaceC568000M9j, C0IFC> c;
    public final C567770M8m d;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return ((C0IFC) this.a.get()).LIZIZ;
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        C0IFC c0ifc = (C0IFC) req.getSecond();
        if (IteratorFunctionsKt.LIZJ(this.d, c0ifc)) {
            Observable observableJust = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, false), TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE)));
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        Observable<R> map = this.c.LIZ(iIntValue, c0ifc).map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(20), 7));
        Intrinsics.checkNotNull(map);
        return map;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    public DefaultMaterialItemIterator(C0M96 mediaFetcher, C567770M8m c567770M8m) {
        C0IFC c0ifc = new C0IFC(c567770M8m.LIZ, true);
        Intrinsics.checkNotNullParameter(mediaFetcher, "mediaFetcher");
        super(c0ifc);
        this.c = mediaFetcher;
        this.d = c567770M8m;
    }
}
