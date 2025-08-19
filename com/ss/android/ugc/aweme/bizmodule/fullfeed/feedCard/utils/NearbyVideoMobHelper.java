package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import X.C09E0;
import X.C1006140cBF;
import X.C1009520cGh;
import X.C972480bIx;
import X.C972830bJW;
import X.C979750bUg;
import X.C985020bdB;
import X.C989900bl3;
import X.C993790brK;
import X.C993850brQ;
import X.C997130bwi;
import X.C997300bwz;
import X.C997310bx0;
import X.C997330bx2;
import X.C997440bxD;
import X.C997450bxE;
import X.C997670bxa;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.NearbyC2CardMobUtilsOpt;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.guesslike.detail.GuessLikeInnerMobExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyVideoMobHelper implements INearbyVideoMobHelper {
    public static final NearbyVideoMobHelper LIZ = new NearbyVideoMobHelper();

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final String injectCommonTransInfo() {
        return LIZLLL(null);
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final String injectLifeExtraInfo() {
        return LJIIIIZZ(null, null);
    }

    public static String LJII() {
        String name;
        if (C1006140cBF.LJIIIZ() != null) {
            return C1006140cBF.LJIIIZ().getName();
        }
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        if (cityBeanLIZ != null && (name = cityBeanLIZ.getName()) != null) {
            return name;
        }
        NearbyCities.CityBean cityBeanLIZ2 = C1006140cBF.LIZ();
        if (cityBeanLIZ2 != null) {
            return cityBeanLIZ2.getName();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final String LIZJ(Aweme aweme) {
        return LJIIIIZZ(aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final String LJ(NearbyPageType nearbyPageType) {
        return LJIIIIZZ(null, nearbyPageType);
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final String LIZLLL(NearbyPageType nearbyPageType) {
        String str;
        String str2;
        String str3;
        C993790brK c993790brKLJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageType ");
        sb.append(C997330bx2.LIZ(nearbyPageType));
        Log.d("Craig", StringBuilderCache.release(sb));
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
        C989900bl3.LJIIL(nearbyPageType2);
        NearbyPageType nearbyPageTypeLIZ = C997330bx2.LIZ(nearbyPageType);
        if (nearbyPageTypeLIZ == null || (c993790brKLJIIL = C989900bl3.LJIIL(nearbyPageTypeLIZ)) == null || (str = c993790brKLJIIL.LIZLLL) == null || !C1009520cGh.LIZ(str)) {
            C993790brK c993790brKLJIIL2 = C989900bl3.LJIIL(nearbyPageType2);
            if (c993790brKLJIIL2 != null) {
                str = c993790brKLJIIL2.LIZLLL;
            } else {
                str = null;
            }
            if (!C1009520cGh.LIZ(str) || str == null) {
                C993790brK c993790brKLJIIL3 = C989900bl3.LJIIL(NearbyPageType.TAB_NEARBY);
                if (c993790brKLJIIL3 != null && (str3 = c993790brKLJIIL3.LIZLLL) != null && C1009520cGh.LIZ(str3)) {
                    return str3;
                }
                C993790brK c993790brKLJIIL4 = C989900bl3.LJIIL(NearbyPageType.PAGE_GROUP_BUY);
                if (c993790brKLJIIL4 == null || (str2 = c993790brKLJIIL4.LIZLLL) == null || !C1009520cGh.LIZ(str2)) {
                    return null;
                }
                return str2;
            }
        }
        return str;
    }

    public static String LJIIIIZZ(Aweme aweme, NearbyPageType nearbyPageType) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        NearbyPageType nearbyPageTypeLIZ = C997330bx2.LIZ(nearbyPageType);
        if (nearbyPageTypeLIZ != null) {
            JSONObject jSONObjectLIZ = C997300bwz.LIZ(aweme, nearbyPageTypeLIZ);
            if (C997450bxE.LIZ) {
                jSONObjectLIZ.put("life_fresh_action_type", "fresh_inner_feed");
                if (Intrinsics.areEqual(aweme, NearbyInnerPageUtils.LIZ)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObjectLIZ.put("first_inner_item", str);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject life extra info:");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Log.d("NearbyTag", StringBuilderCache.release(sb));
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final void LJFF(String str, Function2<? super String, ? super String, Unit> addFunForEach) {
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        if (str == null || !C979750bUg.LJII(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1842036323) {
            if (iHashCode != -1054159681) {
                if (iHashCode == 910580909 && str.equals("homepage_life")) {
                    addFunForEach.invoke("life_homepage_fresh_type", C997300bwz.LIZIZ(NearbyPageType.TAB_GROUP_BUY));
                    return;
                }
                return;
            }
            if (!str.equals("life_dual_idpt")) {
                return;
            }
            addFunForEach.invoke("life_homepage_fresh_type", C997300bwz.LIZIZ(NearbyPageType.PAGE_GROUP_BUY));
            return;
        }
        if (!str.equals("homepage_fresh")) {
            return;
        }
        addFunForEach.invoke("life_homepage_fresh_type", C997300bwz.LIZIZ(NearbyPageType.TAB_NEARBY));
    }

    public static HashMap LJI(Aweme aweme, String str) {
        Integer numValueOf;
        String str2;
        Object objCreateFailure;
        Map<String, String> map;
        Map<String, String> map2;
        HashMap<String, String> nearbyTrackParam;
        GrouponTransStruct grouponTransStruct;
        HashMap map3 = new HashMap();
        if (str == null || !C979750bUg.LJII(str)) {
            return map3;
        }
        if (aweme != null && (grouponTransStruct = aweme.getGrouponTransStruct()) != null) {
            numValueOf = Integer.valueOf(grouponTransStruct.LIZIZ());
        } else {
            numValueOf = null;
        }
        NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(numValueOf);
        if (aweme == null || (nearbyTrackParam = aweme.getNearbyTrackParam()) == null || (str2 = nearbyTrackParam.get("server_log")) == null) {
            str2 = "{}";
        }
        try {
            objCreateFailure = (HashMap) C09E0.LIZ().fromJson(str2, new TypeToken<HashMap<String, String>>() { // from class: X.089u
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.nea89", "gstr3c2p", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new HashMap();
        }
        map3.putAll((HashMap) objCreateFailure);
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(nearbyPageTypeLIZJ);
        String str3 = "";
        if (nearbyMobCommonManagerLIZ != null) {
            map = nearbyMobCommonManagerLIZ.LIZLLL("");
        } else {
            map = new HashMap<>();
        }
        if (nearbyMobCommonManagerLIZ != null) {
            map2 = nearbyMobCommonManagerLIZ.LIZ();
        } else {
            map2 = new HashMap<>();
        }
        map3.putAll(map);
        map3.putAll(map2);
        map3.put("feed_type", NearbyC2CardMobUtils.LIZLLL(aweme));
        String strLJII = NearbyC2CardMobUtils.LJII(nearbyPageTypeLIZJ);
        if (strLJII != null) {
            str3 = strLJII;
        }
        map3.put("tab_city", str3);
        map3.put("is_dual_auto", "0");
        return map3;
    }

    public static void LIZ(Aweme aweme, String str, String eventName, Function2 addFunForEach) {
        boolean z;
        ArrayList<C993850brQ> arrayList;
        ConcurrentHashMap<String, String> generalBubbleInfo;
        ArrayList<C993850brQ> arrayList2;
        GrouponTransStruct grouponTransStruct;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        if (str == null || !C979750bUg.LJII(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addWhenItHappensInNearby:");
        sb.append(eventName);
        Log.d("MobInsertTag", StringBuilderCache.release(sb));
        Integer numValueOf = null;
        if (aweme != null && (grouponTransStruct = aweme.getGrouponTransStruct()) != null) {
            numValueOf = Integer.valueOf(grouponTransStruct.LIZIZ());
        }
        NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(numValueOf);
        for (Map.Entry entry : LJI(aweme, str).entrySet()) {
            addFunForEach.invoke(entry.getKey(), entry.getValue());
        }
        Intrinsics.checkNotNullParameter(nearbyPageTypeLIZJ, "<this>");
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLIZJ);
        boolean z2 = false;
        if (newNearbyUndertakeManagerLIZ != null && newNearbyUndertakeManagerLIZ.isFirstResponseGet()) {
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ2 = C972480bIx.LIZ(nearbyPageTypeLIZJ);
            if (newNearbyUndertakeManagerLIZ2 == null || (arrayList2 = newNearbyUndertakeManagerLIZ2.getNearbyMobList(aweme)) == null) {
                arrayList2 = new ArrayList<>();
            }
            Iterator<C993850brQ> it = arrayList2.iterator();
            while (it.hasNext()) {
                C993850brQ next = it.next();
                addFunForEach.invoke(next.LIZ, next.LIZIZ);
            }
        }
        if (C989900bl3.LJIILJJIL(nearbyPageTypeLIZJ)) {
            NewNearbyUndertakeManager.Companion.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ3 = C972480bIx.LIZ(nearbyPageTypeLIZJ);
            if (newNearbyUndertakeManagerLIZ3 == null || (arrayList = newNearbyUndertakeManagerLIZ3.getBubbleOrDotInfo(aweme)) == null) {
                arrayList = new ArrayList<>();
            }
            Iterator<C993850brQ> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C993850brQ next2 = it2.next();
                addFunForEach.invoke(next2.LIZ, next2.LIZIZ);
            }
            NewNearbyUndertakeManager.Companion.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ4 = C972480bIx.LIZ(nearbyPageTypeLIZJ);
            if (newNearbyUndertakeManagerLIZ4 != null && (generalBubbleInfo = newNearbyUndertakeManagerLIZ4.getGeneralBubbleInfo()) != null) {
                for (Map.Entry<String, String> entry2 : generalBubbleInfo.entrySet()) {
                    addFunForEach.invoke(entry2.getKey(), entry2.getValue());
                }
            }
        }
        if (aweme != null) {
            if (aweme.isNearbyFirstVideo) {
                addFunForEach.invoke("is_nearby_first_video", ProfileManager.VERSION);
            }
            int i = aweme.nearbyVideoType;
            if (i != 1) {
                if (i == 2) {
                    addFunForEach.invoke("is_nearby_cache", ProfileManager.VERSION);
                }
            } else {
                addFunForEach.invoke("is_nearby_preload", ProfileManager.VERSION);
            }
            Long l = aweme.nearbyVideoRequestTime;
            if (l != null && l.longValue() > 0 && aweme.nearbyVideoFirstSelectTime.longValue() > 0 && aweme.nearbyVideoFirstSelectTime.longValue() > aweme.nearbyVideoRequestTime.longValue()) {
                long jLongValue = aweme.nearbyVideoFirstSelectTime.longValue();
                Long nearbyVideoRequestTime = aweme.nearbyVideoRequestTime;
                Intrinsics.checkNotNullExpressionValue(nearbyVideoRequestTime, "nearbyVideoRequestTime");
                addFunForEach.invoke("first_select_time", String.valueOf(jLongValue - nearbyVideoRequestTime.longValue()));
            }
            NearbyVideoAttribute nearbyVideoAttribute = aweme.nearbyVideoAttribute;
            if (nearbyVideoAttribute != null && C997130bwi.LIZ(nearbyVideoAttribute)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                addFunForEach.invoke("is_watching", ProfileManager.VERSION);
            } else {
                addFunForEach.invoke("is_watching", "0");
            }
        }
        C979750bUg.LJIIIZ(str, new ALambdaS496S0200000_23(aweme, (Aweme) addFunForEach, (Function2<? super String, ? super String, Unit>) 35));
        if (aweme != null && aweme.isNearbyFullFeed) {
            addFunForEach.invoke("groupon_session_id", aweme.nearbySessionId);
            addFunForEach.invoke("fresh_session_id", aweme.nearbyFreshSessionId);
            addFunForEach.invoke("outer_card_id", aweme.getAid());
            addFunForEach.invoke("life_dual_order", String.valueOf(aweme.feedPosition + 1));
            addFunForEach.invoke("tab_city", LJII());
        }
        if (C997450bxE.LIZ && C979750bUg.LJII(str)) {
            if (Intrinsics.areEqual(aweme, NearbyInnerPageUtils.LIZ)) {
                addFunForEach.invoke("first_inner_item", ProfileManager.VERSION);
            } else {
                addFunForEach.invoke("first_inner_item", "0");
            }
            if (aweme != null && aweme.isAd()) {
                z2 = true;
            }
            if (z2) {
                addFunForEach.invoke("life_is_ad", ProfileManager.VERSION);
            } else {
                addFunForEach.invoke("life_is_ad", "0");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.utils.INearbyVideoMobHelper
    public final void LIZIZ(Aweme aweme, String str, String eventName, Function2<? super String, ? super String, Unit> addFunForEach) {
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LIZ(aweme, str, eventName, addFunForEach);
        GuessLikeInnerFeedParam guessLikeInnerFeedParam = null;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (C997450bxE.LIZ && C979750bUg.LJII(str) && !Intrinsics.areEqual(eventName, "enter_poi_detail")) {
            if (aweme == null || (aweme2 = NearbyInnerPageUtils.LIZ) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                Map mapLIZIZ = NearbyC2CardMobUtilsOpt.LIZIZ(aweme2, MobUtil.LJ(aweme), null, null, true);
                mapLIZIZ.put("inner_card_order", String.valueOf(aweme.feedPosition + 1));
                GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
                if (grouponTransStruct != null) {
                    mapLIZIZ.put("recommend_info", grouponTransStruct.LIZJ());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapLIZIZ);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "let(...)");
            }
            if (C1009520cGh.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                addFunForEach.invoke("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        if (C997440bxD.LIZIZ(aweme, str) && !Intrinsics.areEqual(eventName, "enter_poi_detail")) {
            if (aweme != null) {
                String str2 = aweme.lifeGuessLikeSessionId;
                if (str2 == null) {
                    str2 = "";
                }
                C997670bxa c997670bxaLIZ = C997440bxD.LIZ(str2);
                if (c997670bxaLIZ != null) {
                    guessLikeInnerFeedParam = c997670bxaLIZ.LIZJ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSaasLifeExtraInfo feedParam is null: ");
                if (guessLikeInnerFeedParam == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Log.d("GuessLikeInnerState", StringBuilderCache.release(sb));
                if (guessLikeInnerFeedParam != null) {
                    GuessLikeInnerMobExtension.Companion.getClass();
                    Map mapLIZ = C997310bx0.LIZ(aweme, guessLikeInnerFeedParam);
                    mapLIZ.put("inner_card_order", String.valueOf(aweme.feedPosition + 1));
                    GrouponTransStruct grouponTransStruct2 = aweme.getGrouponTransStruct();
                    if (grouponTransStruct2 != null && C1009520cGh.LIZ(grouponTransStruct2.LIZJ())) {
                        mapLIZ.put("recommend_info", grouponTransStruct2.LIZJ());
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(mapLIZ);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "let(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getSaasLifeExtraInfo lifeExtraInfo: ");
                    sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    Log.d("GuessLikeInnerState", StringBuilderCache.release(sb2));
                }
            }
            if (C1009520cGh.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                addFunForEach.invoke("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
        }
    }
}
