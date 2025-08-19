package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0I35;
import X.C0IFC;
import X.C0M96;
import X.C0M9F;
import X.C0M9G;
import X.C0M9H;
import X.C0M9X;
import X.C567770M8m;
import X.C567810M8q;
import X.InterfaceC567640M7z;
import X.InterfaceC568000M9j;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0500000_13;
import kotlin.jvm.internal.ALambdaS65S0201000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class DefaultMaterialItemCombinedIterator extends AbstractMaterialIterator<InterfaceC568000M9j, C0IFC, Unit> implements InterfaceC567640M7z<InterfaceC568000M9j> {
    public final List<C0M96<InterfaceC568000M9j, C0IFC>> c;
    public final List<C567770M8m> d;
    public final int e;
    public final List<AtomicReference<C0IFC>> f;
    public C0M9F g;
    public final Object h;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return ((C0IFC) this.a.get()).LIZIZ;
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        C0IFC c0ifc = (C0IFC) req.getSecond();
        if (this.c.isEmpty()) {
            Observable observableJust = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, false), TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE)));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        List<C567770M8m> list = this.d;
        List<AtomicReference<C0IFC>> list2 = this.f;
        if ((!list.isEmpty()) && list.size() == ((ArrayList) list2).size()) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C567770M8m c567770M8m = list.get(i);
                Object obj = ((AtomicReference) ((ArrayList) list2).get(i)).get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (!IteratorFunctionsKt.LIZJ(c567770M8m, (C0IFC) obj)) {
                    arrayList.add(new C0M9H(i, 0));
                }
            }
            if (arrayList.isEmpty()) {
                Observable observableJust2 = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, false), TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE)));
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                return observableJust2;
            }
            C0M9F c0m9f = this.g;
            if (c0m9f != null) {
                c0m9f.LIZJ(0, true);
            }
            Observable observableDoOnNext = LJFF(RangesKt___RangesKt.coerceAtLeast(iIntValue, -1), c0ifc, CollectionsKt__CollectionsKt.emptyList(), arrayList).doOnNext(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 32), 8));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            return observableDoOnNext;
        }
        "rangeList.size is not equal to cursorList.size".toString();
        throw new IllegalArgumentException("rangeList.size is not equal to cursorList.size");
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultMaterialItemCombinedIterator(List fetcherList, List fetcherRangeList, int i) {
        C0IFC startCursor = C567810M8q.LIZIZ;
        Intrinsics.checkNotNullParameter(fetcherList, "fetcherList");
        Intrinsics.checkNotNullParameter(fetcherRangeList, "fetcherRangeList");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        super(startCursor);
        this.c = fetcherList;
        this.d = fetcherRangeList;
        this.e = i;
        int size = fetcherRangeList.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            AtomicReference atomicReference = new AtomicReference();
            atomicReference.set(new C0IFC(this.d.get(i2).LIZ, true));
            arrayList.add(atomicReference);
        }
        this.f = arrayList;
        this.h = new Object();
    }

    public final int[] LJ(List<C0M9G> list, int[] iArr, int i) {
        if (i == -1) {
            ArraysKt___ArraysJvmKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
            return iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        int size = i / arrayList2.size();
        int size2 = i % arrayList2.size();
        for (C0M9G c0m9g : list) {
            int i2 = c0m9g.LIZ;
            C0IFC c0ifc = c0m9g.LIZIZ;
            int i3 = c0m9g.LIZJ;
            C567770M8m c567770M8m = this.d.get(i2);
            if (C567810M8q.LIZ(c567770M8m)) {
                iArr[i3] = iArr[i3] + size2 + size;
            } else {
                int i4 = c567770M8m.LIZ + c567770M8m.LIZIZ;
                int i5 = c0ifc.LIZ;
                int i6 = i4 - i5;
                int i7 = size + size2;
                if (i6 >= i7) {
                    iArr[i3] = iArr[i3] + i7;
                    c0ifc = new C0IFC(i5 + i7, true);
                } else if (i6 >= size) {
                    iArr[i3] = iArr[i3] + i6;
                    size2 -= i6 - size;
                } else {
                    iArr[i3] = iArr[i3] + i6;
                    size2 += size - i6;
                }
            }
            size2 = 0;
            arrayList.add(new C0M9G(i2, c0ifc, i3));
        }
        if (size2 <= 0) {
            return iArr;
        }
        return LJ(list, iArr, size2);
    }

    public final Observable LJFF(int i, C0IFC c0ifc, List list, List list2) {
        ArrayList arrayList;
        synchronized (this.h) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                C0M9H c0m9h = (C0M9H) it.next();
                arrayList.add((C0IFC) ((AtomicReference) ((ArrayList) this.f).get(c0m9h.LIZ)).get());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int i5 = ((C0M9H) obj).LIZ;
            Object obj2 = ((AtomicReference) ((ArrayList) this.f).get(i5)).get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            arrayList2.add(new C0M9G(i5, (C0IFC) obj2, i3));
            i3 = i4;
        }
        int size = list2.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = 0;
        }
        int[] iArrLJ = LJ(arrayList2, iArr, i);
        C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumKit, MaterialCombinedIterator, count -> ");
        sb.append(i);
        sb.append(", fetchCountArray -> ");
        sb.append(ArraysKt___ArraysKt.toList(iArrLJ));
        c0i35LIZIZ.i(StringBuilderCache.release(sb));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj3 : list2) {
            int i7 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0M96 c0m96 = this.c.get(((C0M9H) obj3).LIZ);
            int i8 = iArrLJ[i2];
            Object obj4 = arrayList.get(i2);
            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
            arrayList3.add(c0m96.LIZ(i8, obj4).onErrorReturnItem(TuplesKt.to(arrayList.get(i2), CollectionsKt__CollectionsKt.emptyList())).subscribeOn(Schedulers.io()));
            i2 = i7;
        }
        Observable observableFlatMap = Observable.zip(arrayList3, new AFunctionS446S0100000_13(new ALambdaS26S0500000_13(c0ifc, (C0IFC) list, (List<? extends InterfaceC568000M9j>) list2, (List<C0M9H>) iArrLJ, (int[]) this, (DefaultMaterialItemCombinedIterator) 0), 6)).flatMap(new AFunctionS446S0100000_13(new ALambdaS65S0201000_13(i, (int) list, (List<? extends InterfaceC568000M9j>) this, (DefaultMaterialItemCombinedIterator) 1), 6));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
