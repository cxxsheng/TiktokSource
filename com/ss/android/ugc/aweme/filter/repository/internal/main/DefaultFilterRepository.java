package com.ss.android.ugc.aweme.filter.repository.internal.main;

import X.AbstractC1633080sUR;
import X.C0G4H;
import X.C0MAT;
import X.C0R7Z;
import X.C1365150lWI;
import X.C1368230lbG;
import X.C1368240lbH;
import X.C1368260lbJ;
import X.C1368280lbL;
import X.C1368300lbN;
import X.C1368330lbQ;
import X.C1368360lbT;
import X.C1368370lbU;
import X.C1368400lbX;
import X.C1368410lbY;
import X.C1368420lbZ;
import X.C1368750lc6;
import X.C1368780lc9;
import X.C1369650ldY;
import X.C1369680ldb;
import X.C350690DiC;
import X.C413780G4f;
import X.C567970M9g;
import X.InterfaceC1368210lbE;
import X.InterfaceC1368270lbK;
import X.InterfaceC1368380lbV;
import X.InterfaceC1368470lbe;
import X.InterfaceC1368480lbf;
import X.InterfaceC1368490lbg;
import X.InterfaceC1368570lbo;
import X.InterfaceC351220Dj3;
import X.InterfaceC699930RQu;
import Y.AActionS590S0100000_29;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.keyless.SingleDirectLruCache;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.repository.internal.FilterDownloadState;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS8S0111000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes24.dex */
public final class DefaultFilterRepository extends Repository implements InterfaceC1368210lbE {
    public final InterfaceC1368480lbf a;
    public final InterfaceC1368470lbe b;
    public final InterfaceC1368380lbV c;
    public final C0G4H d;
    public final InterfaceC1368490lbg e;
    public final InterfaceC1368270lbK f;
    public final boolean g;
    public final SingleDirectLruCache<C1368300lbN> h;
    public final BehaviorSubject<C1368260lbJ> i;
    public final C1369650ldY<Integer, C1368230lbG> j;
    public final BehaviorSubject<Map<Integer, C1368230lbG>> k;
    public final PublishSubject<C1365150lWI> l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference<Pair<Observable<C1368300lbN>, AbstractC1633080sUR<C1368300lbN>>> f10208m;
    public final Lazy n;
    public CompositeDisposable o;

    @Override // X.InterfaceC1368210lbE
    public final InterfaceC1368570lbo LJIJI() {
        return this.a;
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable LIZIZ() {
        return LJJIFFI(-1, false, true);
    }

    @Override // X.InterfaceC1368210lbE
    public final void LJIJJ() {
        this.b.cancelAllDownload();
    }

    @Override // X.InterfaceC1368210lbE
    public final C0R7Z LJIIL() {
        return (C0R7Z) this.n.getValue();
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable<C1368260lbJ> LJIILJJIL() {
        Observable<C1368260lbJ> observableHide = this.i.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable<C1365150lWI> LJIL() {
        Observable<C1365150lWI> observableHide = this.l.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<Map<Integer, C1368230lbG>> LJJIIJ() {
        Observable<Map<Integer, C1368230lbG>> observableHide = this.k.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1368210lbE
    public final void LJII() {
        CompositeDisposable compositeDisposable = this.o;
        compositeDisposable.dispose();
        compositeDisposable.clear();
        this.o = new CompositeDisposable();
        this.c.invalidate();
        this.b.cancelAllDownload();
        CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository.invalidateDataCache");
        this.h.clear();
        this.i.onNext(DataFunctionsKt.LIZ);
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0lbc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.j.clear();
                this.a.k.onNext(MapsKt__MapsKt.emptyMap());
            }
        });
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable<C1368230lbG> LIZ(C1368780lc9 filterData) {
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        return LJJ(filterData, true);
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable<C1368230lbG> LJIIZILJ(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        return LIZ(C1368750lc6.LIZIZ(filterBean));
    }

    @Override // X.InterfaceC1368210lbE
    public final Observable<C1368230lbG> LJIJ(C1368780lc9 filterData) {
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        return LJJ(filterData, false);
    }

    @Override // X.InterfaceC1368210lbE
    public final FilterState LIZLLL(int i) {
        FilterState filterState;
        C1368230lbG direct = this.j.getDirect(Integer.valueOf(i));
        if (direct == null || (filterState = direct.LIZIZ) == null) {
            return FilterState.FILTER_STATE_UNKNOWN;
        }
        return filterState;
    }

    public final void LJJI(List list) {
        FilterState filterState;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C1368230lbG direct = this.j.getDirect(Integer.valueOf(((C1368780lc9) obj).LIZ));
            if (direct == null || (filterState = direct.LIZIZ) == null) {
                filterState = FilterState.FILTER_STATE_UNKNOWN;
            }
            if (filterState != FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.b.LIZJ((C1368780lc9) it.next());
            }
        }
    }

    public final C1368230lbG LJJIII(C1368410lbY c1368410lbY) {
        FilterDownloadState filterDownloadState = c1368410lbY.LIZ;
        if (filterDownloadState != FilterDownloadState.PENDING && filterDownloadState != FilterDownloadState.START) {
            if (filterDownloadState == FilterDownloadState.SUCCESS) {
                C1368280lbL c1368280lbLLIZJ = c1368410lbY.LIZJ;
                if (c1368280lbLLIZJ == null) {
                    this.c.LIZ(c1368410lbY.LIZIZ);
                    c1368280lbLLIZJ = this.a.LIZJ(c1368410lbY.LIZIZ.LIZ);
                }
                return new C1368230lbG(c1368410lbY.LIZIZ.LIZ, FilterState.FILTER_STATE_DOWNLOAD_SUCCESS, c1368280lbLLIZJ.LIZ, c1368280lbLLIZJ.LIZIZ);
            }
            if (filterDownloadState == FilterDownloadState.FAILED) {
                return new C1368230lbG(c1368410lbY.LIZIZ.LIZ, FilterState.FILTER_STATE_DOWNLOAD_FAILED, "", "");
            }
            return new C1368230lbG(c1368410lbY.LIZIZ.LIZ, FilterState.FILTER_STATE_UNKNOWN, "", "");
        }
        return new C1368230lbG(c1368410lbY.LIZIZ.LIZ, FilterState.FILTER_STATE_DOWNLOADING, "", "");
    }

    public final void LJJIIJZLJL(List<C1368230lbG> list) {
        ArrayList arrayList = new ArrayList();
        for (C1368230lbG c1368230lbG : list) {
            C1368230lbG direct = this.j.getDirect(Integer.valueOf(c1368230lbG.LIZ));
            if (direct == null) {
                int i = c1368230lbG.LIZ;
                C1368280lbL c1368280lbL = C1368750lc6.LIZ;
                direct = new C1368230lbG(i, FilterState.FILTER_STATE_UNKNOWN, "", "");
            }
            if (!Intrinsics.areEqual(direct, c1368230lbG)) {
                this.j.put(Integer.valueOf(c1368230lbG.LIZ), c1368230lbG);
                arrayList.add(new C1365150lWI(direct, c1368230lbG));
            }
        }
        if (!arrayList.isEmpty()) {
            BehaviorSubject<Map<Integer, C1368230lbG>> behaviorSubject = this.k;
            List<Pair<Integer, C1368230lbG>> allActual = this.j.getAllActual();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : allActual) {
                if (((Pair) obj).getSecond() != null) {
                    arrayList2.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object first = pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second);
                Pair pair2 = new Pair(first, second);
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
            behaviorSubject.onNext(linkedHashMap);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.l.onNext(it2.next());
            }
        }
    }

    @Override // X.InterfaceC1368210lbE
    public final void LJI(C1368780lc9 filterData) {
        C1368260lbJ c1368260lbJ;
        List<C1368780lc9> list;
        Intrinsics.checkNotNullParameter(filterData, "filterData");
        CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository.removeFilterData");
        C1368300lbN direct = this.h.getDirect(Unit.INSTANCE);
        if (direct != null && (c1368260lbJ = direct.LIZ) != null && (list = c1368260lbJ.LIZ) != null) {
            for (Object obj : list) {
                if (Intrinsics.areEqual(filterData, obj)) {
                    if (obj != null) {
                        List<C1368780lc9> list2 = direct.LIZ.LIZ;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((C1368780lc9) obj2).LIZ != filterData.LIZ) {
                                arrayList.add(obj2);
                            }
                        }
                        List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list3 = direct.LIZ.LIZIZ;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            Object first = pair.getFirst();
                            Iterable iterable = (Iterable) pair.getSecond();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : iterable) {
                                if (((C1368780lc9) obj3).LIZ != filterData.LIZ) {
                                    arrayList3.add(obj3);
                                }
                            }
                            arrayList2.add(TuplesKt.to(first, arrayList3));
                        }
                        C1368300lbN c1368300lbN = new C1368300lbN(new C1368260lbJ(arrayList, arrayList2), direct.LIZIZ);
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb = new StringBuilder("viki filter, DefaultFilterRepository.removeFilterData -> filterTable=");
                        List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list4 = c1368300lbN.LIZ.LIZIZ;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((EffectCategoryResponse) ((Pair) it2.next()).getFirst()).getName());
                        }
                        sb.append(arrayList4);
                        sb.append(", filter.size=");
                        sb.append(c1368300lbN.LIZ.LIZ.size());
                        sb.append('\"');
                        interfaceC699930RQuLJFF.d(sb.toString());
                        SingleDirectLruCache<C1368300lbN> singleDirectLruCache = this.h;
                        singleDirectLruCache.getClass();
                        singleDirectLruCache.put(Unit.INSTANCE, c1368300lbN);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC1368210lbE
    public final void LJIIIZ(int i, boolean z) {
        LJJIFFI(i, z, false);
    }

    @Override // X.InterfaceC1368210lbE
    public final C1368780lc9 LJFF(int i, String category) {
        C1368260lbJ c1368260lbJ;
        List<C1368780lc9> list;
        Intrinsics.checkNotNullParameter(category, "category");
        C1368300lbN direct = this.h.getDirect(Unit.INSTANCE);
        Object obj = null;
        if (direct == null || (c1368260lbJ = direct.LIZ) == null || (list = c1368260lbJ.LIZ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C1368780lc9 c1368780lc9 = (C1368780lc9) next;
            Intrinsics.checkNotNullParameter(c1368780lc9, "<this>");
            if (c1368780lc9.LIZ == i && Intrinsics.areEqual(c1368780lc9.LIZLLL, category)) {
                obj = next;
                break;
            }
        }
        return (C1368780lc9) obj;
    }

    public final void LJJII(final int i, final List list) {
        Scheduler schedulerMainThread;
        Observable<List<? extends C1368230lbG>> observableSubscribeOn = this.e.request(list).subscribeOn(Schedulers.io());
        if (C413780G4f.LIZIZ) {
            schedulerMainThread = Schedulers.io();
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        this.o.add(observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new Consumer() { // from class: X.0lbW
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                T next;
                List list2 = (List) obj;
                DefaultFilterRepository defaultFilterRepository = this.a;
                List<C1368780lc9> list3 = list;
                Intrinsics.checkNotNull(list2);
                int i2 = i;
                defaultFilterRepository.getClass();
                ArrayList arrayList = new ArrayList();
                for (T t2 : list2) {
                    C1368230lbG direct = defaultFilterRepository.j.getDirect(Integer.valueOf(((C1368230lbG) t2).LIZ));
                    if (direct == null || direct.LIZIZ == FilterState.FILTER_STATE_UNKNOWN) {
                        arrayList.add(t2);
                    }
                }
                defaultFilterRepository.LJJIIJZLJL(arrayList);
                if (defaultFilterRepository.g) {
                    if (i2 == -1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (T t3 : list3) {
                            C1368780lc9 c1368780lc9 = (C1368780lc9) t3;
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (((C1368230lbG) next).LIZ == c1368780lc9.LIZ) {
                                        break;
                                    }
                                } else {
                                    next = (T) null;
                                    break;
                                }
                            }
                            C1368230lbG c1368230lbG = next;
                            if (c1368230lbG == null || c1368230lbG.LIZIZ != FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
                                arrayList2.add(t3);
                            }
                        }
                        defaultFilterRepository.LJJI(arrayList2);
                        return;
                    }
                    if (list3.size() <= i2) {
                        defaultFilterRepository.LJJI(list3);
                    } else {
                        defaultFilterRepository.LJJI(list3.subList(0, i2));
                    }
                }
            }
        }, C567970M9g.LIZ));
    }

    public final Observable<C1368230lbG> LJJ(C1368780lc9 c1368780lc9, boolean z) {
        FilterState filterState;
        BehaviorSubject behaviorSubjectLIZJ;
        C1368230lbG direct = this.j.getDirect(Integer.valueOf(c1368780lc9.LIZ));
        if (direct != null) {
            filterState = direct.LIZIZ;
        } else {
            filterState = null;
        }
        if (filterState == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS) {
            Observable<C1368230lbG> observableJust = Observable.just(direct);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        if (z) {
            behaviorSubjectLIZJ = this.b.LIZ(c1368780lc9);
        } else {
            behaviorSubjectLIZJ = this.b.LIZJ(c1368780lc9);
        }
        Observable map = behaviorSubjectLIZJ.map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 343), 13));
        Intrinsics.checkNotNull(map);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0212  */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List<kotlin.Pair<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse, java.util.List<X.0lc9>>>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1368210lbE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<X.C1368230lbG> LJIILLIIL(X.C1368780lc9 r14, java.util.List<? extends kotlin.Pair<? extends com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse, ? extends java.util.List<X.C1368780lc9>>> r15) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository.LJIILLIIL(X.0lc9, java.util.List):io.reactivex.Observable");
    }

    public final Observable LJJIFFI(final int i, boolean z, final boolean z2) {
        Observable observableRequest;
        Observable observableHide;
        AbstractC1633080sUR<C1368300lbN> second;
        if (z) {
            observableRequest = this.d.request().doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS8S0111000_29(z2, this, i, 0), 62));
        } else {
            if (z2) {
                CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository#fetchDataWithReturn -> filterDataFetcher.withCache");
            }
            observableRequest = CombineExtensionsKt.withCache(this.d, this.h, new ALambdaS913S0100000_29(this, 345)).applyStrategy(new Function2<Observable<C1368300lbN>, Observable<C1368300lbN>, Observable<C1368300lbN>>() { // from class: com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository$fetchDataWithReturn$fetch$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Observable<C1368300lbN> invoke(Observable<C1368300lbN> observable, Observable<C1368300lbN> observable2) {
                    Observable<C1368300lbN> fetcher = observable;
                    Observable<C1368300lbN> cache = observable2;
                    Intrinsics.checkNotNullParameter(fetcher, "fetcher");
                    Intrinsics.checkNotNullParameter(cache, "cache");
                    if (z2) {
                        CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository#fetchDataWithReturn -> withCache");
                    }
                    Observable<C1368300lbN> observableSwitchIfEmpty = cache.flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS37S0010000_29(z2, 2), 13)).onExceptionResumeNext(Observable.empty()).switchIfEmpty(fetcher.doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS8S0111000_29(z2, this, i, 1), 62)));
                    Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
                    return observableSwitchIfEmpty;
                }
            }).request(Unit.INSTANCE);
        }
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        if (z) {
            if (z2) {
                CukaieManifest.LJFF().d("viki filter, forceRefresh");
            }
            observableRequest.subscribeOn(Schedulers.io()).subscribe(behaviorSubjectCreate);
            observableHide = behaviorSubjectCreate.hide();
        } else {
            AtomicReference<Pair<Observable<C1368300lbN>, AbstractC1633080sUR<C1368300lbN>>> atomicReference = this.f10208m;
            Pair<Observable<C1368300lbN>, AbstractC1633080sUR<C1368300lbN>> pair = TuplesKt.to(observableRequest, behaviorSubjectCreate);
            while (true) {
                if (atomicReference.compareAndSet(null, pair)) {
                    if (z2) {
                        CukaieManifest.LJFF().d("viki filter, ongoingFetch.compareAndSet");
                    }
                    observableRequest.subscribeOn(Schedulers.io()).doOnError(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 346), 62)).doOnComplete(new AActionS590S0100000_29(this, 2)).subscribe(behaviorSubjectCreate);
                    observableHide = behaviorSubjectCreate.hide();
                } else if (atomicReference.get() != null) {
                    if (z2) {
                        CukaieManifest.LJFF().d("viki filter, else");
                    }
                    Pair<Observable<C1368300lbN>, AbstractC1633080sUR<C1368300lbN>> pair2 = this.f10208m.get();
                    if (pair2 == null || (second = pair2.getSecond()) == null || (observableHide = second.hide()) == null) {
                        observableHide = Observable.just(new C1368300lbN(DataFunctionsKt.LIZ, true));
                    }
                }
            }
        }
        Intrinsics.checkNotNull(observableHide);
        Observable map = observableHide.doOnNext(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(89), 62)).map(new AFunctionS462S0100000_29((Function1) new ALambdaS37S0010000_29(z2, 1), 13));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public DefaultFilterRepository(InterfaceC1368480lbf filterFiler, C1368420lbZ filterDownloader, C1368330lbQ filterDataFetcher, C1368400lbX filterInfoFetcher, C1368240lbH filterSourceInternal, boolean z) {
        Scheduler schedulerMainThread;
        C1368370lbU localFilterManager = C1368360lbT.LIZ;
        Intrinsics.checkNotNullParameter(filterFiler, "filterFiler");
        Intrinsics.checkNotNullParameter(filterDownloader, "filterDownloader");
        Intrinsics.checkNotNullParameter(localFilterManager, "localFilterManager");
        Intrinsics.checkNotNullParameter(filterDataFetcher, "filterDataFetcher");
        Intrinsics.checkNotNullParameter(filterInfoFetcher, "filterInfoFetcher");
        Intrinsics.checkNotNullParameter(filterSourceInternal, "filterSourceInternal");
        this.a = filterFiler;
        this.b = filterDownloader;
        this.c = localFilterManager;
        this.d = filterDataFetcher;
        this.e = filterInfoFetcher;
        this.f = filterSourceInternal;
        this.g = z;
        SingleDirectLruCache<C1368300lbN> singleDirectLruCache = new SingleDirectLruCache<>();
        this.h = singleDirectLruCache;
        BehaviorSubject<C1368260lbJ> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.i = behaviorSubjectCreate;
        this.j = new C1369650ldY<>(0);
        BehaviorSubject<Map<Integer, C1368230lbG>> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.k = behaviorSubjectCreate2;
        PublishSubject<C1365150lWI> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.l = publishSubjectCreate;
        this.f10208m = new AtomicReference<>(null);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 350));
        this.o = new CompositeDisposable();
        sync(C350690DiC.LIZJ(filterDataFetcher), C350690DiC.LIZ(singleDirectLruCache), C1369680ldb.LIZ(AFLambdaS487S0000000_29.get$arr$(0), AFLambdaS440S0000000_27.get$arr$(1)));
        CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository.connectFilterDataSources");
        Observable observableLJ = C350690DiC.LIZ(singleDirectLruCache).LJ(new InterfaceC351220Dj3[0]);
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 60);
        C0MAT c0mat = C567970M9g.LIZ;
        observableLJ.subscribe(aConsumerS116S0100000_29, c0mat);
        Observable<R> map = filterDownloader.LJ().subscribeOn(Schedulers.io()).map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 347), 13));
        if (C413780G4f.LIZIZ) {
            schedulerMainThread = Schedulers.io();
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        map.observeOn(schedulerMainThread).subscribe(new AConsumerS116S0100000_29(this, 61), c0mat);
    }
}
