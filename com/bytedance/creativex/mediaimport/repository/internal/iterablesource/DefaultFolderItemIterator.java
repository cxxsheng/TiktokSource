package com.bytedance.creativex.mediaimport.repository.internal.iterablesource;

import X.C0IFC;
import X.C0M7H;
import X.C0M99;
import X.C0X2I;
import X.C567520M7n;
import X.C567720M8h;
import X.C567770M8m;
import X.C567780M8n;
import X.C567810M8q;
import X.InterfaceC546960LQl;
import X.InterfaceC567540M7p;
import X.InterfaceC567620M7x;
import X.InterfaceC567750M8k;
import X.InterfaceC567760M8l;
import X.InterfaceC567820M8r;
import X.InterfaceC567830M8s;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.internal.cache.DefaultMaterialItemDisposableIterator;
import com.bytedance.creativex.mediaimport.repository.internal.main.CategoryItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.main.FolderItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.strategy.CategoryStrategyWrapper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultFolderItemIterator extends AbstractGroupByIterator<IFolderItem, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> {
    public final InterfaceC567620M7x<InterfaceC568000M9j> f;
    public final InterfaceC567830M8s g;
    public final InterfaceC567760M8l h;
    public final InterfaceC567820M8r i;
    public final Map<C567520M7n, FolderItemInternal> j;
    public final Map<InterfaceC546960LQl, C567720M8h> k;
    public final ReentrantLock l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7474m;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator, X.C0M8W
    public final InterfaceC567540M7p LIZJ() {
        return (InterfaceC567540M7p) this.f7474m.getValue();
    }

    public final void LJ() {
        Collection<GroupItemInternal> collectionValues;
        this.l.lock();
        for (FolderItemInternal folderItemInternal : this.j.values()) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.k).entrySet()) {
                Object key = entry.getKey();
                C567720M8h c567720M8h = (C567720M8h) entry.getValue();
                CategoryItemInternal categoryItemInternal = (CategoryItemInternal) ((LinkedHashMap) folderItemInternal.d).get(key);
                if (categoryItemInternal != null) {
                    List<? extends InterfaceC568000M9j> list = CollectionsKt___CollectionsKt.toList(categoryItemInternal.d);
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    categoryItemInternal.e = list;
                    Map map = (Map) ((LinkedHashMap) categoryItemInternal.c).get(c567720M8h.LIZ);
                    if (map != null && (collectionValues = map.values()) != null) {
                        for (GroupItemInternal groupItemInternal : collectionValues) {
                            List<? extends InterfaceC568000M9j> list2 = CollectionsKt___CollectionsKt.toList(groupItemInternal.c);
                            Intrinsics.checkNotNullParameter(list2, "<set-?>");
                            groupItemInternal.d = list2;
                        }
                    }
                }
            }
        }
        this.l.unlock();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator, X.C0M8W
    public final Single<? extends List<IFolderItem>> LIZIZ(final List<? extends InterfaceC568000M9j> materialList) {
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        if (materialList.isEmpty()) {
            Single<? extends List<IFolderItem>> singleNever = Single.never();
            Intrinsics.checkNotNullExpressionValue(singleNever, "never(...)");
            return singleNever;
        }
        Single<? extends List<IFolderItem>> singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultFolderItemIterator$partialRefresh$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<List<FolderItemInternal>> emitter) {
                Object obj;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                this.LIZ.l.lock();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DefaultFolderItemIterator defaultFolderItemIterator = this.LIZ;
                Map<C567520M7n, FolderItemInternal> map = defaultFolderItemIterator.j;
                List<InterfaceC568000M9j> list = materialList;
                for (Map.Entry<C567520M7n, FolderItemInternal> entry : map.entrySet()) {
                    C567520M7n key = entry.getKey();
                    FolderItemInternal value = entry.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (T t2 : list) {
                        if (defaultFolderItemIterator.i.LIZJ((InterfaceC568000M9j) t2).contains(key)) {
                            arrayList.add(t2);
                        }
                    }
                    for (Map.Entry entry2 : ((ConcurrentHashMap) defaultFolderItemIterator.k).entrySet()) {
                        Object key2 = entry2.getKey();
                        C567720M8h c567720M8h = (C567720M8h) entry2.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (defaultFolderItemIterator.h.LIZJ((InterfaceC568000M9j) next).contains(key2)) {
                                arrayList2.add(next);
                            }
                        }
                        CategoryItemInternal categoryItemInternal = (CategoryItemInternal) ((LinkedHashMap) value.d).get(key2);
                        if (categoryItemInternal != null) {
                            List<Class<? extends InterfaceC567750M8k>> list2 = c567720M8h.LIZIZ;
                            ArrayList arrayList3 = new ArrayList();
                            for (T t3 : list2) {
                                if (!Intrinsics.areEqual(t3, c567720M8h.LIZ)) {
                                    arrayList3.add(t3);
                                }
                            }
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                Map map2 = (Map) ((LinkedHashMap) categoryItemInternal.c).get(it2.next());
                                if (map2 != null) {
                                    map2.clear();
                                }
                            }
                            Map<Class<? extends InterfaceC567750M8k>, Map<C567780M8n, GroupItemInternal>> map3 = categoryItemInternal.c;
                            Class<? extends InterfaceC567750M8k> cls = c567720M8h.LIZ;
                            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map3;
                            Object linkedHashMap3 = linkedHashMap2.get(cls);
                            if (linkedHashMap3 == null) {
                                Comparator<C567780M8n> comparator = defaultFolderItemIterator.g.LIZ(c567720M8h.LIZ).getComparator();
                                if (comparator == null || (linkedHashMap3 = MapsKt__MapsJVMKt.sortedMapOf(comparator, new Pair[0])) == null) {
                                    linkedHashMap3 = new LinkedHashMap();
                                }
                                linkedHashMap2.put(cls, linkedHashMap3);
                            }
                            Map map4 = (Map) linkedHashMap3;
                            Collection<GroupItemInternal> collectionValues = map4.values();
                            if (collectionValues.isEmpty()) {
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    InterfaceC568000M9j interfaceC568000M9j = (InterfaceC568000M9j) it3.next();
                                    if (defaultFolderItemIterator.h.LIZJ(interfaceC568000M9j).contains(key2)) {
                                        obj = key2;
                                        IteratorFunctionsKt.LIZ(interfaceC568000M9j, defaultFolderItemIterator.g.LIZ(c567720M8h.LIZ), new ALambdaS897S0100000_13(map4, (Map<C567780M8n, GroupItemInternal>) 29), c567720M8h.LIZ, key, obj, linkedHashMap, (DefaultFolderItemIterator$partialRefresh$1$1$1$1$3$2) new Function4<C567520M7n, InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>, C567780M8n, C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n>>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultFolderItemIterator$partialRefresh$1$1$1$1$3$2
                                            @Override // kotlin.jvm.functions.Function4
                                            public /* bridge */ /* synthetic */ C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n> invoke(C567520M7n c567520M7n, InterfaceC546960LQl interfaceC546960LQl, Class<? extends InterfaceC567750M8k> cls2, C567780M8n c567780M8n) {
                                                C567520M7n folderKeySame = c567520M7n;
                                                InterfaceC546960LQl categoryType = interfaceC546960LQl;
                                                Class<? extends InterfaceC567750M8k> groupStrategyClazz = cls2;
                                                C567780M8n groupKey = c567780M8n;
                                                Intrinsics.checkNotNullParameter(folderKeySame, "folderKeySame");
                                                Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                                                Intrinsics.checkNotNullParameter(groupStrategyClazz, "groupStrategyClazz");
                                                Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                                                return new C0X2I<>(folderKeySame, categoryType, groupStrategyClazz, groupKey);
                                            }
                                        });
                                    } else {
                                        obj = key2;
                                    }
                                    key2 = obj;
                                }
                            } else {
                                for (GroupItemInternal groupItemInternal : collectionValues) {
                                    List<InterfaceC568000M9j> list3 = groupItemInternal.c;
                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                    CollectionsKt.toCollection(list3, linkedHashSet);
                                    LinkedHashSet linkedHashSet2 = linkedHashSet;
                                    Set setIntersect = CollectionsKt___CollectionsKt.intersect(linkedHashSet2, CollectionsKt___CollectionsKt.toSet(arrayList));
                                    ArrayList arrayList4 = new ArrayList();
                                    for (T t4 : setIntersect) {
                                        if (!defaultFolderItemIterator.h.LIZJ((InterfaceC568000M9j) t4).contains(key2)) {
                                            arrayList4.add(t4);
                                        }
                                    }
                                    linkedHashSet2.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList4));
                                    Iterator it4 = arrayList2.iterator();
                                    while (it4.hasNext()) {
                                        InterfaceC568000M9j interfaceC568000M9j2 = (InterfaceC568000M9j) it4.next();
                                        if (!linkedHashSet2.contains(interfaceC568000M9j2)) {
                                            IteratorFunctionsKt.LIZ(interfaceC568000M9j2, defaultFolderItemIterator.g.LIZ(c567720M8h.LIZ), new ALambdaS897S0100000_13(map4, (Map<C567780M8n, GroupItemInternal>) 30), c567720M8h.LIZ, key, key2, linkedHashMap, (DefaultFolderItemIterator$partialRefresh$1$1$1$1$4$1$2) new Function4<C567520M7n, InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>, C567780M8n, C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n>>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultFolderItemIterator$partialRefresh$1$1$1$1$4$1$2
                                                @Override // kotlin.jvm.functions.Function4
                                                public /* bridge */ /* synthetic */ C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n> invoke(C567520M7n c567520M7n, InterfaceC546960LQl interfaceC546960LQl, Class<? extends InterfaceC567750M8k> cls2, C567780M8n c567780M8n) {
                                                    C567520M7n folderKeySame = c567520M7n;
                                                    InterfaceC546960LQl categoryType = interfaceC546960LQl;
                                                    Class<? extends InterfaceC567750M8k> groupStrategyClazz = cls2;
                                                    C567780M8n groupKey = c567780M8n;
                                                    Intrinsics.checkNotNullParameter(folderKeySame, "folderKeySame");
                                                    Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                                                    Intrinsics.checkNotNullParameter(groupStrategyClazz, "groupStrategyClazz");
                                                    Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                                                    return new C0X2I<>(folderKeySame, categoryType, groupStrategyClazz, groupKey);
                                                }
                                            });
                                        }
                                    }
                                    ((ArrayList) groupItemInternal.c).clear();
                                    ((ArrayList) groupItemInternal.c).addAll(linkedHashSet2);
                                }
                            }
                        }
                    }
                }
                DefaultFolderItemIterator defaultFolderItemIterator2 = this.LIZ;
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    C0X2I c0x2i = (C0X2I) entry3.getKey();
                    GroupItemInternal groupItemInternal2 = (GroupItemInternal) entry3.getValue();
                    Comparator<InterfaceC568000M9j> comparatorLIZ = defaultFolderItemIterator2.g.LIZ((Class) c0x2i.LIZJ).LIZ((C567780M8n) c0x2i.LIZLLL);
                    if (comparatorLIZ != null) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(groupItemInternal2.c, comparatorLIZ);
                    }
                }
                this.LIZ.LJ();
                this.LIZ.l.unlock();
                emitter.onSuccess(CollectionsKt___CollectionsKt.toList(this.LIZ.j.values()));
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        Observable<List<InterfaceC568000M9j>> observable;
        Single<List<InterfaceC568000M9j>> next;
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        C0IFC c0ifc = (C0IFC) req.getSecond();
        if (!c0ifc.LIZIZ) {
            LJ();
            Observable observableJust = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, false), TuplesKt.to(CollectionsKt___CollectionsKt.toList(this.j.values()), Unit.INSTANCE)));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        if (!LIZJ().isRequestingOrCacheRequesting() && !LIZJ().idleToRequesting() && LIZJ().cacheIdleToCacheRequesting()) {
            DefaultMaterialItemDisposableIterator defaultMaterialItemDisposableIteratorLIZ = C0M7H.LIZ.LIZ();
            if (defaultMaterialItemDisposableIteratorLIZ == null || (next = defaultMaterialItemDisposableIteratorLIZ.next(0)) == null || (observable = next.toObservable()) == null) {
                observable = this.f.LIZ(new C567770M8m(c0ifc.LIZ, iIntValue)).toObservable();
                LIZJ().cacheRequestingToRequesting();
            }
            Intrinsics.checkNotNull(observable);
        } else {
            observable = this.f.LIZ(new C567770M8m(c0ifc.LIZ, iIntValue)).toObservable();
            if (LIZJ().cacheRequestingToRequesting()) {
                this.j.clear();
            }
            Intrinsics.checkNotNull(observable);
        }
        Observable<R> map = observable.map(new AFunctionS446S0100000_13(new ALambdaS486S0200000_13(this, c0ifc, 10), 4));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultFolderItemIterator(DefaultBroadcastSource broadcastSource, InterfaceC567830M8s groupStrategyProvider, CategoryStrategyWrapper categoryStrategy, InterfaceC567820M8r folderStrategy, Map processorProvider) {
        Map<C567520M7n, FolderItemInternal> mapSortedMapOf;
        C0IFC startCursor = C567810M8q.LIZIZ;
        Intrinsics.checkNotNullParameter(broadcastSource, "broadcastSource");
        Intrinsics.checkNotNullParameter(groupStrategyProvider, "groupStrategyProvider");
        Intrinsics.checkNotNullParameter(categoryStrategy, "categoryStrategy");
        Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
        Intrinsics.checkNotNullParameter(processorProvider, "processorProvider");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        super(broadcastSource, processorProvider, startCursor);
        this.f = broadcastSource;
        this.g = groupStrategyProvider;
        this.h = categoryStrategy;
        this.i = folderStrategy;
        Comparator<C567520M7n> comparator = folderStrategy.getComparator();
        this.j = (comparator == null || (mapSortedMapOf = MapsKt__MapsJVMKt.sortedMapOf(comparator, new Pair[0])) == null) ? new LinkedHashMap<>() : mapSortedMapOf;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<C0M99> listW1 = categoryStrategy.w1();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listW1, 10));
        Iterator<T> it = listW1.iterator();
        while (it.hasNext()) {
            arrayList.add(((C0M99) it.next()).LIZ());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Class cls = (Class) this.h.x1().invoke(next);
            concurrentHashMap.put(next, new C567720M8h(cls, CollectionsKt__CollectionsKt.mutableListOf(cls)));
        }
        this.k = concurrentHashMap;
        this.l = new ReentrantLock();
        this.f7474m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(116));
    }
}
