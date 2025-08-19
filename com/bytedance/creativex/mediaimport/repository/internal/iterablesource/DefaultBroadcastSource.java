package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.AbstractC1633080sUR;
import X.C0I35;
import X.C0M9W;
import X.C0M9X;
import X.C567770M8m;
import X.C567810M8q;
import X.InterfaceC567620M7x;
import X.InterfaceC567640M7z;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultBroadcastSource;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class DefaultBroadcastSource implements InterfaceC567620M7x<InterfaceC568000M9j> {
    public final InterfaceC567640M7z<InterfaceC568000M9j> LIZ;
    public final boolean LIZIZ;
    public final C0M9W LIZJ;
    public volatile InterfaceC568000M9j[] LIZLLL;
    public final AtomicBoolean LJ;
    public final PublishSubject<Unit> LJFF;
    public final AbstractC1633080sUR<Unit> LJI;

    @Override // X.InterfaceC567620M7x
    public final boolean hasNext() {
        return this.LIZ.hasNext();
    }

    @Override // X.InterfaceC567620M7x
    public final Single<List<InterfaceC568000M9j>> LIZ(C567770M8m req) {
        Intrinsics.checkNotNullParameter(req, "req");
        if (this.LIZIZ) {
            return LIZIZ(req);
        }
        return this.LIZ.next(req.LIZIZ);
    }

    public final Single<List<InterfaceC568000M9j>> LIZIZ(final C567770M8m c567770M8m) {
        C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumKit DefaultBroadcastSource ");
        sb.append(c567770M8m.LIZ);
        sb.append(" - ");
        sb.append(c567770M8m.LIZIZ);
        c0i35LIZIZ.i(StringBuilderCache.release(sb));
        if (!C567810M8q.LIZ(c567770M8m) && this.LIZLLL.length >= c567770M8m.LIZ + c567770M8m.LIZIZ) {
            Single<List<InterfaceC568000M9j>> singleCreate = Single.create(new SingleOnSubscribe(this) { // from class: X.0M9Q
                public final /* synthetic */ DefaultBroadcastSource LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<List<InterfaceC568000M9j>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    InterfaceC568000M9j[] interfaceC568000M9jArr = new InterfaceC568000M9j[c567770M8m.LIZIZ];
                    InterfaceC568000M9j[] interfaceC568000M9jArr2 = this.LIZIZ.LIZLLL;
                    C567770M8m c567770M8m2 = c567770M8m;
                    System.arraycopy(interfaceC568000M9jArr2, c567770M8m2.LIZ, interfaceC568000M9jArr, 0, c567770M8m2.LIZIZ);
                    emitter.onSuccess(ArraysKt___ArraysKt.toList(interfaceC568000M9jArr));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            return singleCreate;
        }
        if (!this.LIZ.hasNext() && !this.LJ.get()) {
            Single<List<InterfaceC568000M9j>> singleCreate2 = Single.create(new SingleOnSubscribe() { // from class: X.0M9R
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<List<InterfaceC568000M9j>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    int length = this.LIZ.LIZLLL.length - c567770M8m.LIZ;
                    InterfaceC568000M9j[] interfaceC568000M9jArr = new InterfaceC568000M9j[length];
                    System.arraycopy(this.LIZ.LIZLLL, c567770M8m.LIZ, interfaceC568000M9jArr, 0, length);
                    emitter.onSuccess(ArraysKt___ArraysKt.toList(interfaceC568000M9jArr));
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate2, "create(...)");
            return singleCreate2;
        }
        if (this.LJ.get()) {
            Single singleFlatMap = this.LJI.take(1L).singleOrError().flatMap(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(this, c567770M8m, 8), 3));
            Intrinsics.checkNotNull(singleFlatMap);
            return singleFlatMap;
        }
        this.LJ.set(true);
        Single<R> map = this.LIZ.next(RangesKt___RangesKt.coerceAtMost(this.LIZJ.nextIndex(), (c567770M8m.LIZ + c567770M8m.LIZIZ) - this.LIZLLL.length)).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(this, 28), 3));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Single<List<InterfaceC568000M9j>> singleFlatMap2 = map.flatMap(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(this, c567770M8m, 9), 3));
        Intrinsics.checkNotNull(singleFlatMap2);
        return singleFlatMap2;
    }

    public DefaultBroadcastSource(InterfaceC567640M7z<InterfaceC568000M9j> materialIterator, boolean z, C0M9W indexer) {
        Intrinsics.checkNotNullParameter(materialIterator, "materialIterator");
        Intrinsics.checkNotNullParameter(indexer, "indexer");
        this.LIZ = materialIterator;
        this.LIZIZ = z;
        this.LIZJ = indexer;
        this.LIZLLL = new InterfaceC568000M9j[0];
        this.LJ = new AtomicBoolean(false);
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        AbstractC1633080sUR<Unit> serialized = publishSubjectCreate.toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        this.LJI = serialized;
    }
}
