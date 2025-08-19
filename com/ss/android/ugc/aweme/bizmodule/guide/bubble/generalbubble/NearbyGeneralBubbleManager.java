package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import X.AbstractC21647719h2;
import X.C1002310c54;
import X.C1003980c7l;
import X.C1004600c8l;
import X.C1004610c8m;
import X.C1004620c8n;
import X.C1004670c8s;
import X.C1004730c8y;
import X.C1004810c96;
import X.C1009520cGh;
import X.C1021840caZ;
import X.C1267020iy1;
import X.C2401111IsM;
import X.C565630M0g;
import X.C788130Up6;
import X.C972480bIx;
import X.C979750bUg;
import X.C983070ba2;
import X.C984150bbm;
import X.C989900bl3;
import X.C993790brK;
import X.InterfaceC1005800cAh;
import Y.ACallableS118S0200000_23;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.guidescene.NearbyGuideSceneTriggerManager;
import com.ss.android.ugc.aweme.collect.util.PollingServiceImpl;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleUploadImpressionScene;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleManager {
    public static final NearbyGeneralBubbleManager LIZ = new NearbyGeneralBubbleManager();
    public static final Object LIZIZ = new Object();
    public static final ArrayList<NearbyGeneralBubbleStruct> LIZJ = new ArrayList<>();
    public static final C1004610c8m LIZLLL = new C1004610c8m(NearbyPageType.TAB_GROUP_BUY);
    public static final C1004610c8m LJ = new C1004610c8m(NearbyPageType.TAB_NEARBY);
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(383));

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        PollingServiceImpl.LIZJ().LIZ(str);
    }

    public static void LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null) {
            c1004610c8mLJIIL.LIZIZ(null);
        }
    }

    public static NearbyGeneralBubbleStruct LJFF(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null) {
            return c1004610c8mLJIIL.LJFF;
        }
        return null;
    }

    public static String LJIIJ(NearbyPageType pageType) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null && (nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF) != null) {
            return nearbyGeneralBubbleStruct.getBubbleId();
        }
        return null;
    }

    public static C1004610c8m LJIIL(int i) {
        if (C979750bUg.LJIIIIZZ(i)) {
            return LJ;
        }
        if (C979750bUg.LJ(i, 0) == NearbyPageType.TAB_GROUP_BUY) {
            return LIZLLL;
        }
        return null;
    }

    public static void LJIJJLI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "triggerWhenBackToMainHot");
        if (!LJIILLIIL(activity, true)) {
            return;
        }
        NearbyGuideSceneTriggerManager.LIZ(activity, new C1004620c8n());
    }

    public static int LJIIIZ(NearbyPageType pageType) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Integer firstPullScene;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null && (nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF) != null && (firstPullScene = nearbyGeneralBubbleStruct.getFirstPullScene()) != null) {
            return firstPullScene.intValue();
        }
        return 0;
    }

    public static int LJIIJJI(NearbyPageType pageType) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Integer type;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null && (nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF) != null && (type = nearbyGeneralBubbleStruct.getType()) != null) {
            return type.intValue();
        }
        return -2;
    }

    public static void LJIJI(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        ImpressionData.Type type = ImpressionData.Type.AUTO_DISAPPEAR;
        String exposeMsg = nearbyGeneralBubbleStruct.getExposeMsg();
        if (exposeMsg == null) {
            exposeMsg = "";
        }
        c2401111IsM.LLLLII(C984150bbm.LIZ(new ImpressionData(type, "nearby#bubble", exposeMsg, nearbyGeneralBubbleStruct.getImpressionSvrData()), 7));
    }

    public static boolean LJIILL(NearbyGeneralBubbleStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Keva keva = C1003980c7l.LIZ;
        List<NearbyGeneralBubbleFrequencyBean> freqKeyArray = struct.getFreqKeyArray();
        boolean z = false;
        if (freqKeyArray != null) {
            boolean zLJ = false;
            for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean : freqKeyArray) {
                zLJ = C983070ba2.LJ(nearbyGeneralBubbleFrequencyBean);
                if (!zLJ) {
                    Integer type = struct.getType();
                    if (type != null) {
                        C1004730c8y.LIZJ(type.intValue(), "reason_beyond_frequency_self", struct.getBubbleAction(), struct.getAttribute(), struct);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isCanShowInFrequency false: ");
                    sb.append(nearbyGeneralBubbleFrequencyBean);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                    return false;
                }
            }
            z = zLJ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isCanShowInFrequency: ");
        sb2.append(z);
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb2));
        return z;
    }

    public static void LJIL(NearbyGeneralBubbleStruct bubbleStruct) {
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        Integer sceneType = bubbleStruct.getSceneType();
        if (sceneType != null && sceneType.intValue() > 0) {
            Keva keva = C1003980c7l.LIZ;
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(C979750bUg.LJ(bubbleStruct.getPageType(), 0));
            if (nearbyTabDotInfoLJIIIZ != null && (nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble()) != null && Intrinsics.areEqual(nearbyGeneralBubble.getSceneType(), bubbleStruct.getSceneType())) {
                NearbyGeneralBubbleDoubleCheckManager.LIZ(nearbyGeneralBubble, 2, new ALambdaS496S0200000_23(nearbyGeneralBubble, bubbleStruct, 36));
            }
        }
    }

    public static void LIZLLL(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        C1004610c8m c1004610c8m;
        long jLongValue;
        long jLongValue2;
        if (nearbyGeneralBubbleStruct == null || C979750bUg.LJIIIIZZ(nearbyGeneralBubbleStruct.getPageType())) {
            c1004610c8m = LJ;
        } else {
            c1004610c8m = LIZLLL;
        }
        c1004610c8m.LIZ("create");
        if (nearbyGeneralBubbleStruct != null) {
            String bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
            Integer type = nearbyGeneralBubbleStruct.getType();
            Long redDotRemoveTime = nearbyGeneralBubbleStruct.getRedDotRemoveTime();
            if (redDotRemoveTime != null) {
                jLongValue = redDotRemoveTime.longValue();
            } else {
                jLongValue = 0;
            }
            Long redDotRemoveTimestamp = nearbyGeneralBubbleStruct.getRedDotRemoveTimestamp();
            if (redDotRemoveTimestamp != null) {
                jLongValue2 = redDotRemoveTimestamp.longValue();
            } else {
                jLongValue2 = 0;
            }
            long j = 1000;
            long jCurrentTimeMillis = jLongValue2 - (System.currentTimeMillis() / j);
            if (jCurrentTimeMillis > 0 && (jLongValue <= 0 || 1 > jLongValue || jLongValue >= jCurrentTimeMillis)) {
                jLongValue = jCurrentTimeMillis;
            }
            if (bubbleId != null && type != null && jLongValue > 0) {
                c1004610c8m.LIZIZ = new C1004670c8s(bubbleId, type.intValue(), c1004610c8m.LJFF, c1004610c8m.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("crateDotDismissAutoTask bubbleType = ");
                sb.append(nearbyGeneralBubbleStruct.getType());
                sb.append(", bubbleId = ");
                sb.append(nearbyGeneralBubbleStruct.getBubbleId());
                sb.append("，remove time = ");
                sb.append(jLongValue);
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                if (c1004610c8m.LIZJ == null) {
                    c1004610c8m.LIZJ = new PthreadTimer("NearbyGeneralBubbleManagerTab");
                }
                PthreadTimer pthreadTimer = c1004610c8m.LIZJ;
                if (pthreadTimer != null) {
                    pthreadTimer.schedule(c1004610c8m.LIZIZ, jLongValue * j);
                }
            }
        }
    }

    public static void LJ(NearbyGeneralBubbleStruct bubbleStruct) {
        int i;
        boolean z;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        String bubbleId = bubbleStruct.getBubbleId();
        Integer type = bubbleStruct.getType();
        if (bubbleId != null && type != null) {
            type.intValue();
            boolean z2 = false;
            NearbyPageType nearbyPageTypeLJ = C979750bUg.LJ(bubbleStruct.getPageType(), 0);
            synchronized (LIZIZ) {
                Iterator<NearbyGeneralBubbleStruct> it = LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                i = 0;
                while (it.hasNext()) {
                    NearbyGeneralBubbleStruct next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (Intrinsics.areEqual(next.getBubbleId(), bubbleId)) {
                        it.remove();
                        i = 1;
                    }
                }
            }
            Keva keva = C1003980c7l.LIZ;
            if (C1003980c7l.LJIIJJI(type.intValue(), nearbyPageTypeLJ) && Intrinsics.areEqual(LJIIJ(nearbyPageTypeLJ), bubbleId)) {
                z = true;
            } else {
                z = false;
            }
            if (C1003980c7l.LJIIIZ(nearbyPageTypeLJ) != null) {
                z2 = true;
            }
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(nearbyPageTypeLJ);
            if (z) {
                NearbyDotRemoveEvent nearbyDotRemoveEvent = NearbyDotRemoveEvent.GENERAL_MESSAGE;
                LJIILJJIL(nearbyDotRemoveEvent.getValue(), nearbyPageTypeLJ, bubbleStruct);
                LIZIZ(bubbleId);
                LIZ(nearbyPageTypeLJ, "hide_dot");
                if (z2) {
                    NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                    int value = nearbyDotRemoveEvent.getValue();
                    if (nearbyTabDotInfoLJIIIZ != null) {
                        nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                    } else {
                        nearbyGeneralBubble = null;
                    }
                    nearbyGeneralDotManager.getClass();
                    NearbyGeneralDotManager.LIZLLL(value, nearbyPageTypeLJ, nearbyGeneralBubble);
                }
                i += 2;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("remove_result", i);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("general_guide_callback_msg_monitor", mapBuilder);
            int uploadImpressionScene = bubbleStruct.getUploadImpressionScene();
            if (uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR.getValue() || uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR_OR_CLICK.getValue()) {
                LJIJI(bubbleStruct);
            }
        }
    }

    public static HashMap LJII(NearbyPageType pageType) {
        String extraDiamondTrackParam;
        boolean z;
        String noticeCategory;
        String str;
        HashMap<String, String> map;
        String bubbleTypeCategory;
        HashMap<String, String> map2;
        String bubbleTypeCategory2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map3 = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        String noticeCategory2 = null;
        if (c1004610c8mLJIIL == null) {
            return null;
        }
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF;
        if (nearbyGeneralBubbleStruct != null) {
            extraDiamondTrackParam = nearbyGeneralBubbleStruct.getExtraDiamondTrackParam();
        } else {
            extraDiamondTrackParam = null;
        }
        if (c1004610c8mLJIIL.LJ == null && StringUtilsKt.isNonNullOrEmpty(extraDiamondTrackParam)) {
            try {
                HashMap<String, String> map4 = (HashMap) new Gson().fromJson(extraDiamondTrackParam, new TypeToken<HashMap<String, String>>() { // from class: X.089x
                }.getType());
                c1004610c8mLJIIL.LJ = map4;
                boolean z2 = true;
                if (map4 != null && !map4.containsKey("bubble_type_category")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = c1004610c8mLJIIL.LJFF;
                    if (nearbyGeneralBubbleStruct2 != null) {
                        bubbleTypeCategory = nearbyGeneralBubbleStruct2.getBubbleTypeCategory();
                    } else {
                        bubbleTypeCategory = null;
                    }
                    if (C1009520cGh.LIZ(bubbleTypeCategory) && (map2 = c1004610c8mLJIIL.LJ) != null) {
                        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = c1004610c8mLJIIL.LJFF;
                        if (nearbyGeneralBubbleStruct3 == null || (bubbleTypeCategory2 = nearbyGeneralBubbleStruct3.getBubbleTypeCategory()) == null) {
                            bubbleTypeCategory2 = "";
                        }
                        map2.put("bubble_type_category", bubbleTypeCategory2);
                    }
                }
                HashMap<String, String> map5 = c1004610c8mLJIIL.LJ;
                if (map5 == null || map5.containsKey("notice_category")) {
                    z2 = false;
                }
                if (z2) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4 = c1004610c8mLJIIL.LJFF;
                    if (nearbyGeneralBubbleStruct4 != null) {
                        noticeCategory = nearbyGeneralBubbleStruct4.getNoticeCategory();
                    } else {
                        noticeCategory = null;
                    }
                    if (C1009520cGh.LIZ(noticeCategory)) {
                        HashMap<String, String> map6 = c1004610c8mLJIIL.LJ;
                        if (map6 != null) {
                            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct5 = c1004610c8mLJIIL.LJFF;
                            if (nearbyGeneralBubbleStruct5 != null) {
                                noticeCategory2 = nearbyGeneralBubbleStruct5.getNoticeCategory();
                            }
                            Intrinsics.checkNotNull(noticeCategory2);
                            map6.put("notice_category", noticeCategory2);
                        }
                    } else {
                        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(c1004610c8mLJIIL.LIZ);
                        if (c993790brKLJIIL != null) {
                            str = c993790brKLJIIL.LJI;
                        } else {
                            str = null;
                        }
                        if (C1009520cGh.LIZ(str) && (map = c1004610c8mLJIIL.LJ) != null) {
                            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(c1004610c8mLJIIL.LIZ);
                            if (c993790brKLJIIL2 != null) {
                                noticeCategory2 = c993790brKLJIIL2.LJI;
                            }
                            Intrinsics.checkNotNull(noticeCategory2);
                            map.put("notice_category", noticeCategory2);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea40", "glasbubexdia1trapar", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExtraDiamondTrackParam error. ");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
            }
        }
        return c1004610c8mLJIIL.LJ;
    }

    public static ConcurrentHashMap LJIIIIZZ(NearbyPageType pageType) {
        String extraFeedTrackParam;
        boolean z;
        String noticeCategory;
        String str;
        ConcurrentHashMap<String, String> concurrentHashMap;
        String bubbleTypeCategory;
        ConcurrentHashMap<String, String> concurrentHashMap2;
        String bubbleTypeCategory2;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        String noticeCategory2 = null;
        if (c1004610c8mLJIIL == null) {
            return null;
        }
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF;
        if (nearbyGeneralBubbleStruct != null) {
            extraFeedTrackParam = nearbyGeneralBubbleStruct.getExtraFeedTrackParam();
        } else {
            extraFeedTrackParam = null;
        }
        if (c1004610c8mLJIIL.LIZLLL == null && StringUtilsKt.isNonNullOrEmpty(extraFeedTrackParam)) {
            try {
                ConcurrentHashMap<String, String> concurrentHashMap3 = (ConcurrentHashMap) new Gson().fromJson(extraFeedTrackParam, new TypeToken<ConcurrentHashMap<String, String>>() { // from class: X.0Awz
                }.getType());
                c1004610c8mLJIIL.LIZLLL = concurrentHashMap3;
                boolean z2 = true;
                if (concurrentHashMap3 != null && !concurrentHashMap3.containsKey("bubble_type_category")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = c1004610c8mLJIIL.LJFF;
                    if (nearbyGeneralBubbleStruct2 != null) {
                        bubbleTypeCategory = nearbyGeneralBubbleStruct2.getBubbleTypeCategory();
                    } else {
                        bubbleTypeCategory = null;
                    }
                    if (C1009520cGh.LIZ(bubbleTypeCategory) && (concurrentHashMap2 = c1004610c8mLJIIL.LIZLLL) != null) {
                        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = c1004610c8mLJIIL.LJFF;
                        if (nearbyGeneralBubbleStruct3 == null || (bubbleTypeCategory2 = nearbyGeneralBubbleStruct3.getBubbleTypeCategory()) == null) {
                            bubbleTypeCategory2 = "";
                        }
                        concurrentHashMap2.put("bubble_type_category", bubbleTypeCategory2);
                    }
                }
                ConcurrentHashMap<String, String> concurrentHashMap4 = c1004610c8mLJIIL.LIZLLL;
                if (concurrentHashMap4 == null || concurrentHashMap4.containsKey("notice_category")) {
                    z2 = false;
                }
                if (z2) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4 = c1004610c8mLJIIL.LJFF;
                    if (nearbyGeneralBubbleStruct4 != null) {
                        noticeCategory = nearbyGeneralBubbleStruct4.getNoticeCategory();
                    } else {
                        noticeCategory = null;
                    }
                    if (C1009520cGh.LIZ(noticeCategory)) {
                        ConcurrentHashMap<String, String> concurrentHashMap5 = c1004610c8mLJIIL.LIZLLL;
                        if (concurrentHashMap5 != null) {
                            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct5 = c1004610c8mLJIIL.LJFF;
                            if (nearbyGeneralBubbleStruct5 != null) {
                                noticeCategory2 = nearbyGeneralBubbleStruct5.getNoticeCategory();
                            }
                            Intrinsics.checkNotNull(noticeCategory2);
                            concurrentHashMap5.put("notice_category", noticeCategory2);
                        }
                    } else {
                        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(c1004610c8mLJIIL.LIZ);
                        if (c993790brKLJIIL != null) {
                            str = c993790brKLJIIL.LJI;
                        } else {
                            str = null;
                        }
                        if (C1009520cGh.LIZ(str) && (concurrentHashMap = c1004610c8mLJIIL.LIZLLL) != null) {
                            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(c1004610c8mLJIIL.LIZ);
                            if (c993790brKLJIIL2 != null) {
                                noticeCategory2 = c993790brKLJIIL2.LJI;
                            }
                            Intrinsics.checkNotNull(noticeCategory2);
                            concurrentHashMap.put("notice_category", noticeCategory2);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea40", "glasbubexfetrapar", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExtraFeedTrackParam error. ");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
            }
        }
        return c1004610c8mLJIIL.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015b A[PHI: r2
      0x015b: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v8 java.lang.String) binds: [B:54:0x0158, B:42:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct LJIILIIL(int r12) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIILIIL(int):com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct");
    }

    public static void LIZ(NearbyPageType pageType, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        if (C979750bUg.LJFF(pageType) == NearbyPageType.TAB_NEARBY) {
            LJ.LIZ(str);
        } else {
            LIZLLL.LIZ(str);
        }
    }

    public static String LJI(Integer num, NearbyPageType pageType) {
        Integer type;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL == null || num == null) {
            return null;
        }
        num.intValue();
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = c1004610c8mLJIIL.LJFF;
        if (nearbyGeneralBubbleStruct2 != null) {
            type = nearbyGeneralBubbleStruct2.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(num, type) || (nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF) == null) {
            return null;
        }
        return nearbyGeneralBubbleStruct.getBubbleTypeCategory();
    }

    public static boolean LJIILLIIL(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!LJIIZILJ(activity, z)) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
        if (interfaceC1005800cAh == null || interfaceC1005800cAh.isUnderRecommendFeed(false)) {
            return true;
        }
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "don't trigger: is not Under RecommendFeed");
        return false;
    }

    public static boolean LJIJ(int i, Integer num) {
        if (num == null) {
            return true;
        }
        if (i == 2) {
            if ((num.intValue() & 2) != 0) {
                return true;
            }
            return false;
        }
        if (i == 1) {
            if ((num.intValue() & 1) != 0 || (num.intValue() & 2) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIZILJ(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "don't trigger: is Finishing");
            return false;
        }
        if (!z && activity.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "don't trigger: is not resumed");
            return false;
        }
        if (!MainActivityTabServiceImpl.LJI().isUnderMainTab(activity)) {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "don't trigger: is not main tab");
            return false;
        }
        AbstractC21647719h2.w.getClass();
        if (!C565630M0g.LIZ(activity).isCurrentPager("page_feed")) {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "don't trigger: is not feed");
            return false;
        }
        return true;
    }

    public static void LJIJJ(FragmentActivity activity, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (nearbyGeneralBubbleStruct != null) {
            C1267020iy1.LIZ(C1004600c8l.LIZJ(GuideScene.SHOW, nearbyGeneralBubbleStruct));
            if (C1004810c96.LIZJ()) {
                Integer type = nearbyGeneralBubbleStruct.getType();
                if (type != null) {
                    C1004730c8y.LIZJ(type.intValue(), "reason_nearby_bubble_is_showing", nearbyGeneralBubbleStruct.getBubbleAction(), nearbyGeneralBubbleStruct.getAttribute(), nearbyGeneralBubbleStruct);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerScene: trigger bubble action: ");
            sb.append(nearbyGeneralBubbleStruct.getBubbleAction());
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NearbyGeneralBubbleManager$triggerBubble$2(nearbyGeneralBubbleStruct, activity, null), 2, null);
        }
    }

    public static void LJIILJJIL(int i, NearbyPageType pageType, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C1021840caZ.LIZJ(pageType, nearbyGeneralBubbleStruct, false, i);
        C1003980c7l.LJIILJJIL(pageType);
        C1003980c7l.LIZLLL(pageType);
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.clearUndertakeParams();
        }
    }

    public static void LJJI(Context context, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, int i) {
        String exposeMsg;
        JSONObject jSONObjectPut;
        if (context == null) {
            return;
        }
        String impressionSvrData = null;
        if (nearbyGeneralBubbleStruct != null) {
            exposeMsg = nearbyGeneralBubbleStruct.getExposeMsg();
            impressionSvrData = nearbyGeneralBubbleStruct.getImpressionSvrData();
        } else {
            exposeMsg = null;
        }
        if (i == 0) {
            try {
                if (!StringUtilsKt.isNonNullOrEmpty(exposeMsg)) {
                    jSONObjectPut = new JSONObject().put("expose_timestamp", System.currentTimeMillis() / 1000);
                } else {
                    if (exposeMsg == null) {
                        exposeMsg = "";
                    }
                    jSONObjectPut = new JSONObject(exposeMsg).put("expose_timestamp", System.currentTimeMillis() / 1000);
                }
                Task.call(new ACallableS118S0200000_23(context, jSONObjectPut, 2), Task.BACKGROUND_EXECUTOR);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea54", "upgenbubs", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadGeneralBubbleShow error: ");
                sb.append(th.getMessage());
                StringBuilderCache.release(sb);
                return;
            }
        }
        try {
            Task.call(new ACallableS118S0200000_23(context, C984150bbm.LIZ(new ImpressionData(ImpressionData.Type.EXPOSE, "nearby#bubble", String.valueOf(exposeMsg), impressionSvrData), 7), 3), Task.BACKGROUND_EXECUTOR);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.gu.bub.gen1.nea54", "upgenbubs", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadGeneralBubbleShow error: ");
            sb2.append(th2.getMessage());
            StringBuilderCache.release(sb2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJ(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r20, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r21, X.C1005140c9d r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJJ(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, X.0c9d, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
