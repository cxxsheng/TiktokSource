package com.ss.android.ugc.tools.repository.internal.fetcher;

import Y.AFunctionS446S0100000_13;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Single;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public abstract class AbstractCukaieIterator<DATA, CURSOR, EXTRA> extends SimpleFetcher<Pair<? extends Integer, ? extends CURSOR>, Pair<? extends CURSOR, ? extends Pair<? extends List<? extends DATA>, ? extends EXTRA>>> {
    public final AtomicReference<CURSOR> LIZ;
    public final Object LIZIZ = new Object();

    public abstract boolean LJFF(CURSOR cursor, CURSOR cursor2);

    public AbstractCukaieIterator(CURSOR cursor) {
        this.LIZ = new AtomicReference<>(cursor);
    }

    public final Single<Pair<List<DATA>, EXTRA>> LJI(int i) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.LIZIZ) {
            objectRef.element = this.LIZ.get();
        }
        Single<Pair<List<DATA>, EXTRA>> single = (Single<Pair<List<DATA>, EXTRA>>) requestActual(TuplesKt.to(Integer.valueOf(i), objectRef.element)).firstOrError().map(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(this, objectRef, NitaOptAB.OPEN_ALL), 34));
        Intrinsics.checkNotNullExpressionValue(single, "map(...)");
        return single;
    }
}
