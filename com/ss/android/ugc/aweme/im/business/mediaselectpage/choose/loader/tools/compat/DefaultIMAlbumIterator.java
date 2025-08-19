package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat;

import X.C0IFC;
import X.C0M7H;
import X.C567500M7l;
import X.C567520M7n;
import X.C567770M8m;
import X.InterfaceC546960LQl;
import X.InterfaceC567400M7b;
import X.InterfaceC567510M7m;
import X.InterfaceC567540M7p;
import X.InterfaceC567620M7x;
import X.InterfaceC567750M8k;
import X.InterfaceC567820M8r;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.internal.cache.DefaultMaterialItemDisposableIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;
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
public final class DefaultIMAlbumIterator extends AbstractGroupByIterator<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> implements InterfaceC567400M7b {
    public final InterfaceC567620M7x<InterfaceC568000M9j> f;
    public final InterfaceC567820M8r g;
    public final Lazy h;
    public final Map<C567520M7n, Pair<MediaAlbum2, List<MediaModel>>> i;
    public final ReentrantLock j;

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return this.f.hasNext();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.iterablesource.AbstractGroupByIterator, X.C0M8W
    public final InterfaceC567540M7p LIZJ() {
        return (InterfaceC567540M7p) this.h.getValue();
    }

    @Override // X.InterfaceC414060G5h
    public final Observable LIZ(Pair req) {
        Observable<List<InterfaceC568000M9j>> observable;
        Single<List<InterfaceC568000M9j>> next;
        Intrinsics.checkNotNullParameter(req, "req");
        int iIntValue = ((Number) req.getFirst()).intValue();
        final C0IFC c0ifc = (C0IFC) req.getSecond();
        if (!c0ifc.LIZIZ) {
            Observable observableJust = Observable.just(TuplesKt.to(new C0IFC(c0ifc.LIZ, false), TuplesKt.to(CollectionsKt___CollectionsKt.toList(this.i.values()), Unit.INSTANCE)));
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
                this.i.clear();
            }
            Intrinsics.checkNotNull(observable);
        }
        Observable<R> map = observable.map(new AFunctionS446S0100000_13(new Function1<List<? extends InterfaceC568000M9j>, Pair<? extends C0IFC, ? extends Pair<? extends List<? extends Pair<? extends MediaAlbum2, ? extends List<MediaModel>>>, ? extends Unit>>>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.DefaultIMAlbumIterator$requestActual$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends C0IFC, ? extends Pair<? extends List<? extends Pair<? extends MediaAlbum2, ? extends List<MediaModel>>>, ? extends Unit>> invoke(List<? extends InterfaceC568000M9j> list) {
                String str;
                String str2;
                List<? extends InterfaceC568000M9j> materialList = list;
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                InterfaceC567510M7m interfaceC567510M7m = this.this$0.e;
                if (interfaceC567510M7m != null) {
                    interfaceC567510M7m.LJI(materialList.size(), true);
                }
                this.this$0.j.lock();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                DefaultIMAlbumIterator defaultIMAlbumIterator = this.this$0;
                for (InterfaceC568000M9j interfaceC568000M9j : materialList) {
                    Intrinsics.checkNotNull(interfaceC568000M9j, "null cannot be cast to non-null type com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal");
                    MediaModel mediaModelLJII = ExtentionsKt.LJII((MediaItemInternal) interfaceC568000M9j);
                    for (C567520M7n c567520M7n : defaultIMAlbumIterator.g.LIZJ(interfaceC568000M9j)) {
                        Map<C567520M7n, Pair<MediaAlbum2, List<MediaModel>>> map2 = defaultIMAlbumIterator.i;
                        Pair<MediaAlbum2, List<MediaModel>> pair = map2.get(c567520M7n);
                        if (pair == null) {
                            boolean zAreEqual = Intrinsics.areEqual(c567520M7n.LIZIZ, "creativex:DEFAULT_ENTIRE_FOLDER");
                            MediaAlbum2 mediaAlbum2 = new MediaAlbum2();
                            if (zAreEqual) {
                                str = MediaAlbum2.i;
                            } else {
                                str = c567520M7n.LIZ;
                            }
                            mediaAlbum2.e = str;
                            if (zAreEqual) {
                                str2 = MediaAlbum2.h;
                            } else {
                                str2 = c567520M7n.LIZIZ;
                            }
                            mediaAlbum2.b = str2;
                            mediaAlbum2.f = 0L;
                            pair = TuplesKt.to(mediaAlbum2, new ArrayList());
                            map2.put(c567520M7n, pair);
                        }
                        Pair<MediaAlbum2, List<MediaModel>> pair2 = pair;
                        List<MediaModel> second = pair2.getSecond();
                        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) second);
                        if (objLastOrNull != null && C567500M7l.LIZ.compare(mediaModelLJII, objLastOrNull) < 0) {
                            linkedHashMap.put(c567520M7n, second);
                        }
                        second.add(mediaModelLJII);
                        ExtentionsKt.LIZIZ(pair2.getFirst(), second);
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith((List) ((Map.Entry) it.next()).getValue(), C567500M7l.LIZ);
                }
                this.this$0.j.unlock();
                InterfaceC567510M7m interfaceC567510M7m2 = this.this$0.e;
                if (interfaceC567510M7m2 != null) {
                    interfaceC567510M7m2.LJI(materialList.size(), false);
                }
                return TuplesKt.to(new C0IFC(c0ifc.LIZ + materialList.size(), this.this$0.f.hasNext()), TuplesKt.to(CollectionsKt___CollectionsKt.toList(this.this$0.i.values()), Unit.INSTANCE));
            }
        }, 22));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator
    public final boolean LIZLLL(C0IFC a, C0IFC b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a, b);
    }

    public DefaultIMAlbumIterator(InterfaceC567620M7x broadcastSource, InterfaceC567820M8r folderStrategy, Map processorProvider) {
        Map<C567520M7n, Pair<MediaAlbum2, List<MediaModel>>> linkedHashMap;
        C0IFC c0ifc = new C0IFC(0, true);
        Intrinsics.checkNotNullParameter(broadcastSource, "broadcastSource");
        Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
        Intrinsics.checkNotNullParameter(processorProvider, "processorProvider");
        super(broadcastSource, processorProvider, c0ifc);
        this.f = broadcastSource;
        this.g = folderStrategy;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(682));
        Comparator<C567520M7n> comparator = folderStrategy.getComparator();
        if (comparator != null) {
            linkedHashMap = new TreeMap<>(comparator);
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.i = linkedHashMap;
        this.j = new ReentrantLock();
    }
}
