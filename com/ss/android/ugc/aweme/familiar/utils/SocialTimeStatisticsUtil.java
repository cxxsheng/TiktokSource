package com.ss.android.ugc.aweme.familiar.utils;

import X.C1024180ceL;
import X.C21420818lX;
import X.CallableC21420718lW;
import Y.ACallableS4S1001000_44;
import Y.AConsumerS131S0100000_44;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes40.dex */
public final class SocialTimeStatisticsUtil {
    public static final SocialTimeStatisticsUtil LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Gson LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, C21420818lX>> LJFF;
    public static Disposable LJI;
    public static final C1024180ceL LJII;
    public static boolean LJIIIIZZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SocialTimeStatisticsUtil.class, "stashedSocialSceneData", "getStashedSocialSceneData()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new SocialTimeStatisticsUtil();
        LIZJ = GsonProvider.CC.get().getGson();
        LJFF = new ConcurrentHashMap<>();
        LJII = new C1024180ceL(10, "unreported_social_scene_data", true);
        LJII();
    }

    public static void LJII() {
        Disposable disposable = LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        LJI = Observable.interval(30L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(130), 38));
    }

    public final void LJIIIIZZ() {
        String json;
        ConcurrentHashMap<Integer, C21420818lX> concurrentHashMap;
        Collection<C21420818lX> collectionValues;
        System.currentTimeMillis();
        String str = LIZLLL;
        if (str != null && (concurrentHashMap = LJFF.get(str)) != null && (collectionValues = concurrentHashMap.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (!((C21420818lX) obj).LIZLLL) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C21420818lX c21420818lX = (C21420818lX) it.next();
                arrayList2.add(new C21420818lX(c21420818lX.LIZIZ, c21420818lX.LIZJ, c21420818lX.LIZ, false));
            }
            LIZ.getClass();
            try {
                json = LIZJ.toJson(arrayList2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.ut.soc18", "obj2j", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (json == null) {
                json = "";
            }
        } else {
            json = "";
        }
        LJII.LIZIZ(this, LIZIZ[0], json);
    }

    public static void LJI(String enterFrom, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LJ(aweme, enterFrom)) {
            Task.callInBackground(new ACallableS4S1001000_44(enterFrom, -1, 0));
            return;
        }
        String str = LIZLLL;
        if (str == null) {
            return;
        }
        LIZLLL(LIZ, str, -1);
    }

    public static boolean LJ(Aweme aweme, String str) {
        User author;
        if (!Intrinsics.areEqual(str, "homepage_familiar")) {
            if (Intrinsics.areEqual(str, "homepage_hot")) {
                RelationService relationService = RelationService.INSTANCE;
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                if (!relationService.isUserFamiliar(author) && (aweme == null || !aweme.isFamiliar())) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static void LIZ(String str, int i) {
        C21420818lX c21420818lX;
        if (i == -1) {
            LIZ(str, 0);
            LIZ(str, 1);
            return;
        }
        ConcurrentHashMap<String, ConcurrentHashMap<Integer, C21420818lX>> concurrentHashMap = LJFF;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<Integer, C21420818lX> concurrentHashMap2 = concurrentHashMap.get(str);
        if (concurrentHashMap2 != null) {
            c21420818lX = concurrentHashMap2.get(Integer.valueOf(i));
        } else {
            c21420818lX = null;
        }
        if (!Intrinsics.areEqual(LIZLLL, str)) {
            LJ = LIZLLL;
            LIZLLL = str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ConcurrentHashMap<Integer, C21420818lX>> entry : concurrentHashMap.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), LIZLLL)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            LIZ.LIZIZ(-1, (String) ((Map.Entry) it.next()).getKey(), false);
        }
        if (i == 1) {
            LIZ(str, 0);
        }
        if (c21420818lX != null) {
            if (c21420818lX.LIZLLL && c21420818lX.LIZLLL) {
                c21420818lX.LIZIZ = System.currentTimeMillis();
                c21420818lX.LIZLLL = false;
                return;
            }
            return;
        }
        ConcurrentHashMap<Integer, C21420818lX> concurrentHashMap3 = LJFF.get(str);
        if (concurrentHashMap3 != null) {
            concurrentHashMap3.put(Integer.valueOf(i), new C21420818lX(System.currentTimeMillis(), i, str, false));
        }
    }

    public static void LIZLLL(SocialTimeStatisticsUtil socialTimeStatisticsUtil, String sceneName, int i) {
        socialTimeStatisticsUtil.getClass();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Task.callInBackground(new CallableC21420718lW(sceneName, i, false));
    }

    public final void LIZIZ(int i, String str, boolean z) {
        if (i == 0) {
            LIZIZ(1, str, false);
        }
        ConcurrentHashMap<Integer, C21420818lX> concurrentHashMap = LJFF.get(str);
        if (concurrentHashMap != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Integer, C21420818lX> entry : concurrentHashMap.entrySet()) {
                SocialTimeStatisticsUtil socialTimeStatisticsUtil = LIZ;
                int iIntValue = entry.getKey().intValue();
                socialTimeStatisticsUtil.getClass();
                if (i == -1 || iIntValue == i) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                SocialTimeStatisticsUtil socialTimeStatisticsUtil2 = LIZ;
                C21420818lX c21420818lX = (C21420818lX) entry2.getValue();
                synchronized (socialTimeStatisticsUtil2) {
                    if (!c21420818lX.LIZLLL) {
                        LJFF(socialTimeStatisticsUtil2, c21420818lX.LIZ, c21420818lX.LIZJ, c21420818lX.LIZIZ);
                        c21420818lX.LIZLLL = true;
                        socialTimeStatisticsUtil2.LJIIIIZZ();
                    }
                }
            }
        }
        if (Intrinsics.areEqual(str, "shoot") && Intrinsics.areEqual(LIZLLL, "shoot") && z) {
            String str2 = LJ;
            if (str2 != null) {
                LIZ.getClass();
                LIZ(str2, -1);
            }
            LJ = null;
        }
    }

    public static void LJFF(SocialTimeStatisticsUtil socialTimeStatisticsUtil, String str, int i, long j) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("type", i);
        eventMapBuilderNewBuilder.appendParam("duration", iCurrentTimeMillis);
        if (i == 1) {
            eventMapBuilderNewBuilder.appendParam("action_type", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("social_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil", "com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil", "mobSocialTime", "(Ljava/lang/String;IJLjava/lang/Integer;)V", "0");
    }
}
