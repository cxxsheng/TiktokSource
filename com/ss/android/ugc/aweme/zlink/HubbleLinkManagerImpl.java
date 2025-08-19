package com.ss.android.ugc.aweme.zlink;

import X.C01VB;
import X.C0CYZ;
import X.C1211590hWc;
import X.C1211600hWd;
import X.C1211610hWe;
import X.C1748690vUu;
import X.InterfaceC1211620hWf;
import X.InterfaceC964403j5;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.deeplink.ILinkManagerService;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class HubbleLinkManagerImpl implements ILinkManagerService {
    public static final C1211610hWe Companion = new Object() { // from class: X.0hWe
    };
    public static int feedNumAfterColdStart;
    public static int guessNumAfterColdStart;
    public JsonObject extraParam;
    public JsonObject guideExtraParam;
    public C1211590hWc guideLinkEntity;
    public final Keva hubbleKeva;
    public final Keva keva;
    public Uri lastUri;
    public long launchTime;
    public C0CYZ linkEntity;
    public final ArrayList<InterfaceC1211620hWf> zlinkParamsRefreshListeners;

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public JsonObject getColdStartExtraParam() {
        String str;
        C0CYZ c0cyz = this.linkEntity;
        if (c0cyz != null) {
            str = c0cyz.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "coldstart")) {
            return null;
        }
        return this.extraParam;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public JsonObject getNewBieGuideExtraParamByColdStart() {
        String str;
        C1211590hWc c1211590hWc = this.guideLinkEntity;
        if (c1211590hWc != null) {
            str = c1211590hWc.LJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "ug_launch")) {
            return null;
        }
        return this.guideExtraParam;
    }

    private final int getTodayColdLaunchCount() {
        String string = this.hubbleKeva.getString("today_cold_launch_count", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfter(string, "&", ProfileManager.VERSION));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 1;
    }

    public HubbleLinkManagerImpl() {
        String str;
        Keva repo = Keva.getRepo("LinkManagerImpl");
        this.keva = repo;
        this.hubbleKeva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("Hubble_Search", 1);
        this.zlinkParamsRefreshListeners = new ArrayList<>();
        JsonObject asJsonObject = null;
        String string = repo.getString("KEY_PARAM", null);
        if (string != null) {
            try {
                StringExtKt.isNotNullOrEmpty(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "<i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        C0CYZ c0cyz = (C0CYZ) GsonUtil.fromJson(string, C0CYZ.class);
        this.linkEntity = c0cyz;
        if (c0cyz != null && (str = c0cyz.LIZ) != null) {
            asJsonObject = new JsonParser().parse(str).getAsJsonObject();
        }
        this.extraParam = asJsonObject;
        String string2 = repo.getString("launch_time", "0");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.launchTime = Long.parseLong(string2);
    }

    private final int getDayAfterLaunch() {
        if (this.launchTime == 0) {
            return 1;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(this.launchTime);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return (int) (((calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / 86400000) + 1);
    }

    private final void initLaunchTime() {
        boolean z;
        if (this.keva.getString("launch_time", null) != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i = C01VB.LIZ;
            C01VB.LIZ = 0;
            this.keva.erase("launch_time");
            this.keva.erase("feed_num_after_launch");
            this.keva.erase("guess_num_after_launch");
            this.hubbleKeva.erase("today_cold_launch_count");
            this.launchTime = 0L;
            feedNumAfterColdStart = 0;
            guessNumAfterColdStart = 0;
        }
        this.keva.storeString("launch_time", String.valueOf(System.currentTimeMillis()));
        int i2 = C01VB.LIZ;
        C01VB.LIZ = 0;
        this.keva.erase("feed_num_after_launch");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void refreshParamByColdStart(String str) {
        if (str != null) {
            refreshParam(new C0CYZ(str, 10, "coldstart"), true);
        }
    }

    public void removeZlinkParamRefreshListener(InterfaceC1211620hWf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zlinkParamsRefreshListeners.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void initCrossDiversionManager(Uri uri) {
        InterfaceC964403j5 interfaceC964403j5LIZIZ;
        if (uri != null && (interfaceC964403j5LIZIZ = CampaignBaseServiceImpl.LJFF().LIZIZ(uri)) != null) {
            interfaceC964403j5LIZIZ.LJFF(uri);
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void notifyZlinkParamRefresh(Uri uri) {
        this.lastUri = uri;
        Iterator<InterfaceC1211620hWf> it = this.zlinkParamsRefreshListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    private final void addExtraServerParam(JsonObject jsonObject) {
        Set<String> setKeySet;
        try {
            JsonObject jsonObject2 = this.extraParam;
            if (jsonObject2 != null && (setKeySet = jsonObject2.keySet()) != null) {
                for (String str : setKeySet) {
                    JsonElement jsonElement = jsonObject2.get(str);
                    if (StringExtKt.isNotNullOrEmpty(str) && jsonElement != null && jsonObject != null) {
                        jsonObject.add(str, jsonElement);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "aexser1par", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void addGuideExtraParam(JsonObject jsonObject) {
        Set<String> setKeySet;
        try {
            JsonObject jsonObject2 = this.guideExtraParam;
            if (jsonObject2 != null && (setKeySet = jsonObject2.keySet()) != null) {
                for (String str : setKeySet) {
                    JsonElement jsonElement = jsonObject2.get(str);
                    if (StringExtKt.isNotNullOrEmpty(str) && jsonElement != null && jsonObject != null) {
                        jsonObject.add(str, jsonElement);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "aguexpar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void addExtraClientParamForNewFeed(JsonObject jsonObject) {
        long j;
        try {
            if (this.linkEntity != null && jsonObject != null) {
                JsonObject jsonObject2 = new JsonObject();
                long j2 = this.launchTime;
                if (j2 != 0) {
                    j = j2 / 1000;
                } else {
                    String string = this.keva.getString("launch_time", "0");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    j = Long.parseLong(string) / 1000;
                }
                jsonObject2.addProperty("launch_time", Long.valueOf(j));
                jsonObject2.addProperty("days_after_launch", Integer.valueOf(getDayAfterLaunch()));
                jsonObject2.addProperty("today_cold_start_times", Integer.valueOf(getTodayColdLaunchCount()));
                jsonObject.add("search_dual_new_user_info_client", jsonObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "addExtraClientParamForNewFeed", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void newBieGuideParamByColdStart(String str) {
        String strDecode;
        String strDecode2;
        String strDecode3;
        String str2 = "";
        try {
        } catch (Exception e) {
            e = e;
            strDecode = "";
        }
        if (!C1748690vUu.LIZ(str)) {
            strDecode2 = "";
            cacheGuideLinkParam(new C1211590hWc(null, null, str, null, "ug_launch", new C1211600hWd(str2, strDecode2)));
        }
        JSONObject jSONObject = new JSONObject(str);
        strDecode = Uri.decode(jSONObject.optString("scene_source"));
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        try {
            strDecode3 = Uri.decode(jSONObject.optString(MiPushMessage.KEY_EXTRA));
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "newBieGuideParamByColdStart", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strDecode2 = "";
            str2 = strDecode;
            cacheGuideLinkParam(new C1211590hWc(null, null, str, null, "ug_launch", new C1211600hWd(str2, strDecode2)));
        }
        if (!C1748690vUu.LIZ(strDecode3)) {
            strDecode2 = "";
        } else {
            strDecode2 = Uri.decode(new JSONObject(strDecode3).optString("keyword"));
            Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
        }
        str2 = strDecode;
        cacheGuideLinkParam(new C1211590hWc(null, null, str, null, "ug_launch", new C1211600hWd(str2, strDecode2)));
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void refreshParamByZLink(Uri uri) {
        if (uri != null) {
            try {
                String queryParameter = uri.getQueryParameter("schemeParams");
                if (queryParameter != null) {
                    String strDecode = Uri.decode(new JSONObject(queryParameter).optString("search_dual_new_user_info"));
                    Intrinsics.checkNotNull(strDecode);
                    if (strDecode.length() > 0) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.add("search_dual_new_user_info", new JsonParser().parse(strDecode).getAsJsonObject());
                        refreshParam(new C0CYZ(jsonObject.toString(), -1, "zlink"), true);
                    }
                    EventBusWrapper.postSticky(new Object() { // from class: X.0hWg
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "refparbzlin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private final void cacheGuideLinkParam(C1211590hWc c1211590hWc) {
        if (this.keva.getString("GUIDE_SOURCE", null) == null && c1211590hWc != null) {
            this.guideLinkEntity = c1211590hWc;
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("guide_reference", new JsonParser().parse(c1211590hWc.LIZJ).getAsJsonObject());
                this.guideExtraParam = jsonObject;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cacheGuideLinkParam: newExtraParams=");
                sb.append(jsonObject);
                StringBuilderCache.release(sb);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "cagulinpar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.keva.storeString("GUIDE_FEED_CONFIG", c1211590hWc.LIZ);
            this.keva.storeString("GUIDE_REFERENCE", c1211590hWc.LIZJ);
            this.keva.storeString("GUIDE_FEED_TYPE", c1211590hWc.LIZIZ);
            this.keva.storeString("GUIDE_SOURCE", c1211590hWc.LJ);
            this.keva.storeString("AI_SEARCH_QUERY", c1211590hWc.LIZLLL);
            EventBusWrapper.postSticky(new Object() { // from class: X.0hWh
            });
            DefaultHubbleSearchServiceImpl.LJIIL().LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void newBieGuideParamByZLink(Uri uri) {
        boolean z;
        String queryParameter;
        try {
            Keva keva = this.keva;
            if (uri != null && uri.getQueryParameter("ai_search_anchor") != null) {
                z = true;
            } else {
                z = false;
            }
            keva.storeBoolean("is_anchor_v2_schema", z);
            if (uri != null && (queryParameter = uri.getQueryParameter("schemeParams")) != null) {
                JSONObject jSONObject = new JSONObject(queryParameter);
                String strDecode = Uri.decode(jSONObject.optString("search_app_feed_guide_config"));
                String strDecode2 = Uri.decode(jSONObject.optString("ai_search_query"));
                JSONObject jSONObject2 = new JSONObject(strDecode);
                String strDecode3 = Uri.decode(jSONObject2.optString("guide_type"));
                String strDecode4 = Uri.decode(jSONObject2.optString("guide_info"));
                String strDecode5 = Uri.decode(jSONObject2.optString("guide_reference"));
                JSONObject jSONObject3 = new JSONObject(strDecode5);
                String strDecode6 = Uri.decode(jSONObject3.optString("scene_source"));
                String strDecode7 = Uri.decode(new JSONObject(Uri.decode(jSONObject3.optString(MiPushMessage.KEY_EXTRA))).optString("keyword"));
                Intrinsics.checkNotNull(strDecode6);
                Intrinsics.checkNotNull(strDecode7);
                cacheGuideLinkParam(new C1211590hWc(strDecode4, strDecode3, strDecode5, strDecode2, "zlink", new C1211600hWd(strDecode6, strDecode7)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "nebieguparbzlin", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void addExtraParamByNewFeed(JsonObject jsonObject, HashMap<String, Object> map) {
        if (this.linkEntity != null && jsonObject != null) {
            addExtraServerParam(jsonObject);
            addExtraClientParamForNewFeed(jsonObject);
        }
    }

    public void addOnZlinkParamRefreshListener(InterfaceC1211620hWf listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zlinkParamsRefreshListeners.add(listener);
        if (z && this.lastUri != null) {
            listener.LIZ();
        }
    }

    public void addBoxWordsExtraParam(JsonObject jsonObject, HashMap<String, Object> map) {
        if (this.guideLinkEntity != null && jsonObject != null && map != null) {
            if ((Intrinsics.areEqual(map.get("refresh_type"), "login") && map.containsKey("login_in_splash")) || map.containsKey("fromFirstColdStart") || map.containsKey("fromFirstDeepLink")) {
                addGuideExtraParam(jsonObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public void addExtraParam(JsonObject jsonObject, HashMap<String, Object> map) {
        if (this.linkEntity != null && jsonObject != null) {
            feedNumAfterColdStart++;
            String string = this.keva.getString("feed_num_after_launch", "0");
            Intrinsics.checkNotNull(string);
            int i = Integer.parseInt(string) + 1;
            this.keva.storeString("feed_num_after_launch", String.valueOf(i));
            addExtraServerParam(jsonObject);
            addExtraClientParam(jsonObject, String.valueOf(i), false);
        }
    }

    public void addGuessSearchExtraParam(JsonObject jsonObject, HashMap<String, Object> map) {
        if (this.linkEntity != null && jsonObject != null) {
            guessNumAfterColdStart++;
            String string = this.keva.getString("guess_num_after_launch", "0");
            Intrinsics.checkNotNull(string);
            long j = Long.parseLong(string) + 1;
            this.keva.storeString("guess_num_after_launch", String.valueOf(j));
            addExtraServerParam(jsonObject);
            addExtraClientParam(jsonObject, String.valueOf(j), true);
        }
    }

    private final void refreshParam(C0CYZ c0cyz, boolean z) {
        String json;
        JsonObject asJsonObject;
        if (c0cyz != null) {
            this.linkEntity = c0cyz;
            initLaunchTime();
            try {
                String str = c0cyz.LIZ;
                if (str != null) {
                    asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                } else {
                    asJsonObject = null;
                }
                this.extraParam = asJsonObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "refpar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.keva.storeString("feed_num_after_launch", "0");
            this.keva.storeString("guess_num_after_launch", "0");
            Keva keva = this.keva;
            if (z) {
                json = GsonUtil.toJson(c0cyz);
            } else {
                json = "";
            }
            keva.storeString("KEY_PARAM", json);
            this.keva.getInt("KEY_COUNT", 0);
        }
    }

    private final void addExtraClientParam(JsonObject jsonObject, String str, boolean z) {
        long j;
        try {
            if (this.linkEntity != null && jsonObject != null) {
                JsonObject jsonObject2 = new JsonObject();
                long j2 = this.launchTime;
                if (j2 != 0) {
                    j = j2 / 1000;
                } else {
                    String string = this.keva.getString("launch_time", "0");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    j = Long.parseLong(string) / 1000;
                }
                jsonObject2.addProperty("launch_time", Long.valueOf(j));
                jsonObject2.addProperty("feed_num_after_launch", str);
                jsonObject2.addProperty("days_after_launch", Integer.valueOf(getDayAfterLaunch()));
                jsonObject2.addProperty("today_cold_start_times", Integer.valueOf(getTodayColdLaunchCount()));
                if (!z) {
                    jsonObject2.addProperty("feed_num_after_cold_start", Integer.valueOf(feedNumAfterColdStart));
                } else {
                    jsonObject2.addProperty("feed_num_after_cold_start", Integer.valueOf(guessNumAfterColdStart));
                }
                jsonObject.add("search_dual_new_user_info_client", jsonObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.zl.hub", "aexclipar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
