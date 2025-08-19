package com.ss.android.ugc.aweme.homepage.touch.mob;

import X.AbstractC1021420cZt;
import X.C1007780cDt;
import X.C1013470cN4;
import X.C1014070cO2;
import X.C1021060cZJ;
import X.C1021070cZK;
import X.C1021350cZm;
import X.C1021400cZr;
import X.C1021460cZx;
import X.C1022980ccP;
import X.C959660ayH;
import X.C968590bCg;
import X.C972810bJU;
import X.C997103oM;
import X.InterfaceC1021410cZs;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.touch.ClientEnableTabType;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayRequestBubbleConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFallbackAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponVersionFlagAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleHandler;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleManager;
import com.ss.android.ugc.aweme.homepage.touch.utils.CommonKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class MsgReachMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return -100001;
        }
        if (th instanceof UnknownHostException) {
            return -100002;
        }
        if (th instanceof ConnectException) {
            return -100003;
        }
        if (th instanceof CertPathValidatorException) {
            return -100004;
        }
        if (th instanceof SocketException) {
            return -100005;
        }
        return 0;
    }

    public static void LIZLLL(List list) {
        List list2;
        JSONArray jSONArray;
        C1013470cN4 c1013470cN4;
        MsgReachGlobalContext msgReachGlobalContext;
        Map<String, ? extends List<C972810bJU>> map;
        List<C972810bJU> list3;
        Object next;
        if (list != null && !list.isEmpty()) {
            if (MsgReachTrackBlackList.LIZ("message_reach_component_block")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                LIZ(linkedHashMap, null, null);
                if (!list.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C1021070cZK c1021070cZK = (C1021070cZK) it.next();
                        String str = c1021070cZK.LIZIZ;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", c1021070cZK.LIZJ.LJFF());
                        jSONObject2.put("type", c1021070cZK.LIZJ.LJIJ());
                        jSONObject2.put("cid", c1021070cZK.LIZJ.LIZIZ());
                        jSONObject2.put("source", c1021070cZK.LIZLLL.LIZ());
                        jSONObject2.put("block_code", c1021070cZK.LJFF);
                        StringBuilder sb = StringBuilderCache.get();
                        C1021400cZr c1021400cZr = MsgReachComponentBlockReason.Companion;
                        int i = c1021070cZK.LJFF;
                        c1021400cZr.getClass();
                        sb.append(C1021400cZr.LIZ(i));
                        sb.append(" { ");
                        String str2 = c1021070cZK.LJI;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        sb.append(" } ");
                        jSONObject2.put("block_desc", StringBuilderCache.release(sb));
                        C1022980ccP.LIZ("retry_block_desc", c1021070cZK.LJIIIZ, jSONObject2);
                        C1022980ccP.LIZ("block_sub_code", c1021070cZK.LJII, jSONObject2);
                        C1022980ccP.LIZ("sub_code_desc", c1021070cZK.LJI, jSONObject2);
                        jSONObject2.put("from_cache", c1021070cZK.LJIIIIZZ);
                        jSONObject2.put("extra_server_mob", c1021070cZK.LIZJ.LJIIIZ());
                        Object mrContextRef = c1021070cZK.LJ;
                        String tabId = c1021070cZK.LIZIZ;
                        String strLJFF = c1021070cZK.LIZJ.LJFF();
                        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        if ((mrContextRef instanceof MsgReachGlobalContext) && (msgReachGlobalContext = (MsgReachGlobalContext) mrContextRef) != null && (map = msgReachGlobalContext.LJII) != null && (list3 = map.get(tabId)) != null) {
                            Iterator<T> it2 = list3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (Intrinsics.areEqual(((C972810bJU) next).LIZIZ(), strLJFF)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C972810bJU c972810bJU = (C972810bJU) next;
                            if (c972810bJU != null) {
                                jSONObject2.put("verify_result", c972810bJU.LIZJ());
                                String strLIZ = c972810bJU.LIZ();
                                if (strLIZ != null) {
                                    str3 = strLIZ;
                                }
                                jSONObject2.put("verify_block_desc", str3);
                            }
                        }
                        jSONObject2.put("from_downgrade_refresh", c1021070cZK.LJIIJ ? 1 : 0);
                        jSONObject2.put("aweme_homepage_reach_key_version_flag", MsgReachGrouponVersionFlagAB.LIZ());
                        if (MsgReachGrouponConfig.LIZIZ() && Intrinsics.areEqual(c1021070cZK.LIZIZ, "homepage_groupon")) {
                            IMsgReachClientFactory.Companion companion = IMsgReachClientFactory.LIZ;
                            String str4 = c1021070cZK.LIZIZ;
                            ClientEnableTabType clientEnableTabType = ClientEnableTabType.TOP_AND_BOTTOM_BAR;
                            companion.getClass();
                            List<InterfaceC1021410cZs> listLIZ = IMsgReachClientFactory.Companion.LIZ(str4, clientEnableTabType);
                            if (listLIZ != null) {
                                for (InterfaceC1021410cZs interfaceC1021410cZs : listLIZ) {
                                    C1021350cZm c1021350cZm = c1021070cZK.LIZJ;
                                    MsgReachGlobalContext msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021070cZK);
                                    if (msgReachGlobalContextLIZ != null) {
                                        c1013470cN4 = msgReachGlobalContextLIZ.LIZIZ;
                                    } else {
                                        c1013470cN4 = null;
                                    }
                                    for (Map.Entry<String, Object> entry : interfaceC1021410cZs.LIZJ(c1021350cZm, c1013470cN4).entrySet()) {
                                        try {
                                            Result.m1866constructorimpl(jSONObject2.put(entry.getKey(), entry.getValue()));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.mob.MessageReachMobHelperKt", "toMobInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                }
                            }
                        }
                        if (jSONObject.has(str) && (jSONObject.get(str) instanceof JSONArray)) {
                            Object obj = jSONObject.get(str);
                            if (obj != null) {
                                jSONArray = (JSONArray) obj;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                            }
                        } else {
                            jSONArray = new JSONArray();
                            jSONObject.put(str, jSONArray);
                        }
                        jSONArray.put(jSONObject2);
                    }
                    if (jSONObject.length() > 0) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    }
                }
                CommonKt.LJFF(linkedHashMap, "scenes_component_dict", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_component_block", linkedHashMap, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobComponentBlock", "(Ljava/util/List;)V", "0");
            }
            if (MsgReachGrouponConfig.LIZIZ()) {
                IMsgReachClientFactory.LIZ.getClass();
                Map mapLIZIZ = IMsgReachClientFactory.Companion.LIZIZ();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    C1021070cZK c1021070cZK2 = (C1021070cZK) it3.next();
                    C1021060cZJ c1021060cZJ = c1021070cZK2.LIZ;
                    if (c1021060cZJ != null && (list2 = (List) mapLIZIZ.get(c1021070cZK2.LIZIZ)) != null) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC1021410cZs) it4.next()).LJII(c1021060cZJ, c1021070cZK2.LJFF, c1021070cZK2);
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(Map map, MsgReachGlobalContext msgReachGlobalContext) {
        int iLIZ;
        long j;
        C1013470cN4 c1013470cN4;
        C968590bCg c968590bCg;
        C1013470cN4 c1013470cN42;
        C968590bCg c968590bCg2;
        String str;
        C1013470cN4 c1013470cN43;
        int iLIZ2 = MsgReachGrouponVersionFlagAB.LIZ();
        if (iLIZ2 > 0) {
            if (msgReachGlobalContext != null && (c1013470cN43 = msgReachGlobalContext.LIZIZ) != null) {
                str = c1013470cN43.LJIIIZ;
            } else {
                str = null;
            }
            CommonKt.LJFF(map, "biz_source", str);
            map.put("aweme_homepage_reach_key_version_flag", String.valueOf(iLIZ2));
        }
        if (MsgReachDelayRequestBubbleConfig.LIZIZ()) {
            int size = 0;
            if (msgReachGlobalContext != null && (c1013470cN42 = msgReachGlobalContext.LIZIZ) != null && (c968590bCg2 = c1013470cN42.LJIIIIZZ) != null) {
                iLIZ = c968590bCg2.LIZ();
            } else {
                iLIZ = 0;
            }
            map.put("delay_request_type", String.valueOf(iLIZ));
            if (msgReachGlobalContext != null && (c1013470cN4 = msgReachGlobalContext.LIZIZ) != null && (c968590bCg = c1013470cN4.LJIIIIZZ) != null) {
                j = c968590bCg.LIZLLL;
            } else {
                j = -1;
            }
            long jCurrentTimeMillis = 0;
            if (j > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - j;
            }
            map.put("delay_request_duration", String.valueOf(jCurrentTimeMillis));
            DelayRequestBubbleManager delayRequestBubbleManager = DelayRequestBubbleManager.LIZ;
            DelayRequestBubbleHandler delayRequestBubbleHandler = DelayRequestBubbleManager.LIZIZ;
            if (delayRequestBubbleHandler != null) {
                size = delayRequestBubbleHandler.LIZJ().size();
            }
            map.put("delay_request_queue_size", String.valueOf(size));
        }
    }

    public static void LIZ(Map map, String str, AbstractC1021420cZt abstractC1021420cZt) throws JSONException {
        String simpleName;
        ConcurrentHashMap<String, Long> concurrentHashMap;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        map.put("is_app_foreground", String.valueOf(!appMonitor.isAppBackground()));
        Activity topResumeActivity = appMonitor.getTopResumeActivity();
        if (topResumeActivity != null) {
            simpleName = topResumeActivity.getClass().getSimpleName();
        } else {
            simpleName = "no top activity";
        }
        map.put("top_activity", simpleName);
        map.put("has_main_activity", String.valueOf(appMonitor.isHomeActivityLaunch()));
        map.put("is_main_activity_top", String.valueOf(appMonitor.isHomeActivityTop()));
        if (((C959660ayH) MsgReachFallbackAB.LIZIZ.getValue()).LIZJ() || Intrinsics.areEqual(str, C1014070cO2.LIZJ.LIZ())) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp_cold_launch", C997103oM.LIZ.LJIIIIZZ);
            jSONObject.put("timestamp_homepage_first_visible", AbstractC1021420cZt.LIZIZ);
            if (abstractC1021420cZt != null && (concurrentHashMap = abstractC1021420cZt.LIZ) != null) {
                for (Map.Entry<String, Long> entry : concurrentHashMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().longValue());
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        map.put("optimize_link_enable", String.valueOf(MsgReachOptimizeLinkAB.LIZ()));
    }

    public static void LJ(int i, String source, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!MsgReachTrackBlackList.LIZ("message_reach_useless_request")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("data_scenes", str);
        eventMapBuilderNewBuilder.appendParam("useless_request_link", i);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_real_blocked", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_useless_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobInvalidRequest", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "0");
    }

    public static void LJII(String source, boolean z, int i, String str, AbstractC1021420cZt abstractC1021420cZt, MsgReachGlobalContext msgReachGlobalContext) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!MsgReachTrackBlackList.LIZ("message_reach_request_result")) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap, source, abstractC1021420cZt);
        linkedHashMap.put("source", source);
        linkedHashMap.put("status", GeckoXAdapter.INVALID_BUCKET_ID);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_from_retry", str2);
        linkedHashMap.put("error_code", String.valueOf(i));
        linkedHashMap.put("error_desc", str);
        LIZIZ(linkedHashMap, msgReachGlobalContext);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_request_result", linkedHashMap, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobTriggerBlock", "(Ljava/lang/String;ZILjava/lang/String;Lcom/ss/android/ugc/aweme/homepage/touch/mob/MsgReachCommonMetric;Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachGlobalContext;)V", "0");
    }

    public static void LJI(String source, long j, long j2, boolean z, C1021460cZx c1021460cZx, Throwable e, MsgReachGlobalContext msgReachGlobalContext) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(e, "e");
        boolean z2 = e instanceof IllegalArgumentException;
        String str = "0";
        String str2 = ProfileManager.VERSION;
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request arg error ");
            sb.append(e.getMessage());
            sb.append(' ');
            sb.append(e);
            sb.append(' ');
            sb.append(e.getClass());
            String strRelease = StringBuilderCache.release(sb);
            if (MsgReachTrackBlackList.LIZ("message_reach_request_result")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LIZ(linkedHashMap, source, c1021460cZx);
                linkedHashMap.put("status", ProfileManager.VERSION);
                linkedHashMap.put("source", source);
                linkedHashMap.put("request_duration", String.valueOf(j));
                linkedHashMap.put("request_body_duration", String.valueOf(j2));
                if (z) {
                    str = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_from_retry", str);
                linkedHashMap.put("error_desc", strRelease);
                LIZIZ(linkedHashMap, msgReachGlobalContext);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_request_result", linkedHashMap, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobRequestArgError", "(Ljava/lang/String;JJZLcom/ss/android/ugc/aweme/homepage/touch/mob/MsgReachCommonMetric;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachGlobalContext;)V", "0");
                return;
            }
            return;
        }
        if (LIZJ(e) != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("network error, ");
            sb2.append(e.getMessage());
            sb2.append(", ");
            sb2.append(e.getClass());
            sb2.append(' ');
            sb2.append(e);
            LJFF(source, j, j2, z, c1021460cZx, LIZJ(e), StringBuilderCache.release(sb2), msgReachGlobalContext);
            return;
        }
        if (e instanceof NetworkNotAvailabeException) {
            NetworkNotAvailabeException networkNotAvailabeException = (NetworkNotAvailabeException) e;
            int cronetInternalErrorCode = networkNotAvailabeException.getCronetInternalErrorCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("network not available ");
            sb3.append(cronetInternalErrorCode);
            sb3.append(' ');
            sb3.append(e.getMessage());
            sb3.append(' ');
            sb3.append(e.getClass());
            sb3.append(' ');
            sb3.append(e);
            LJFF(source, j, j2, z, c1021460cZx, networkNotAvailabeException.getCronetInternalErrorCode(), StringBuilderCache.release(sb3), msgReachGlobalContext);
            return;
        }
        if (e instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) e;
            if (cronetIOException.getStatusCode() == 0) {
                int cronetInternalErrorCode2 = cronetIOException.getCronetInternalErrorCode();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("network error code=");
                sb4.append(cronetInternalErrorCode2);
                sb4.append(' ');
                sb4.append(e.getMessage());
                sb4.append(' ');
                sb4.append(e.getClass());
                sb4.append(' ');
                sb4.append(e);
                LJFF(source, j, j2, z, c1021460cZx, cronetInternalErrorCode2, StringBuilderCache.release(sb4), msgReachGlobalContext);
                return;
            }
            int statusCode = cronetIOException.getStatusCode();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("server error code=");
            sb5.append(statusCode);
            sb5.append(", cronetCode=");
            sb5.append(cronetIOException.getCronetInternalErrorCode());
            sb5.append(' ');
            sb5.append(e.getMessage());
            sb5.append(' ');
            sb5.append(e);
            sb5.append(' ');
            sb5.append(e.getClass());
            LJFF(source, j, j2, z, c1021460cZx, statusCode, StringBuilderCache.release(sb5), msgReachGlobalContext);
            return;
        }
        if (e instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) e;
            int errorCode = apiServerException.getErrorCode();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("server business error: ");
            sb6.append(apiServerException.getErrorMsg());
            sb6.append(", ");
            sb6.append(e.getClass());
            sb6.append(' ');
            sb6.append(e);
            String strRelease2 = StringBuilderCache.release(sb6);
            if (MsgReachTrackBlackList.LIZ("message_reach_request_result")) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LIZ(linkedHashMap2, source, c1021460cZx);
                linkedHashMap2.put("status", "5");
                linkedHashMap2.put("source", source);
                linkedHashMap2.put("request_duration", String.valueOf(j));
                linkedHashMap2.put("request_body_duration", String.valueOf(j2));
                if (!z) {
                    str2 = "0";
                }
                linkedHashMap2.put("is_from_retry", str2);
                linkedHashMap2.put("status_code", String.valueOf(errorCode));
                linkedHashMap2.put("error_code", String.valueOf(errorCode));
                linkedHashMap2.put("error_desc", strRelease2);
                LIZIZ(linkedHashMap2, msgReachGlobalContext);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_request_result", linkedHashMap2, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobServerError", "(Ljava/lang/String;JJZLcom/ss/android/ugc/aweme/homepage/touch/mob/MsgReachCommonMetric;ILjava/lang/String;Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachGlobalContext;)V", "0");
                return;
            }
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("onRequestError unknown error ");
        sb7.append(e.getMessage());
        sb7.append(' ');
        sb7.append(e);
        String strRelease3 = StringBuilderCache.release(sb7);
        if (MsgReachTrackBlackList.LIZ("message_reach_request_result")) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LIZ(linkedHashMap3, source, c1021460cZx);
            linkedHashMap3.put("status", GeckoXAdapter.INVALID_BUCKET_ID);
            linkedHashMap3.put("source", source);
            linkedHashMap3.put("request_duration", String.valueOf(j));
            linkedHashMap3.put("request_body_duration", String.valueOf(j2));
            if (z) {
                str = ProfileManager.VERSION;
            }
            linkedHashMap3.put("is_from_retry", str);
            CommonKt.LJFF(linkedHashMap3, "error_desc", strRelease3);
            LIZIZ(linkedHashMap3, msgReachGlobalContext);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_request_result", linkedHashMap3, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobUnknownError", "(Ljava/lang/String;JJZLcom/ss/android/ugc/aweme/homepage/touch/mob/MsgReachCommonMetric;Ljava/lang/String;Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachGlobalContext;)V", "0");
        }
    }

    public static void LJFF(String str, long j, long j2, boolean z, C1021460cZx c1021460cZx, int i, String str2, MsgReachGlobalContext msgReachGlobalContext) throws JSONException {
        String str3;
        if (!MsgReachTrackBlackList.LIZ("message_reach_request_result")) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap, str, c1021460cZx);
        linkedHashMap.put("status", "2");
        linkedHashMap.put("source", str);
        linkedHashMap.put("request_duration", String.valueOf(j));
        linkedHashMap.put("request_body_duration", String.valueOf(j2));
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("is_from_retry", str3);
        linkedHashMap.put("status_code", String.valueOf(i));
        linkedHashMap.put("error_code", String.valueOf(i));
        linkedHashMap.put("error_desc", str2);
        LIZIZ(linkedHashMap, msgReachGlobalContext);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_reach_request_result", linkedHashMap, "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper", "mobNetworkError", "(Ljava/lang/String;JJZLcom/ss/android/ugc/aweme/homepage/touch/mob/MsgReachCommonMetric;ILjava/lang/String;Lcom/ss/android/ugc/aweme/homepage/touch/MsgReachGlobalContext;)V", "0");
    }
}
