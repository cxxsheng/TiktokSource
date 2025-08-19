package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0IFC;
import X.C567770M8m;
import X.C567780M8n;
import X.C567810M8q;
import X.InterfaceC567510M7m;
import X.InterfaceC567620M7x;
import X.InterfaceC567750M8k;
import X.InterfaceC567830M8s;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultGroupItemIterator extends AbstractGroupByIterator<IGroupItem, Class<? extends InterfaceC567750M8k>> {
    public final InterfaceC567620M7x<InterfaceC568000M9j> f;
    public final InterfaceC567830M8s g;
    public final Map<Class<? extends InterfaceC567750M8k>, List<InterfaceC568000M9j>> h;
    public final Map<Class<? extends InterfaceC567750M8k>, Map<C567780M8n, GroupItemInternal>> i;
    public final AtomicReference<Class<? extends InterfaceC567750M8k>> j;
    public final ReentrantLock k;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        List listEmptyList;
        Collection collectionValues;
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        final C0IFC c0ifc = (C0IFC) req.getSecond();
        boolean z = c0ifc.LIZIZ;
        if (!z) {
            C0IFC c0ifc2 = new C0IFC(c0ifc.LIZ, z);
            Map map = (Map) ((LinkedHashMap) this.i).get(this.j.get());
            if (map == null || (collectionValues = map.values()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Observable observableJust = Observable.just(TuplesKt.to(c0ifc2, TuplesKt.to(listEmptyList, Unit.INSTANCE)));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        final Class<? extends InterfaceC567750M8k> cls = this.j.get();
        Observable<R> map2 = this.f.LIZ(new C567770M8m(c0ifc.LIZ, iIntValue)).toObservable().map(new AFunctionS446S0100000_13(new Function1<List<? extends InterfaceC568000M9j>, Pair<? extends C0IFC, ? extends Pair<? extends List<? extends IGroupItem>, ? extends Unit>>>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultGroupItemIterator$requestActual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends C0IFC, ? extends Pair<? extends List<? extends IGroupItem>, ? extends Unit>> invoke(List<? extends InterfaceC568000M9j> list) {
                List listEmptyList2;
                Collection collectionValues2;
                Collection<GroupItemInternal> collectionValues3;
                List<? extends InterfaceC568000M9j> materialList = list;
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                InterfaceC567510M7m interfaceC567510M7m = this.this$0.e;
                if (interfaceC567510M7m != null) {
                    interfaceC567510M7m.LJI(materialList.size(), true);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DefaultGroupItemIterator defaultGroupItemIterator = this.this$0;
                for (InterfaceC568000M9j interfaceC568000M9j : materialList) {
                    defaultGroupItemIterator.k.lock();
                    for (Map.Entry entry : ((LinkedHashMap) defaultGroupItemIterator.i).entrySet()) {
                        Class<? extends InterfaceC567750M8k> cls2 = (Class) entry.getKey();
                        Map map3 = (Map) entry.getValue();
                        InterfaceC567750M8k interfaceC567750M8kLIZ = defaultGroupItemIterator.g.LIZ(cls2);
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) defaultGroupItemIterator.h;
                        Object arrayList = linkedHashMap2.get(cls2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap2.put(cls2, arrayList);
                        }
                        ((List) arrayList).add(interfaceC568000M9j);
                        IteratorFunctionsKt.LIZ(interfaceC568000M9j, interfaceC567750M8kLIZ, new ALambdaS897S0100000_13(map3, (Map<C567780M8n, GroupItemInternal>) 31), cls2, null, null, linkedHashMap, (DefaultGroupItemIterator$addToGroup$4) new Function4() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultGroupItemIterator$addToGroup$4
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                Class groupStrategyClazzAnother = (Class) obj3;
                                C567780M8n groupKey = (C567780M8n) obj4;
                                Intrinsics.checkNotNullParameter(groupStrategyClazzAnother, "groupStrategyClazzAnother");
                                Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                                return new Pair(groupStrategyClazzAnother, groupKey);
                            }
                        });
                    }
                    defaultGroupItemIterator.k.unlock();
                }
                DefaultGroupItemIterator defaultGroupItemIterator2 = this.this$0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Pair pair = (Pair) entry2.getKey();
                    GroupItemInternal groupItemInternal = (GroupItemInternal) entry2.getValue();
                    Comparator<InterfaceC568000M9j> comparatorLIZ = defaultGroupItemIterator2.g.LIZ((Class) pair.getFirst()).LIZ((C567780M8n) pair.getSecond());
                    if (comparatorLIZ != null) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(groupItemInternal.c, comparatorLIZ);
                    }
                }
                DefaultGroupItemIterator defaultGroupItemIterator3 = this.this$0;
                Map map4 = (Map) ((LinkedHashMap) defaultGroupItemIterator3.i).get(defaultGroupItemIterator3.j.get());
                if (map4 != null && (collectionValues3 = map4.values()) != null) {
                    for (GroupItemInternal groupItemInternal2 : collectionValues3) {
                        List<? extends InterfaceC568000M9j> list2 = CollectionsKt___CollectionsKt.toList(groupItemInternal2.c);
                        Intrinsics.checkNotNullParameter(list2, "<set-?>");
                        groupItemInternal2.d = list2;
                    }
                }
                InterfaceC567510M7m interfaceC567510M7m2 = this.this$0.e;
                if (interfaceC567510M7m2 != null) {
                    interfaceC567510M7m2.LJI(materialList.size(), false);
                }
                C0IFC c0ifc3 = new C0IFC(c0ifc.LIZ + materialList.size(), this.this$0.f.hasNext());
                Map map5 = (Map) ((LinkedHashMap) this.this$0.i).get(cls);
                if (map5 == null || (collectionValues2 = map5.values()) == null || (listEmptyList2 = CollectionsKt___CollectionsKt.toList(collectionValues2)) == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                return TuplesKt.to(c0ifc3, TuplesKt.to(listEmptyList2, Unit.INSTANCE));
            }
        }, 5));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultGroupItemIterator(DefaultBroadcastSource broadcastSource, InterfaceC567830M8s groupStrategyProvider, Class initialGroupStrategyClazz, Map processorProvider) {
        Map mapSortedMapOf;
        C0IFC startCursor = C567810M8q.LIZIZ;
        Intrinsics.checkNotNullParameter(broadcastSource, "broadcastSource");
        Intrinsics.checkNotNullParameter(groupStrategyProvider, "groupStrategyProvider");
        Intrinsics.checkNotNullParameter(initialGroupStrategyClazz, "initialGroupStrategyClazz");
        Intrinsics.checkNotNullParameter(processorProvider, "processorProvider");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        super(broadcastSource, processorProvider, startCursor);
        this.f = broadcastSource;
        this.g = groupStrategyProvider;
        this.h = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Comparator<C567780M8n> comparator = groupStrategyProvider.LIZ(initialGroupStrategyClazz).getComparator();
        linkedHashMap.put(initialGroupStrategyClazz, (comparator == null || (mapSortedMapOf = MapsKt__MapsJVMKt.sortedMapOf(comparator, new Pair[0])) == null) ? new LinkedHashMap() : mapSortedMapOf);
        this.i = linkedHashMap;
        this.j = new AtomicReference<>(initialGroupStrategyClazz);
        this.k = new ReentrantLock();
    }
}
