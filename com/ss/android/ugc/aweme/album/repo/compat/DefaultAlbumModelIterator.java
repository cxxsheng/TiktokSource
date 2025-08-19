package com.ss.android.ugc.aweme.album.repo.compat;

import X.C099G;
import X.C0IFC;
import X.C1G59;
import X.C418110GKw;
import X.C567520M7n;
import X.C567570M7s;
import X.C567580M7t;
import X.C567770M8m;
import X.InterfaceC546960LQl;
import X.InterfaceC567510M7m;
import X.InterfaceC567540M7p;
import X.InterfaceC567560M7r;
import X.InterfaceC567620M7x;
import X.InterfaceC567750M8k;
import X.InterfaceC567760M8l;
import X.InterfaceC567820M8r;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.creativex.mediaimport.repository.internal.cache.DefaultMaterialItemDisposableIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.MediaItemUtilsKt;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultAlbumModelIterator extends AbstractGroupByIterator<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> implements InterfaceC567560M7r {
    public final InterfaceC567620M7x<InterfaceC568000M9j> f;
    public final InterfaceC567760M8l g;
    public final InterfaceC567820M8r h;
    public final Lazy i;
    public final Map<C567520M7n, C099G> j;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator, X.C0M8W
    public final InterfaceC567540M7p LIZJ() {
        return (InterfaceC567540M7p) this.i.getValue();
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        Observable<List<InterfaceC568000M9j>> observable;
        Single<List<InterfaceC568000M9j>> next;
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        final C0IFC c0ifc = (C0IFC) req.getSecond();
        boolean z = c0ifc.LIZIZ;
        if (!z) {
            Observable observableJust = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, z), TuplesKt.to(CollectionsKt___CollectionsKt.toList(this.j.values()), Unit.INSTANCE)));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        if (!LIZJ().isRequestingOrCacheRequesting() && !LIZJ().idleToRequesting() && LIZJ().cacheIdleToCacheRequesting()) {
            C567570M7s c567570M7s = C567570M7s.LIZ;
            c567570M7s.getClass();
            if (((ArrayList) C567570M7s.LIZIZ).isEmpty() || (next = new DefaultMaterialItemDisposableIterator(new CompatMaterialItemCache$asCacheIterator$1(c567570M7s)).next(0)) == null || (observable = next.toObservable()) == null) {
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
        Observable<R> map = observable.map(new AFunctionS446S0100000_13(new Function1<List<? extends InterfaceC568000M9j>, Pair<? extends C0IFC, ? extends Pair<? extends List<? extends C099G>, ? extends Unit>>>() { // from class: com.ss.android.ugc.aweme.album.repo.compat.DefaultAlbumModelIterator$requestActual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends C0IFC, ? extends Pair<? extends List<? extends C099G>, ? extends Unit>> invoke(List<? extends InterfaceC568000M9j> list) {
                List arrayList;
                List<? extends InterfaceC568000M9j> materialList = list;
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC567510M7m interfaceC567510M7m = this.this$0.e;
                if (interfaceC567510M7m != null) {
                    interfaceC567510M7m.LJI(materialList.size(), true);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DefaultAlbumModelIterator defaultAlbumModelIterator = this.this$0;
                for (InterfaceC568000M9j interfaceC568000M9j : materialList) {
                    Intrinsics.checkNotNull(interfaceC568000M9j, "null cannot be cast to non-null type com.bytedance.creativex.mediaimport.repository.api.IMediaItem");
                    MyMediaModel myMediaModelLIZLLL = MediaItemUtilsKt.LIZLLL((IMediaItem) interfaceC568000M9j);
                    for (C567520M7n c567520M7n : defaultAlbumModelIterator.h.LIZJ(interfaceC568000M9j)) {
                        Map<C567520M7n, C099G> map2 = defaultAlbumModelIterator.j;
                        C099G c099g = map2.get(c567520M7n);
                        if (c099g == null) {
                            c099g = new C099G();
                            c099g.LIZ = c567520M7n.LIZ;
                            map2.put(c567520M7n, c099g);
                        }
                        C099G c099g2 = c099g;
                        for (Object obj : defaultAlbumModelIterator.g.LIZJ(interfaceC568000M9j)) {
                            if (obj == BuiltInMaterialType.ALL) {
                                arrayList = c099g2.LIZIZ;
                            } else if (obj == BuiltInMaterialType.VIDEO) {
                                arrayList = c099g2.LIZLLL;
                            } else if (obj == BuiltInMaterialType.IMAGE) {
                                arrayList = c099g2.LIZJ;
                            } else {
                                arrayList = new ArrayList();
                            }
                            Intrinsics.checkNotNull(arrayList);
                            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
                            if (objLastOrNull != null) {
                                int iCompare = C567580M7t.LIZ.compare(myMediaModelLIZLLL, objLastOrNull);
                                Pair pair = new Pair(c567520M7n, obj);
                                if (iCompare < 0) {
                                    linkedHashMap.put(pair, arrayList);
                                }
                            }
                            arrayList.add(myMediaModelLIZLLL);
                        }
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith((List) ((Map.Entry) it.next()).getValue(), C567580M7t.LIZ);
                }
                InterfaceC567510M7m interfaceC567510M7m2 = this.this$0.e;
                if (interfaceC567510M7m2 != null) {
                    interfaceC567510M7m2.LJI(materialList.size(), false);
                }
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestActual map cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms");
                C1G59.LJIILJJIL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
                return TuplesKt.to(new C0IFC(c0ifc.LIZ + materialList.size(), this.this$0.f.hasNext()), TuplesKt.to(CollectionsKt___CollectionsKt.toList(this.this$0.j.values()), Unit.INSTANCE));
            }
        }, 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    public DefaultAlbumModelIterator(InterfaceC567620M7x broadcastSource, InterfaceC567760M8l categoryStrategy, InterfaceC567820M8r folderStrategy, Map processorProvider) {
        Map<C567520M7n, C099G> linkedHashMap;
        C0IFC c0ifc = new C0IFC(0, true);
        Intrinsics.checkNotNullParameter(broadcastSource, "broadcastSource");
        Intrinsics.checkNotNullParameter(categoryStrategy, "categoryStrategy");
        Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
        Intrinsics.checkNotNullParameter(processorProvider, "processorProvider");
        super(broadcastSource, processorProvider, c0ifc);
        this.f = broadcastSource;
        this.g = categoryStrategy;
        this.h = folderStrategy;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(368));
        Comparator<C567520M7n> comparator = folderStrategy.getComparator();
        if (comparator != null) {
            linkedHashMap = new TreeMap<>(comparator);
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.j = linkedHashMap;
    }
}
