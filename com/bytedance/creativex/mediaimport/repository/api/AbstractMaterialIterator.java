package com.bytedance.creativex.mediaimport.repository.api;

import X.InterfaceC414060G5h;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.IDataIterator;
import io.reactivex.Single;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public abstract class AbstractMaterialIterator<DATA, CURSOR, EXTRA> implements IDataIterator<DATA, EXTRA>, InterfaceC414060G5h<Pair<? extends Integer, ? extends CURSOR>, Pair<? extends CURSOR, ? extends Pair<? extends List<? extends DATA>, ? extends EXTRA>>> {
    public final AtomicReference<CURSOR> a;
    public final Object b = new Object();

    public abstract boolean LIZLLL(CURSOR cursor, CURSOR cursor2);

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final Single<List<DATA>> next(int i) {
        return IDataIterator.DefaultImpls.LIZ(this, i);
    }

    public AbstractMaterialIterator(CURSOR cursor) {
        this.a = new AtomicReference<>(cursor);
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final Single<Pair<List<DATA>, EXTRA>> nextWithExtra(int i) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.b) {
            objectRef.element = this.a.get();
        }
        Single<Pair<List<DATA>, EXTRA>> map = LIZ(TuplesKt.to(Integer.valueOf(i), objectRef.element)).firstOrError().map(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(this, objectRef, 7), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
