package com.ss.android.ugc.aweme.bizmodule.diamond.preload;

import X.C1009520cGh;
import X.C1748690vUu;
import X.C1B2O;
import X.C319570CXw;
import X.C968030bBm;
import X.C972830bJW;
import X.C973920bLH;
import X.C974320bLv;
import X.C974330bLw;
import X.C974610bMO;
import X.C974760bMd;
import X.C974770bMe;
import X.C974780bMf;
import X.C974920bMt;
import X.C974970bMy;
import X.C976310bP8;
import X.C976630bPe;
import X.C978530bSi;
import X.C984610bcW;
import X.C986330bfI;
import X.C990340bll;
import X.C991940boL;
import X.InterfaceC973870bLC;
import X.RunnableC974870bMo;
import Y.AConsumerS110S0100000_23;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.ui.NearbyC2BulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS142S0400000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes17.dex */
public final class NearbyC2LynxCardPreloadManager {
    public static final NearbyC2LynxCardPreloadManager LIZ = new NearbyC2LynxCardPreloadManager();
    public static boolean LIZIZ;
    public static final Map<NearbyPageType, List<NearbyC2CardData>> LIZJ;
    public static final Map<NearbyPageType, NearbyC2FeedData<NearbyC2CardData>> LIZLLL;
    public static boolean LJ;
    public static final Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> LJFF;
    public static final Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> LJI;
    public static final Map<C974330bLw, Map<C974320bLv, Integer>> LJII;
    public static final Map<C974330bLw, Map<C974320bLv, Integer>> LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final Lazy LJIIL;
    public static final Map<String, Integer> LJIILIIL;
    public static final Map<String, Integer> LJIILJJIL;
    public static RunnableC974870bMo LJIILL;
    public static final List<String> LJIILLIIL;
    public static volatile boolean LJIIZILJ;
    public static volatile boolean LJIJ;

    public static void LJIILL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static boolean LJIIIZ() {
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJII() == 1) {
            return true;
        }
        return false;
    }

    public static void LJIIJ() {
        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ != null && c974760bMdLIZ.LJJII() == 1) {
            try {
                Result.m1866constructorimpl(AppBackgroundSwitchAB.LIZ().subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(158), 33)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.nea11", "enacol3stpreinba", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    static {
        AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0bLt
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                Unit unit;
                Unit unit2;
                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map = NearbyC2LynxCardPreloadManager.LJFF;
                synchronized (map) {
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((Map) ((Map.Entry) it.next()).getValue()).entrySet().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
                            while (it3.hasNext()) {
                                try {
                                    InterfaceC973870bLC interfaceC973870bLC = ((C973920bLH) it3.next()).LIZ;
                                    if (interfaceC973870bLC != null) {
                                        interfaceC973870bLC.LJIILLIIL();
                                        unit2 = Unit.INSTANCE;
                                    } else {
                                        unit2 = null;
                                    }
                                    Result.m1866constructorimpl(unit2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.nea11", "relal", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                    ((LinkedHashMap) NearbyC2LynxCardPreloadManager.LJFF).clear();
                }
                Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map2 = NearbyC2LynxCardPreloadManager.LJI;
                synchronized (map2) {
                    Iterator it4 = ((LinkedHashMap) map2).entrySet().iterator();
                    while (it4.hasNext()) {
                        Iterator it5 = ((Map) ((Map.Entry) it4.next()).getValue()).entrySet().iterator();
                        while (it5.hasNext()) {
                            Iterator it6 = ((Iterable) ((Map.Entry) it5.next()).getValue()).iterator();
                            while (it6.hasNext()) {
                                try {
                                    InterfaceC973870bLC interfaceC973870bLC2 = ((C973920bLH) it6.next()).LIZ;
                                    if (interfaceC973870bLC2 != null) {
                                        interfaceC973870bLC2.LJIILLIIL();
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.m1866constructorimpl(unit);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.dia.pre1.nea11", "relal", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                }
                            }
                        }
                    }
                    ((LinkedHashMap) NearbyC2LynxCardPreloadManager.LJI).clear();
                }
            }
        });
        LIZJ = new LinkedHashMap();
        LIZLLL = new LinkedHashMap();
        LJFF = new LinkedHashMap();
        LJI = new LinkedHashMap();
        LJII = new LinkedHashMap();
        LJIIIIZZ = new LinkedHashMap();
        LJIIIZ = "keva_repo_nearby_preload_record";
        LJIIJ = "last_enter_groupon_timestamps";
        LJIIJJI = "card_data_cache_";
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(338));
        LJIILIIL = new LinkedHashMap();
        LJIILJJIL = new LinkedHashMap();
        LJIILLIIL = new ArrayList();
    }

    public final synchronized void LJI() {
        final Activity activity;
        long jLJJIJIL;
        C974760bMd c974760bMdLIZ;
        Lifecycle lifecycle;
        if (!LJIIIZ()) {
            return;
        }
        C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ2 != null && c974760bMdLIZ2.LJIIL() == 1) {
            if (LJIILL != null) {
                return;
            }
            if (LJ) {
                return;
            }
            if (!((Boolean) LJIIL.getValue()).booleanValue()) {
                return;
            }
            C974760bMd c974760bMdLIZ3 = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ3 != null && c974760bMdLIZ3.LJIIJ() == 1) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0NI2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnnieX annieX = AnnieX.INSTANCE;
                        Application application = ApplicationHolder.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                        annieX.ensureLynxInitialized(application);
                    }
                });
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            Object mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
            if ((mainActivityLifecycleOwner instanceof Activity) && (activity = (Activity) mainActivityLifecycleOwner) != null && !activity.isDestroyed() && !activity.isFinishing()) {
                NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                List listLIZJ = LIZJ(nearbyPageType);
                TriggerAction triggerAction = TriggerAction.APPIDLE;
                C974760bMd c974760bMdLIZ4 = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ4 != null) {
                    jLJJIJIL = c974760bMdLIZ4.LJJIJIL();
                } else {
                    jLJJIJIL = 0;
                }
                final RunnableC974870bMo runnableC974870bMo = new RunnableC974870bMo(activity, nearbyPageType, listLIZJ, triggerAction, jLJJIJIL, true, true, true);
                LJIILL = runnableC974870bMo;
                C974760bMd c974760bMdLIZ5 = NearbyC2LynxPreloadExp.LIZ();
                if ((c974760bMdLIZ5 != null && c974760bMdLIZ5.LJJIII() == 1) || ((c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJJII() == 1)) {
                    RunnableC974870bMo runnableC974870bMo2 = LJIILL;
                    if (runnableC974870bMo2 != null) {
                        AFLambdaS321S0000000_23 function = AFLambdaS321S0000000_23.get$arr$(339);
                        Intrinsics.checkNotNullParameter(function, "function");
                        runnableC974870bMo2.i = function;
                    }
                    LJIIJ();
                } else {
                    runnableC974870bMo.LIZJ();
                }
                LifecycleOwner mainActivityLifecycleOwner2 = ezHomePage.getMainActivityLifecycleOwner();
                if (mainActivityLifecycleOwner2 != null && (lifecycle = mainActivityLifecycleOwner2.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMp
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_START) {
                                onStart();
                            } else if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                            runnableC974870bMo.LIZ();
                            Activity activity2 = activity;
                            NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
                            NearbyC2LynxCardPreloadManager.LJIJJLI(activity2, nearbyPageType2);
                            NearbyC2LynxCardPreloadManager.LJIJJ(activity, nearbyPageType2);
                            NearbyC2LynxCardPreloadManager.LJIILL = null;
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_START)
                        public final void onStart() {
                            Long lValueOf;
                            C974760bMd c974760bMdLIZ6 = NearbyC2LynxPreloadExp.LIZ();
                            if (c974760bMdLIZ6 != null && c974760bMdLIZ6.LJJIII() == 1) {
                                NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                                RunnableC974870bMo runnableC974870bMo3 = runnableC974870bMo;
                                if (NearbyC2LynxPreloadExp.LIZ() != null && (lValueOf = Long.valueOf(r0.LJJIJIL())) != null) {
                                    runnableC974870bMo3.getClass();
                                    if (lValueOf.longValue() != 0) {
                                        synchronized (runnableC974870bMo3.c) {
                                            if (true ^ runnableC974870bMo3.c.isEmpty()) {
                                                runnableC974870bMo3.j.schedule(runnableC974870bMo3, lValueOf.longValue(), TimeUnit.SECONDS);
                                            }
                                        }
                                        return;
                                    }
                                }
                                runnableC974870bMo3.LIZJ();
                            }
                        }
                    });
                }
            }
        }
    }

    public static List LJIILIIL(NearbyPageType nearbyPageType) {
        if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ == null) {
                return null;
            }
            return c974760bMdLIZ.LJIILLIIL();
        }
        C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ2 == null) {
            return null;
        }
        return c974760bMdLIZ2.LJIILL();
    }

    public static List LJIILJJIL(NearbyPageType nearbyPageType) {
        if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
            C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ == null) {
                return null;
            }
            return c974760bMdLIZ.LJIJ();
        }
        C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
        if (c974760bMdLIZ2 == null) {
            return null;
        }
        return c974760bMdLIZ2.LJIIZILJ();
    }

    public static void LJJ(final NearbyC2DynamicCard nearbyC2DynamicCard) {
        final String schema;
        if (LJIIIZ() && nearbyC2DynamicCard != null && (schema = nearbyC2DynamicCard.getSchema()) != null) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bLJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2DynamicCard;
                    String str = schema;
                    try {
                        List<String> list = NearbyC2LynxCardPreloadManager.LJIILLIIL;
                        if (CollectionsKt___CollectionsKt.contains(list, nearbyC2DynamicCard2.getSchema())) {
                            return;
                        }
                        NearbyC2LynxCardPreloadManager nearbyC2LynxCardPreloadManager = NearbyC2LynxCardPreloadManager.LIZ;
                        Keva repo = Keva.getRepo(NearbyC2LynxCardPreloadManager.LJIIIZ);
                        StringBuilder sb = new StringBuilder();
                        sb.append(NearbyC2LynxCardPreloadManager.LJIIJJI);
                        int length = str.length();
                        int i = 0;
                        if (length > 0) {
                            int iCharAt = 0;
                            do {
                                iCharAt = (iCharAt * 31) + str.charAt(i);
                                i++;
                            } while (i < length);
                            i = iCharAt;
                        }
                        sb.append(i);
                        repo.storeString(sb.toString(), GsonUtil.toJson(nearbyC2DynamicCard2));
                        Result.m1866constructorimpl(Boolean.valueOf(((ArrayList) list).add(str)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.NearbyC2LynxCardPreloadManager$saveCardCacheData$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }

    public static NearbyC2CardData LJFF(GuessLikeNode guessLikeNode) {
        String str;
        Object obj;
        String str2;
        List<String> listLIZIZ;
        NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
        NearbyC2DynamicCard nearbyC2DynamicCard = new NearbyC2DynamicCard();
        Map<String, String> mapLJI = guessLikeNode.LJI();
        ArrayList arrayList = null;
        if (mapLJI != null) {
            str = mapLJI.get("url");
        } else {
            str = null;
        }
        nearbyC2DynamicCard.setSchema(str);
        Map<String, Object> mapLIZIZ = guessLikeNode.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("card_rawdata");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        nearbyC2DynamicCard.setCardData(str2);
        C319570CXw c319570CXwLIZ = guessLikeNode.LIZ();
        if (c319570CXwLIZ != null && (listLIZIZ = c319570CXwLIZ.LIZIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (Object obj2 : listLIZIZ) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(obj2));
                arrayList.add(urlModel);
            }
        }
        nearbyC2DynamicCard.setPreloadCovers(arrayList);
        nearbyC2CardData.setNearbyC2DynamicCard(nearbyC2DynamicCard);
        nearbyC2CardData.setCardSubType(NearbyC2CardSubType.FeedLynxCard.getSubType());
        return nearbyC2CardData;
    }

    public static NearbyC2DynamicCard LJIIJJI(String schema) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Object obj = null;
        if (!LJIIIZ()) {
            return null;
        }
        try {
            Keva repo = Keva.getRepo(LJIIIZ);
            StringBuilder sb = new StringBuilder();
            sb.append(LJIIJJI);
            int length = schema.length();
            int i = 0;
            if (length > 0) {
                int iCharAt = 0;
                do {
                    iCharAt = (iCharAt * 31) + schema.charAt(i);
                    i++;
                } while (i < length);
                i = iCharAt;
            }
            sb.append(i);
            String string = repo.getString(sb.toString(), "");
            if (!C1009520cGh.LIZ(string) || string == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = (NearbyC2DynamicCard) GsonUtil.fromJson(string, NearbyC2DynamicCard.class);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.pre1.nea11", "getCardCacheData$nearby_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (NearbyC2DynamicCard) obj;
    }

    public static List LJIILLIIL(NearbyPageType nearbyPageType) {
        GrouponCacheSaasData grouponCacheSaasDataLJFF;
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Map<NearbyPageType, List<NearbyC2CardData>> map = LIZJ;
        if (!map.containsKey(nearbyPageType)) {
            C972830bJW<NearbyC2FeedPreloadManager> c972830bJW = NearbyC2FeedPreloadManager.f8721O;
            NearbyC2FeedPreloadManager nearbyC2FeedPreloadManagerLIZ = C974770bMe.LIZ(nearbyPageType);
            List<NearbyC2CardData> diamondCacheList = null;
            if (nearbyC2FeedPreloadManagerLIZ == null) {
                return null;
            }
            C972830bJW<NearbyC2FeedCacheManager> c972830bJW2 = NearbyC2FeedCacheManager.LJIJ;
            NearbyC2FeedCacheManager nearbyC2FeedCacheManagerLIZ = C974970bMy.LIZ(nearbyPageType);
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW3 = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(nearbyPageType);
            if (C974780bMf.LIZ && nearbyC2FeedPreloadManagerLIZ.LJII(false)) {
                List<C976630bPe> list = nearbyC2FeedPreloadManagerLIZ.LJ().LJIILJJIL;
                if (list != null) {
                    NearbyExtensionUtils.LIZ.getClass();
                    diamondCacheList = NearbyExtensionUtils.LJIILL(0, list);
                }
                map.put(nearbyPageType, diamondCacheList);
            } else if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType) && nearbyC2SaasFeedCacheManagerLIZ != null && nearbyC2SaasFeedCacheManagerLIZ.LJI()) {
                NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ2 = C974610bMO.LIZ(nearbyPageType);
                if (nearbyC2SaasFeedCacheManagerLIZ2 != null && (grouponCacheSaasDataLJFF = nearbyC2SaasFeedCacheManagerLIZ2.LJFF(false)) != null) {
                    diamondCacheList = grouponCacheSaasDataLJFF.getDiamondCacheList();
                }
                map.put(nearbyPageType, diamondCacheList);
            } else if (!GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType) && nearbyC2FeedCacheManagerLIZ != null && nearbyC2FeedCacheManagerLIZ.LJI()) {
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLJ = nearbyC2FeedCacheManagerLIZ.LJ(false);
                if (nearbyC2FeedDataLJ != null) {
                    diamondCacheList = nearbyC2FeedDataLJ.getDiamondCacheList();
                }
                map.put(nearbyPageType, diamondCacheList);
            }
        }
        return (List) ((LinkedHashMap) map).get(nearbyPageType);
    }

    public static List LIZJ(NearbyPageType nearbyPageType) throws NumberFormatException {
        List cardList;
        C974760bMd c974760bMdLIZ;
        int iLJIJI;
        List<C968030bBm> listLIZJ;
        C968030bBm next;
        String strLJ;
        String schema;
        List<NearbyC2CardData> listLJIILLIIL;
        List<C968030bBm> listLIZJ2;
        C968030bBm next2;
        int iIntValue;
        String schema2;
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NearbyC2FeedData nearbyC2FeedDataLJIIZILJ = LJIIZILJ(nearbyPageType);
        NearbyExtensionUtils.LIZ.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(nearbyPageType) && (listLJIILLIIL = LJIILLIIL(nearbyPageType)) != null) {
            for (NearbyC2CardData nearbyC2CardData : listLJIILLIIL) {
                C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ2 != null && (listLIZJ2 = c974760bMdLIZ2.LIZJ(nearbyPageType)) != null) {
                    Iterator<C968030bBm> it = listLIZJ2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            C968030bBm c968030bBm = next2;
                            if (nearbyC2CardData != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                                schema2 = nearbyC2DynamicCard2.getSchema();
                            } else {
                                schema2 = null;
                            }
                            if (Intrinsics.areEqual(schema2, c968030bBm.LJ())) {
                                if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                                    numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType());
                                } else {
                                    numValueOf = null;
                                }
                                if (Intrinsics.areEqual(numValueOf, c968030bBm.LIZ())) {
                                    break;
                                }
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    C968030bBm c968030bBm2 = next2;
                    if (c968030bBm2 != null) {
                        String strLJ2 = c968030bBm2.LJ();
                        Integer numLIZ = c968030bBm2.LIZ();
                        if (numLIZ != null) {
                            iIntValue = numLIZ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (strLJ2 != null && strLJ2.length() != 0) {
                            ModuleName moduleName = ModuleName.DIAMOND;
                            Object obj = linkedHashMap.get(strLJ2);
                            if (obj == null) {
                                obj = 0;
                            }
                            arrayList.add(new C974920bMt(moduleName, strLJ2, ((Number) obj).intValue(), iIntValue));
                            Object obj2 = linkedHashMap.get(strLJ2);
                            if (obj2 == null) {
                                obj2 = 0;
                            }
                            linkedHashMap.put(strLJ2, Integer.valueOf(((Number) obj2).intValue() + 1));
                        }
                    }
                }
            }
        }
        if (nearbyC2FeedDataLJIIZILJ != null && (cardList = nearbyC2FeedDataLJIIZILJ.getCardList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : cardList) {
                if (!Intrinsics.areEqual(((NearbyC2CardData) obj3).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                    arrayList2.add(obj3);
                }
            }
            if (arrayList2.size() > 0 && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJIJI() > 0 && arrayList2 != null) {
                int size = arrayList2.size();
                C974760bMd c974760bMdLIZ3 = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ3 != null) {
                    iLJIJI = c974760bMdLIZ3.LJIJI();
                } else {
                    iLJIJI = 0;
                }
                List<NearbyC2CardData> listSubList = arrayList2.subList(0, RangesKt___RangesKt.coerceAtMost(size, iLJIJI));
                if (listSubList != null) {
                    for (NearbyC2CardData nearbyC2CardData2 : listSubList) {
                        C974760bMd c974760bMdLIZ4 = NearbyC2LynxPreloadExp.LIZ();
                        if (c974760bMdLIZ4 != null && (listLIZJ = c974760bMdLIZ4.LIZJ(nearbyPageType)) != null) {
                            Iterator<C968030bBm> it2 = listLIZJ.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    C968030bBm c968030bBm3 = next;
                                    NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData2.getNearbyC2DynamicCard();
                                    if (nearbyC2DynamicCard3 != null) {
                                        schema = nearbyC2DynamicCard3.getSchema();
                                    } else {
                                        schema = null;
                                    }
                                    if (Intrinsics.areEqual(schema, c968030bBm3.LJ())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C968030bBm c968030bBm4 = next;
                            if (c968030bBm4 != null && (strLJ = c968030bBm4.LJ()) != null) {
                                ModuleName moduleName2 = ModuleName.FEEDS;
                                Object obj4 = linkedHashMap.get(strLJ);
                                if (obj4 == null) {
                                    obj4 = 0;
                                }
                                arrayList.add(new C974920bMt(moduleName2, strLJ, ((Number) obj4).intValue(), 0));
                                Object obj5 = linkedHashMap.get(strLJ);
                                if (obj5 == null) {
                                    obj5 = 0;
                                }
                                linkedHashMap.put(strLJ, Integer.valueOf(((Number) obj5).intValue() + 1));
                            }
                        }
                    }
                }
            }
        }
        arrayList.addAll(LIZ(nearbyPageType, linkedHashMap));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("冷启预加载的配置：");
        sb.append(arrayList);
        LJIILL(StringBuilderCache.release(sb));
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData LJIIZILJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LJIIZILJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData");
    }

    public static void LJIJJLI(Context context, NearbyPageType nearbyPageType) {
        Map<C974330bLw, Map<C974320bLv, Integer>> map = LJII;
        synchronized (map) {
            map.remove(new C974330bLw(context, nearbyPageType));
        }
        Map<C974330bLw, Map<C974320bLv, Integer>> map2 = LJIIIIZZ;
        synchronized (map2) {
            map2.remove(new C974330bLw(context, nearbyPageType));
        }
    }

    public static void LJ(Fragment fragment, NearbyPageType nearbyPageType) {
        C986330bfI c986330bfI;
        String str;
        NearbyC2BulletCard nearbyC2BulletCard;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Context context = fragment.getContext();
        if (context != null) {
            Map map = (Map) ((LinkedHashMap) LJIIIIZZ).get(new C974330bLw(context, nearbyPageType));
            if (map != null) {
                map.clear();
            }
            C984610bcW c984610bcWLIZ = C976310bP8.LIZ(fragment);
            if (c984610bcWLIZ != null && (c986330bfI = c984610bcWLIZ.e) != null) {
                Iterator<RecyclerView.ViewHolder> it = c986330bfI.LJI().iterator();
                while (it.hasNext()) {
                    RecyclerView.ViewHolder next = it.next();
                    if (next instanceof C991940boL) {
                        NearbyC2LynxPresenter nearbyC2LynxPresenter = ((C991940boL) next).s;
                        if (nearbyC2LynxPresenter == null || (nearbyC2BulletCard = nearbyC2LynxPresenter.r) == null || (str = nearbyC2BulletCard.e) == null) {
                            str = "";
                        }
                        LJIJI(context, nearbyPageType, LJIIIIZZ, str, 1);
                    }
                }
            }
        }
    }

    public static void LJIIIIZZ(C1B2O fragment, NearbyPageType nearbyPageType) {
        C974760bMd c974760bMdLIZ;
        Context context;
        List listLIZLLL;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (LJIIIZ() && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJIILJJIL() == 1 && (context = fragment.getContext()) != null) {
            if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
                listLIZLLL = LIZLLL(context, nearbyPageType, true, true);
            } else {
                LJ(fragment, nearbyPageType);
                listLIZLLL = LIZLLL(context, nearbyPageType, true, false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点击tab需要预加载的卡片：");
            sb.append(listLIZLLL);
            LJIILL(StringBuilderCache.release(sb));
            if (C1748690vUu.LIZIZ(listLIZLLL)) {
                RunnableC974870bMo runnableC974870bMo = new RunnableC974870bMo(context, nearbyPageType, listLIZLLL, TriggerAction.INPAGE);
                runnableC974870bMo.LIZJ();
                C978530bSi c978530bSi = C978530bSi.LIZ;
                ALambdaS142S0400000_23 aLambdaS142S0400000_23 = new ALambdaS142S0400000_23(fragment, runnableC974870bMo, context, nearbyPageType, 4);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aLambdaS142S0400000_23);
            }
        }
    }

    public static List LIZ(NearbyPageType nearbyPageType, Map map) {
        ArrayList arrayList;
        List<C968030bBm> listLJFF;
        List<C968030bBm> listLJI;
        ArrayList arrayList2;
        if (!LJIIIZ()) {
            return new ArrayList();
        }
        ArrayList arrayList3 = new ArrayList();
        if (!LJIIIZ()) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            if (C990340bll.LIZJ(nearbyPageType)) {
                C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ != null && (listLJI = c974760bMdLIZ.LJI(nearbyPageType)) != null) {
                    Iterator<C968030bBm> it = listLJI.iterator();
                    while (it.hasNext()) {
                        arrayList.addAll(LIZIZ(map, ModuleName.DIAMOND, it.next()));
                    }
                }
            } else {
                C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ2 != null && (listLJFF = c974760bMdLIZ2.LJFF(nearbyPageType)) != null) {
                    Iterator<C968030bBm> it2 = listLJFF.iterator();
                    while (it2.hasNext()) {
                        arrayList.addAll(LIZIZ(map, ModuleName.DIAMOND, it2.next()));
                    }
                }
            }
        }
        arrayList3.addAll(arrayList);
        if (!LJIIIZ()) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = new ArrayList();
            List listLJIILJJIL = LJIILJJIL(nearbyPageType);
            if (listLJIILJJIL != null) {
                Iterator it3 = listLJIILJJIL.iterator();
                while (it3.hasNext()) {
                    arrayList2.addAll(LIZIZ(map, ModuleName.FEEDS, (C968030bBm) it3.next()));
                }
            }
        }
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(androidx.fragment.app.Fragment r6, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r7) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "nearbyPageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = LJIIIZ()
            if (r0 != 0) goto L11
            return
        L11:
            java.lang.String r0 = "mall_lynx_preload"
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.GrouponPythiaPerfMarkExperiment.LIZ(r0)
            if (r0 == 0) goto L1a
            return
        L1a:
            com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager r0 = com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager.Companion.LIZ(r7)
            r3 = 0
            r5 = 1
            if (r0 == 0) goto L2d
            X.0c3o r0 = r0.LJII
            if (r0 == 0) goto L2d
            boolean r0 = r0.LIZLLL()
            if (r0 != r5) goto L2d
            return
        L2d:
            X.0bMd r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp.LIZ()
            if (r0 == 0) goto Lb0
            int r0 = r0.LJIILIIL()
            if (r0 != r5) goto Lb0
            X.0bMo r0 = com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LJIILL
            if (r0 != 0) goto Lac
            com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LJ = r5
        L3f:
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment.LIZ(r7)
            if (r0 == 0) goto L99
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager> r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager.LJIJ
            com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager r0 = X.C974610bMO.LIZ(r7)
            if (r0 == 0) goto Laa
            boolean r0 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L55:
            if (r0 == 0) goto Laa
            boolean r4 = r0.booleanValue()
        L5b:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager> r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager.f8721O
            com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager r0 = X.C974770bMe.LIZ(r7)
            if (r0 == 0) goto L97
            boolean r1 = r0.LJII(r3)
        L67:
            if (r4 != 0) goto L8e
            if (r1 != 0) goto L8e
            r2 = 0
        L6c:
            boolean r0 = X.C974780bMf.LIZ
            if (r0 == 0) goto L72
            if (r4 != 0) goto L87
        L72:
            if (r1 != 0) goto L87
            r5 = 0
        L75:
            r3 = r5
        L76:
            X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager.LJJLIIIJJI
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager r1 = X.C973550bKg.LIZIZ(r7)
            if (r1 == 0) goto L86
            com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager$doPreloadInPage$1 r0 = new com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager$doPreloadInPage$1
            r0.<init>(r7, r6, r2, r3)
            r1.LIZIZ(r0)
        L86:
            return
        L87:
            boolean r0 = X.C995620buH.LJIILIIL(r7)
            if (r0 == 0) goto L75
            goto L76
        L8e:
            r2 = 1
            boolean r0 = X.C995620buH.LJIILJJIL(r7)
            if (r0 == 0) goto L6c
            r2 = 0
            goto L6c
        L97:
            r1 = 0
            goto L67
        L99:
            X.0bJW<com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager> r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager.LJIJ
            com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedCacheManager r0 = X.C974970bMy.LIZ(r7)
            if (r0 == 0) goto Laa
            boolean r0 = r0.LJI()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L55
        Laa:
            r4 = 0
            goto L5b
        Lac:
            r0.LIZ()
            goto L3f
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LJII(androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):void");
    }

    public static void LJIJJ(Context context, NearbyPageType nearbyPageType) {
        Collection collectionValues;
        Collection collectionValues2;
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map = LJFF;
        synchronized (map) {
            Map map2 = (Map) ((LinkedHashMap) map).get(new C974330bLw(context, nearbyPageType));
            if (map2 != null && (collectionValues2 = map2.values()) != null) {
                Iterator it = collectionValues2.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        InterfaceC973870bLC interfaceC973870bLC = ((C973920bLH) it2.next()).LIZ;
                        if (interfaceC973870bLC != null) {
                            interfaceC973870bLC.LJIILLIIL();
                        }
                    }
                }
            }
            LJFF.remove(new C974330bLw(context, nearbyPageType));
        }
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map3 = LJI;
        synchronized (map3) {
            Map map4 = (Map) ((LinkedHashMap) map3).get(new C974330bLw(context, nearbyPageType));
            if (map4 != null && (collectionValues = map4.values()) != null) {
                Iterator it3 = collectionValues.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = ((List) it3.next()).iterator();
                    while (it4.hasNext()) {
                        InterfaceC973870bLC interfaceC973870bLC2 = ((C973920bLH) it4.next()).LIZ;
                        if (interfaceC973870bLC2 != null) {
                            interfaceC973870bLC2.LJIILLIIL();
                        }
                    }
                }
            }
            LJI.remove(new C974330bLw(context, nearbyPageType));
        }
    }

    public static List LIZIZ(Map map, ModuleName moduleName, C968030bBm c968030bBm) {
        int iIntValue;
        String strLJ = c968030bBm.LJ();
        Integer numLIZ = c968030bBm.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        ArrayList arrayList = new ArrayList();
        if (strLJ != null && strLJ.length() > 0) {
            int iLIZIZ = c968030bBm.LIZIZ();
            while (true) {
                Object obj = map.get(strLJ);
                if (obj == null) {
                    obj = 0;
                }
                if (iLIZIZ <= ((Number) obj).intValue()) {
                    break;
                }
                Object obj2 = map.get(strLJ);
                if (obj2 == null) {
                    obj2 = 0;
                }
                int iIntValue2 = ((Number) obj2).intValue();
                map.put(strLJ, Integer.valueOf(iIntValue2 + 1));
                arrayList.add(new C974920bMt(moduleName, strLJ, iIntValue2, iIntValue));
            }
        }
        return arrayList;
    }

    public static void LJIJ(C974330bLw c974330bLw, C974320bLv c974320bLv, C973920bLH c973920bLH) {
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map = LJFF;
        synchronized (map) {
            if (c973920bLH == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预加载产物放入缓存池，对应的页面类型为");
            sb.append(c974330bLw);
            sb.append(",key为");
            sb.append(c974320bLv);
            sb.append(",预加载产物为");
            sb.append(c973920bLH);
            LJIILL(StringBuilderCache.release(sb));
            if (map.containsKey(c974330bLw)) {
                Map map2 = (Map) ((LinkedHashMap) map).get(c974330bLw);
                if (map2 == null) {
                    map.put(c974330bLw, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH))));
                } else {
                    List list = (List) map2.get(c974320bLv);
                    if (list == null) {
                        map2.put(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH));
                    } else {
                        list.add(c973920bLH);
                    }
                }
            } else {
                map.put(c974330bLw, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c974320bLv, CollectionsKt__CollectionsKt.mutableListOf(c973920bLH))));
            }
        }
    }

    public final InterfaceC973870bLC LJIIL(Context context, NearbyPageType nearbyPageType, String url) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!LJIIIZ()) {
            LJIL(-1, null, nearbyPageType, url, "preload");
            return null;
        }
        Map<String, Integer> map = LJIILIIL;
        Integer num = (Integer) ((LinkedHashMap) map).get(url);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(url, Integer.valueOf(iIntValue + 1));
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map2 = LJFF;
        synchronized (map2) {
            Map map3 = (Map) ((LinkedHashMap) map2).get(new C974330bLw(context, nearbyPageType));
            if (map3 != null && !map3.isEmpty()) {
                List list = (List) map3.get(new C974320bLv(url));
                if (list != null && !list.isEmpty()) {
                    C973920bLH c973920bLH = (C973920bLH) list.remove(0);
                    InterfaceC973870bLC interfaceC973870bLC = c973920bLH.LIZ;
                    if (interfaceC973870bLC == null) {
                        LJIL(-4, null, nearbyPageType, url, "preload");
                        return null;
                    }
                    if (!interfaceC973870bLC.isPreloadSuccess()) {
                        LJIL(-5, null, nearbyPageType, url, "preload");
                        return null;
                    }
                    InterfaceC973870bLC interfaceC973870bLC2 = c973920bLH.LIZ;
                    LJIL(1, c973920bLH.LIZIZ, nearbyPageType, url, "preload");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("触发了获取缓存，对应的url为");
                    sb.append(url);
                    sb.append(",预加载产物为");
                    sb.append(interfaceC973870bLC2);
                    LJIILL(StringBuilderCache.release(sb));
                    return interfaceC973870bLC2;
                }
                LJIL(-3, null, nearbyPageType, url, "preload");
                return null;
            }
            LJIL(-2, null, nearbyPageType, url, "preload");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static List LIZLLL(Context context, NearbyPageType nearbyPageType, boolean z, boolean z2) {
        T tEmptyMap;
        int iIntValue;
        int iIntValue2;
        T tEmptyMap2;
        T tEmptyMap3;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = MapsKt__MapsKt.emptyMap();
        Map<C974330bLw, Map<C974320bLv, List<C973920bLH>>> map = LJFF;
        synchronized (map) {
            Map map2 = (Map) ((LinkedHashMap) map).get(new C974330bLw(context, nearbyPageType));
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Object obj : map2.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), Integer.valueOf(((List) ((Map.Entry) obj).getValue()).size()));
                }
                tEmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                for (Object obj2 : linkedHashMap.entrySet()) {
                    tEmptyMap.put(((C974320bLv) ((Map.Entry) obj2).getKey()).LIZ, ((Map.Entry) obj2).getValue());
                }
            } else {
                tEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            objectRef.element = tEmptyMap;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已经预加载的卡片有：");
        sb.append(objectRef.element);
        LJIILL(StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = MapsKt__MapsKt.emptyMap();
        if (!z) {
            Map<C974330bLw, Map<C974320bLv, Integer>> map3 = LJII;
            synchronized (map3) {
                Map map4 = (Map) ((LinkedHashMap) map3).get(new C974330bLw(context, nearbyPageType));
                if (map4 != null) {
                    tEmptyMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map4.size()));
                    for (Object obj3 : map4.entrySet()) {
                        tEmptyMap3.put(((C974320bLv) ((Map.Entry) obj3).getKey()).LIZ, ((Map.Entry) obj3).getValue());
                    }
                } else {
                    tEmptyMap3 = MapsKt__MapsKt.emptyMap();
                }
                objectRef2.element = tEmptyMap3;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("已经加载的卡片有：");
            sb2.append(objectRef2.element);
            LJIILL(StringBuilderCache.release(sb2));
        }
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = MapsKt__MapsKt.emptyMap();
        if (!z2) {
            Map<C974330bLw, Map<C974320bLv, Integer>> map5 = LJIIIIZZ;
            synchronized (map5) {
                Map map6 = (Map) ((LinkedHashMap) map5).get(new C974330bLw(context, nearbyPageType));
                if (map6 != null) {
                    tEmptyMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map6.size()));
                    for (Object obj4 : map6.entrySet()) {
                        tEmptyMap2.put(((C974320bLv) ((Map.Entry) obj4).getKey()).LIZ, ((Map.Entry) obj4).getValue());
                    }
                } else {
                    tEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                objectRef3.element = tEmptyMap2;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("在RecyclerViewPool中的卡片有：");
            sb3.append(objectRef3.element);
            LJIILL(StringBuilderCache.release(sb3));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = ((Map) objectRef.element).entrySet().iterator();
        while (true) {
            int iIntValue3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Integer num = (Integer) linkedHashMap2.get(entry.getKey());
            if (num != null) {
                iIntValue3 = num.intValue();
            }
            linkedHashMap2.put(key, Integer.valueOf(iIntValue3 + ((Number) entry.getValue()).intValue()));
        }
        for (Map.Entry entry2 : ((Map) objectRef2.element).entrySet()) {
            Object key2 = entry2.getKey();
            Integer num2 = (Integer) linkedHashMap2.get(entry2.getKey());
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            linkedHashMap2.put(key2, Integer.valueOf(iIntValue2 + ((Number) entry2.getValue()).intValue()));
        }
        for (Map.Entry entry3 : ((Map) objectRef3.element).entrySet()) {
            Object key3 = entry3.getKey();
            Integer num3 = (Integer) linkedHashMap2.get(entry3.getKey());
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap2.put(key3, Integer.valueOf(iIntValue + ((Number) entry3.getValue()).intValue()));
        }
        if (!LJIIIZ()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List listLJIILIIL = LJIILIIL(nearbyPageType);
        if (listLJIILIIL == null) {
            return arrayList;
        }
        Iterator it2 = listLJIILIIL.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(LIZIZ(linkedHashMap2, ModuleName.FEEDS, (C968030bBm) it2.next()));
        }
        return arrayList;
    }

    public static void LJIJI(Context context, NearbyPageType nearbyPageType, Map recorder, String url, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(url, "url");
        C974330bLw c974330bLw = new C974330bLw(context, nearbyPageType);
        if (!recorder.containsKey(c974330bLw)) {
            recorder.put(c974330bLw, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) recorder).get(c974330bLw);
        C974320bLv c974320bLv = new C974320bLv(url);
        int iIntValue = 0;
        if (map != null) {
            if (map.containsKey(c974320bLv)) {
                Integer num = (Integer) map.get(c974320bLv);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                map.put(c974320bLv, Integer.valueOf(iIntValue + i));
                return;
            }
            map.put(c974320bLv, Integer.valueOf(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(final int r7, final com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction r8, final com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r9, final java.lang.String r10, final java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager.LJIL(int, com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String, java.lang.String):void");
    }
}
