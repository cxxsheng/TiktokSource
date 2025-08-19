package com.ss.android.ugc.aweme.hotspot.xtab.data;

import X.C02IA;
import X.C02M1;
import X.C0D3Q;
import X.C1008830cFa;
import X.C1022470cba;
import X.C1561810qdU;
import X.C2062407vn;
import X.C2202051B0e;
import X.C2202061B0f;
import X.C2202071B0g;
import X.C2322441Fol;
import X.C241800pp;
import X.C320200Ca7;
import X.C781210Udw;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.ies.hunter.preload.PreActiveItem;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheOptimizeAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotSkyLightPrefetchAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotMemoryLeakFixAb;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelPrefetchCacheAB;
import com.ss.android.ugc.aweme.hotspot.ab.skylight.HotSpotSkylightLynxOpt;
import com.ss.android.ugc.aweme.hotspot.settings.HotSpotSkyLightSettings;
import com.ss.android.ugc.aweme.hotspot.xtab.api.HotSpotChannelApi;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HotSpotChannelDataPreload {
    public static boolean LIZ = true;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(647));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(360));

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LIZ(X.C1008830cFa r10) {
        /*
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelPrefetchCacheAB.LIZ()
            if (r0 == 0) goto L54
            java.lang.Object r1 = X.C1268650j0e.LIZJ
            monitor-enter(r1)
            boolean r0 = X.C1268650j0e.LIZIZ     // Catch: java.lang.Throwable -> L51
            r3 = 0
            if (r0 != 0) goto L19
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = X.C1268650j0e.LIZ     // Catch: java.lang.Throwable -> L51
            if (r0 != 0) goto L19
            r0 = 0
            goto L1a
        L19:
            r0 = 1
        L1a:
            monitor-exit(r1)
            if (r0 == 0) goto L54
            java.lang.String r1 = "HotSpotChannelPreload"
            java.lang.String r0 = "getFeedListObservable hasData"
            com.ss.android.agilelogger.ALog.d(r1, r0)
            java.lang.String r4 = "hotspot_channel_preload_monitor"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "preload_type"
            int r0 = X.C2202061B0f.LIZ
            r2.appendParam(r1, r0)
            java.lang.String r1 = "monitor_type"
            r0 = 2
            r2.appendParam(r1, r0)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotChannelPreloadMonitor"
            java.lang.String r7 = "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotChannelPreloadMonitor"
            java.lang.String r8 = "onUsePreloadData"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            X.C2202061B0f.LIZ = r3
            X.0j0d<T> r0 = new io.reactivex.ObservableOnSubscribe() { // from class: X.0j0d
                static {
                    /*
                        X.0j0d r0 = new X.0j0d
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0j0d<T>) X.0j0d.LIZ X.0j0d
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1268640j0d.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1268640j0d.<init>():void");
                }

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(io.reactivex.ObservableEmitter<com.ss.android.ugc.aweme.feed.model.FeedItemList> r8) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "emitter"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.Object r6 = X.C1268650j0e.LIZJ
                        monitor-enter(r6)
                    L8:
                        boolean r0 = X.C1268650j0e.LIZIZ     // Catch: java.lang.Throwable -> L62
                        r5 = 0
                        if (r0 == 0) goto L27
                        java.lang.Object r0 = X.C1268650j0e.LIZJ     // Catch: java.lang.Throwable -> L13
                        r0.wait()     // Catch: java.lang.Throwable -> L13
                        goto L8
                    L13:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.hot.xt.dat.HotSpotChannelCacheManager"
                        java.lang.String r2 = "gcaliblo"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L62
                        java.lang.String r1 = "HotSpotChannelPreload"
                        java.lang.String r0 = "getCacheListBlocking error"
                        com.ss.android.agilelogger.ALog.e(r1, r0, r4)     // Catch: java.lang.Throwable -> L62
                        goto L2d
                    L27:
                        com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = X.C1268650j0e.LIZ     // Catch: java.lang.Throwable -> L62
                        X.C1268650j0e.LIZ = r5     // Catch: java.lang.Throwable -> L62
                        monitor-exit(r6)
                        goto L2f
                    L2d:
                        monitor-exit(r6)
                        r3 = r5
                    L2f:
                        java.lang.String r2 = "HotSpotChannelPreload"
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "getFeedListObservable list = "
                        r1.append(r0)
                        if (r3 == 0) goto L4a
                        java.util.List r0 = r3.getItems()
                        if (r0 == 0) goto L4a
                        int r0 = r0.size()
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    L4a:
                        r1.append(r5)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.agilelogger.ALog.d(r2, r0)
                        if (r3 != 0) goto L5b
                        com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = new com.ss.android.ugc.aweme.feed.model.FeedItemList
                        r3.<init>()
                    L5b:
                        r8.onNext(r3)
                        r8.onComplete()
                        return
                    L62:
                        r0 = move-exception
                        monitor-exit(r6)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1268640j0d.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }
            io.reactivex.Observable r0 = io.reactivex.Observable.create(r0)
            return r0
        L51:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L54:
            java.lang.String r1 = "HotSpotChannelPreload"
            java.lang.String r0 = "getFeedListObservable no Data"
            com.ss.android.agilelogger.ALog.d(r1, r0)
            java.util.Map r0 = X.C2122708De.LIZ(r10)
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r0)
            java.util.Map<java.lang.String, java.lang.String> r0 = r10.LIZLLL
            r2.putAll(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hotspot.xtab.data.HotSpotChannelDataPreload.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi r1 = (com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi) r1
            java.lang.String r0 = r10.LIZJ
            io.reactivex.Observable r0 = r1.getCommonApi(r0, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.xtab.data.HotSpotChannelDataPreload.LIZ(X.0cFa):io.reactivex.Observable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    public static void LIZIZ(int i) {
        FeedDataPresenterProvider feedDataPresenterProviderLJIIL;
        ?? EmptyList;
        String strLIZJ;
        Observable observableSubscribeOn;
        if (!LIZ) {
            return;
        }
        LIZ = false;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("preload_type", i);
        eventMapBuilderNewBuilder.appendParam("monitor_type", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_preload_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotChannelPreloadMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotChannelPreloadMonitor", "onPreloadData", "(I)V", "0");
        C2202061B0f.LIZ = i;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_prefetch", true);
        C1008830cFa c1008830cFa = new C1008830cFa(1, 0, "", new LinkedHashMap(), -1, bundle);
        if (HotspotMemoryLeakFixAb.LIZ()) {
            FullFeedExtensionsFactory.w0.getClass();
            FullFeedExtensionsFactory.Companion.LIZ("homepage_trending").LJIIL().LJJIII(c1008830cFa);
        } else {
            FullFeedExtensionsFactory fullFeedExtensionsFactory = (FullFeedExtensionsFactory) LIZIZ.getValue();
            if (fullFeedExtensionsFactory != null && (feedDataPresenterProviderLJIIL = fullFeedExtensionsFactory.LJIIL()) != null) {
                feedDataPresenterProviderLJIIL.LJJIII(c1008830cFa);
            }
        }
        ALog.i("HotSpotChannelPreload", "onCreateChannelFragment");
        Observable observableLIZ = LIZ(c1008830cFa);
        if (observableLIZ != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new Observer<FeedItemList>() { // from class: X.0j0f
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ALog.e("HotSpotChannelPreload", "onCreateChannelFragment error", e);
                    if (HotSpotChannelPrefetchCacheAB.LIZ()) {
                        C1268650j0e.LIZ(null);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    ALog.d("HotSpotChannelPreload", "onCreateChannelFragment onSubscribe");
                    if (HotSpotChannelPrefetchCacheAB.LIZ()) {
                        synchronized (C1268650j0e.LIZJ) {
                            C1268650j0e.LIZIZ = true;
                        }
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(FeedItemList feedItemList) {
                    Integer numValueOf;
                    FeedItemList it = feedItemList;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCreateChannelFragment onNext, ");
                    List<Aweme> items = it.getItems();
                    if (items != null) {
                        numValueOf = Integer.valueOf(items.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALog.d("HotSpotChannelPreload", StringBuilderCache.release(sb));
                    if (HotSpotChannelPrefetchCacheAB.LIZ()) {
                        C1268650j0e.LIZ(it);
                    }
                    C2202291B1c.LJ.put("load_type", "preload");
                }
            });
        }
        if (HotSpotSkyLightPrefetchAB.LIZ() != 2 && HotSpotSkyLightPrefetchAB.LIZ() != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C241800pp.LIZ);
            sb.append("&enable_prefetch=1");
            Uri uri = Uri.parse(StringBuilderCache.release(sb));
            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
            Intrinsics.checkNotNull(uri);
            prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
        }
        if ((HotSpotSkyLightPrefetchAB.LIZ() == 1 || HotSpotSkyLightPrefetchAB.LIZ() == 3) && !C2202071B0g.LJI) {
            C2202071B0g.LJI = true;
            C2202071B0g.LIZLLL = System.currentTimeMillis();
            List<C02IA> listLIZ = ((C02M1) HotSpotSkyLightSettings.LIZIZ.getValue()).LIZ();
            if (listLIZ != null) {
                EmptyList = new ArrayList();
                for (C02IA c02ia : listLIZ) {
                    String strLIZ = c02ia.LIZ();
                    if (strLIZ != null && (strLIZJ = c02ia.LIZJ()) != null) {
                        EmptyList.add(new C320200Ca7(strLIZ, strLIZJ, c02ia.LIZIZ()));
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!EmptyList.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
                for (C320200Ca7 c320200Ca7 : EmptyList) {
                    C2202051B0e c2202051B0e = HotSpotChannelApi.LIZ;
                    String url = c320200Ca7.LIZIZ;
                    Map<String, String> map = c320200Ca7.LIZJ;
                    c2202051B0e.getClass();
                    Intrinsics.checkNotNullParameter(url, "url");
                    Observable<String> observableFetch = ((HotSpotChannelApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(HotSpotChannelApi.class)).fetch(url, map);
                    Scheduler schedulerIo = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                    arrayList.add(observableFetch.subscribeOn(schedulerIo));
                }
                Observable observableZip = Observable.zip(arrayList, new AFunctionS477S0100000_46(new ALambdaS891S0100000_7((List) EmptyList, (List<C0D3Q>) 525), 19));
                Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
                C2202071B0g.LJFF = observableZip.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(165), 74), new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(166), 74));
            } else {
                C2202071B0g.LIZ(new Throwable("empty config"));
            }
        }
        Lazy lazy = HotSpotCacheOptimizeAB.LIZ;
        if (HotSpotChannelCacheAB.LIZ()) {
            Lazy lazy2 = HotSpotCacheOptimizeAB.LIZ;
            if (((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) {
                C1022470cba.LIZ.getClass();
                if (!C1022470cba.LIZLLL) {
                    C1022470cba.LIZLLL = true;
                    Task.callInBackground(new Callable() { // from class: X.0cbZ
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            try {
                                C1022470cba c1022470cba = C1022470cba.LIZ;
                                C1022470cba.LIZIZ = HotSpotChannelDiskCache.LIZ.LIZ();
                                C1022470cba.LIZJ.get().countDown();
                                return 0;
                            } catch (Throwable th) {
                                C1022470cba.LIZJ.get().countDown();
                                throw th;
                            }
                        }
                    });
                }
            }
        }
        Lazy lazy3 = HotSpotSkylightLynxOpt.LIZ;
        if (!HotSpotChannelOptReverse.LIZ() && (HotSpotSkylightLynxOpt.LIZ() == 1 || HotSpotSkylightLynxOpt.LIZ() == 3)) {
            IHunterPreActiveService.LIZ.getClass();
            C1561810qdU.LIZIZ.LIZ("hotspot_skylight_show", "hotspot_channel_tab_click", CollectionsKt__CollectionsKt.mutableListOf(new PreActiveItem("hotspot_channel_tab_click", "fe_reactlynx3_hotspot", "download", null)));
        }
        if (!HotSpotChannelOptReverse.LIZ()) {
            if (HotSpotSkylightLynxOpt.LIZ() == 2 || HotSpotSkylightLynxOpt.LIZ() == 3) {
                Map<String, LruCache<C2062407vn, C781210Udw>> map2 = HunterDecodeBundleAbility.e;
                C2322441Fol.LIZJ(C241800pp.LIZ, null, 6);
            }
        }
    }
}
