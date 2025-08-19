package com.ss.android.ugc.aweme.feed.cache;

import X.C02E8;
import X.C0G0D;
import X.C1022820cc9;
import X.C1238790iEU;
import X.C1240480iHD;
import X.C1240720iHb;
import X.C1267060iy5;
import X.C1295990jik;
import X.C21629519e6;
import X.C362601Mf;
import X.C364401Mx;
import X.C789040UqZ;
import X.C997103oM;
import X.InterfaceC1240460iHB;
import X.InterfaceC1240490iHE;
import Y.ACallableS10S0001000_23;
import Y.AConsumerS106S0100000_19;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayNetworkAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheQPSOptAB;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB;
import com.ss.android.ugc.aweme.experiment.LaunchLoadingAnimExperiment;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheSafeCheckExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.experiment.LaunchNoLoadingAnimExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotFeedDataMonitor;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FeedCacheLoader {
    public static final FeedCacheLoader LIZ = new FeedCacheLoader();
    public static volatile FeedItemList LIZIZ;
    public static final Object LIZJ;
    public static boolean LIZLLL;
    public static volatile boolean LJ;
    public static boolean LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static volatile boolean LJIIIIZZ;

    public static InterfaceC1240460iHB LIZLLL() {
        return (InterfaceC1240460iHB) LJII.getValue();
    }

    public static String LJFF() {
        return LIZLLL().LJII();
    }

    public static void LJIIIIZZ() {
        if (!FeedPreloadRequestLinkOptAB.LIZ(2)) {
            return;
        }
        AFLambdaS300S0000000_4 loader = AFLambdaS300S0000000_4.get$arr$(337);
        Intrinsics.checkNotNullParameter(loader, "loader");
        FeedPreloadRequestLinkOptAB.LIZIZ = loader;
    }

    public static void LJIILL() {
        Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
        if (!C362601Mf.LIZ()) {
            return;
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iHC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (FeedCacheLoader.LIZJ) {
                    FeedCacheLoader.LIZ.getClass();
                    FeedCacheLoader.LIZLLL().LJIIIZ();
                }
            }
        });
    }

    static {
        Object obj = new Object();
        LIZJ = obj;
        LJI = LazyKt__LazyJVMKt.lazy(obj, AFLambdaS325S0000000_27.get$arr$(810));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(809));
        LJIIIIZZ = true;
    }

    public static boolean LJIIIZ() {
        String strLIZ;
        String strLJFF = LJFF();
        if (strLJFF != null && strLJFF.length() != 0 && (strLIZ = CacheHelper.LIZ(strLJFF)) != null && strLIZ.length() > 0 && new File(strLIZ).exists()) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ() {
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
        if (!C362601Mf.LIZ() && !FeedRestoreConfig.LIZ()) {
            return false;
        }
        return true;
    }

    public static void LJIILIIL() {
        Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
        if (C362601Mf.LIZ() && !LIZLLL) {
            LIZLLL = true;
            AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS385S0000000_27.get$arr$(60), NitaOptAB.OPEN_ALL));
        }
    }

    public static FeedItemList LJIIL() {
        boolean z;
        FeedItemList feedItemList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUseCache ");
        sb.append(LJIIIIZZ);
        sb.append("  ");
        if (LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        C1022820cc9.LIZIZ("feed_cache_response_duration");
        FeedItemList feedItemList2 = null;
        if (LJIIIIZZ) {
            synchronized (LIZJ) {
                feedItemList = LIZIZ;
            }
            if (feedItemList != null) {
                LJ = true;
            }
            LIZIZ = null;
            feedItemList2 = feedItemList;
        } else {
            C1022820cc9.LIZ("feed_cache_miss_code", 9);
        }
        DLiteFeedCacheStateManager dLiteFeedCacheStateManager = DLiteFeedCacheStateManager.LIZ;
        DLiteFeedCacheStateManager.LIZLLL(feedItemList2);
        C1022820cc9.LIZJ("feed_cache_response_duration");
        return feedItemList2;
    }

    public static List LJ() {
        List<String> cacheIds;
        boolean z;
        Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
        if (C362601Mf.LIZ() && FeedCacheSafeCheckExp.LIZ.LIZ()) {
            synchronized (LIZJ) {
                LIZ.getClass();
                cacheIds = LIZLLL().LIZ();
            }
            Intrinsics.checkNotNullParameter(cacheIds, "cacheIds");
            ArrayList arrayList = new ArrayList();
            C364401Mx.LIZ("request", arrayList, cacheIds);
            String strLJI = RecommendFeedRestoreService.LJII().LJI();
            boolean z2 = false;
            if (strLJI != null) {
                if (strLJI.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                arrayList.add(strLJI);
            }
            Object objLIZ = ((C02E8) FirstUnreadFeedHolder.LIZ.getValue()).LIZ(String.class, "id");
            if (objLIZ != null) {
                arrayList.add(objLIZ);
            }
            C364401Mx.LIZ("unconsumed_list", arrayList, RecommendFeedListRestoreService.LJIIIZ().LIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCacheIdList: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            StringBuilderCache.release(sb);
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LJIILLIIL() {
        List<Aweme> items;
        String aid;
        Aweme aweme;
        ProviderDataChannel providerDataChannelLJIIJ;
        synchronized (LIZJ) {
            LIZ.getClass();
            FeedItemList feedItemListLJ = LIZLLL().LJ(true);
            if (feedItemListLJ != null && (items = feedItemListLJ.getItems()) != null && (!items.isEmpty())) {
                C997103oM.LIZ.LIZIZ("local_cache_id", LIZLLL().LJII());
                String strLJII = LIZLLL().LJII();
                if (strLJII != null) {
                    C789040UqZ.LJ.put("local_cache_id", strLJII);
                }
                FeedCacheDelayNetworkAB.LIZIZ();
                boolean z = LaunchLoadingAnimExperiment.LIZ;
                LaunchLoadingAnimExperiment.LIZJ = true;
                boolean z2 = LaunchNoLoadingAnimExperiment.LIZ;
                LaunchNoLoadingAnimExperiment.LIZJ = true;
                Intrinsics.checkNotNull(feedItemListLJ);
                Task.callInBackground(new ACallableS10S0001000_23(C0G0D.LIZIZ(feedItemListLJ.getItems()).size(), 0));
                LIZIZ = feedItemListLJ;
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(C0G0D.LIZIZ(feedItemListLJ.getItems()), 0);
                String type = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                C1238790iEU.LIZIZ(aid);
                C1240720iHb.LIZ(LIZIZ);
                C1267060iy5.LIZIZ("load cache end");
                Iterator<InterfaceC1240490iHE> it = C1240480iHD.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onDataReady();
                }
                List<Aweme> items2 = feedItemListLJ.getItems();
                if (items2 != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items2, 0)) != null && C21629519e6.LJJJIL(aweme)) {
                    PhotosService photosService = PhotosService.LIZIZ;
                    FeedCacheLoader feedCacheLoader = LIZ;
                    String aid2 = aweme.getAid();
                    feedCacheLoader.getClass();
                    if (aid2 != null && (providerDataChannelLJIIJ = LIZLLL().LJIIJ(aid2)) != null) {
                        type = providerDataChannelLJIIJ.getType();
                    }
                    photosService.LJJIFFI(aweme, type);
                    int preloadBitmapCntForCache = PhotoColdLaunchAB.LIZ().getPreloadBitmapCntForCache();
                    if (preloadBitmapCntForCache > 0) {
                        photosService.LJJLIIJ(0, preloadBitmapCntForCache, aweme, AppContextManager.INSTANCE.getApplicationContext());
                    }
                }
                C1295990jik.LIZ(feedItemListLJ);
                SnapShotFeedDataMonitor.LIZ(LIZIZ, "cache", false);
            }
        }
    }

    public static boolean LJI(boolean z) {
        if (z) {
            return ((Boolean) LJI.getValue()).booleanValue();
        }
        return LIZLLL().LIZLLL();
    }

    public static boolean LJIIJJI(String str) {
        String strLJII = LIZLLL().LJII();
        if (str == null || strLJII == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) strLJII, (CharSequence) str, false, 2, (Object) null);
    }

    public static void LIZ(final List list) {
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCacheByIdList: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        StringBuilderCache.release(sb);
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0iGa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj = FeedCacheLoader.LIZJ;
                List<String> list2 = list;
                synchronized (obj) {
                    for (String str : list2) {
                        FeedCacheLoader.LIZ.getClass();
                        FeedCacheLoader.LIZLLL().clearCache(str);
                        PlaytimeEvaluatorHelper.LIZ(str);
                    }
                }
            }
        });
    }

    public static void LIZJ(long j) {
        if (LJIIJ()) {
            if (FeedPreloadRequestLinkOptAB.LIZ(1) && !((Boolean) LJI.getValue()).booleanValue()) {
                return;
            }
            LIZLLL().LJI(j);
        }
    }

    public static void LIZIZ(List list) {
        Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
        if (C362601Mf.LIZ()) {
            FeedCacheSafeCheckExp feedCacheSafeCheckExp = FeedCacheSafeCheckExp.LIZ;
            if (((Number) FeedCacheSafeCheckExp.LIZJ.getValue()).intValue() > -1) {
                final List list2 = CollectionsKt___CollectionsKt.toList(list);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearCacheForSafeCheck: ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
                StringBuilderCache.release(sb);
                ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader$clearCacheForSafeCheck$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<String> removePendingIds = list2;
                        AFLambdaS385S0000000_27 feedCacheCleaner = AFLambdaS385S0000000_27.get$arr$(59);
                        Intrinsics.checkNotNullParameter(removePendingIds, "removePendingIds");
                        Intrinsics.checkNotNullParameter(feedCacheCleaner, "feedCacheCleaner");
                        feedCacheCleaner.invoke(C364401Mx.LIZIZ("request", removePendingIds));
                        String strLJI = RecommendFeedRestoreService.LJII().LJI();
                        if (strLJI != null && strLJI.length() > 0 && removePendingIds.contains(strLJI)) {
                            RecommendFeedRestoreService.LJII().LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("clearCacheByIds unconsumedCacheId: ");
                            sb2.append(strLJI);
                            StringBuilderCache.release(sb2);
                        }
                        String str = (String) ((C02E8) FirstUnreadFeedHolder.LIZ.getValue()).LIZ(String.class, "id");
                        if (str != null && removePendingIds.contains(str)) {
                            FirstUnreadFeedHolder.LIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("clearCacheByIds firstUnreadCacheId: ");
                            sb3.append(str);
                            StringBuilderCache.release(sb3);
                        }
                        Iterator it = C364401Mx.LIZIZ("unconsumed_list", removePendingIds).iterator();
                        while (it.hasNext()) {
                            RecommendFeedListRestoreService.LJIIIZ().LJII((String) it.next());
                        }
                    }
                });
            }
        }
    }

    public static void LJIILJJIL(boolean z) {
        int i;
        if (!LJFF) {
            LJFF = true;
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadCacheAsync ");
            sb.append(z);
            feedCommonLogger.d("FeedCacheLoader", StringBuilderCache.release(sb));
            long j = FeedCacheUpdateLogger.LIZ().getLong(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_start"), 0L);
            FeedCacheUpdateLogger.LIZ().erase(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_start"));
            long j2 = FeedCacheUpdateLogger.LIZ().getLong(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_end"), 0L);
            FeedCacheUpdateLogger.LIZ().erase(FeedCacheUpdateLogger.LIZIZ("feed_cache_bg_update_end"));
            if (j == 0) {
                i = -1;
            } else if (j2 == 0) {
                i = -2;
            } else {
                i = 0;
            }
            C1022820cc9.LIZ("feed_cache_bg_update_status", Integer.valueOf(i));
            FeedCacheUpdateLogger.LIZ().storeInt("feed_cache_bg_update_id", ((AtomicInteger) FeedCacheUpdateLogger.LIZIZ.getValue()).incrementAndGet());
            Lazy<Boolean> lazy = FeedCacheConfig.LIZ;
            C1022820cc9.LIZ("feed_cache_enable", Boolean.valueOf(C362601Mf.LIZ()));
            if (C362601Mf.LIZ()) {
                CacheHelper.LIZ = true;
            }
            if (z && LJIIJ()) {
                C1022820cc9.LIZIZ("feed_cache_preload_async_to_sync");
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iHA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1022820cc9.LIZJ("feed_cache_preload_async_to_sync");
                        C1022820cc9.LIZIZ("feed_cache_pre_load_data_total");
                        try {
                            if (!C1238530iE4.LIZ.LIZ()) {
                                FeedCacheLoader.LIZ.getClass();
                                FeedCacheLoader.LJIILLIIL();
                            } else {
                                C1022820cc9.LIZ("feed_cache_miss_code", 5);
                            }
                            C1022820cc9.LIZJ("feed_cache_pre_load_data_total");
                        } finally {
                            FeedCacheLoader.LIZ.getClass();
                            FeedCacheLoader.LIZLLL().LJJJJLL();
                        }
                    }
                });
                return;
            }
            if (!z) {
                C1022820cc9.LIZ("feed_cache_miss_code", 2);
            } else {
                C1022820cc9.LIZ("feed_cache_miss_code", 1);
            }
            LIZLLL().LJJJJLL();
            if ((((Number) FeedCacheQPSOptAB.LIZ.getValue()).intValue() & 1) == 1) {
                return;
            }
            LIZLLL().LJIIJJI();
        }
    }
}
