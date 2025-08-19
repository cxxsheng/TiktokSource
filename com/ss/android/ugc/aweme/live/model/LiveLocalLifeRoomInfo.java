package com.ss.android.ugc.aweme.live.model;

import X.C1GM1;
import X.C2340441Gch;
import X.C2340461Gcj;
import X.C2343671Ghu;
import X.C513001sT;
import X.C929590aBm;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LiveLocalLifeRoomInfo {
    public static final C1GM1 Companion = new Object() { // from class: X.1GM1
    };
    public boolean isAnchor;
    public boolean isPortrait;
    public C929590aBm liveLifeEnterParams;
    public String liveLifeEnterParamsString;
    public String uniqueKey = "";
    public String roomId = "";
    public String anchorId = "";
    public String enterMethod = "";
    public String actionType = "";
    public String clickMethod = "";
    public String videoId = "";
    public String requestId = "";
    public String enterFromMerge = "";
    public String isOtherChannel = "";
    public String logExtra = "";
    public String cid = "";
    public String enterLocalLifeLiveParams = "";
    public String enterLocalLifeLiveEnvParams = "";
    public String searchParams = "";
    public String searchId = "";
    public String searchResultId = "";
    public String imTrackerExtra = "";
    public String extraParams = "";
    public String deliveryStatusStart = "";
    public String isLife = "";
    public String logPb = "";
    public String lifeRefluxInfo = "";
    public String lifeShareId = "";
    public String liveRecommendInfo = "";
    public String feedRespFrom = "";
    public String lifeLivePackComponentConfig = "";
    public String enterLocalLifeLiveActionParams = "";
    public String addrParseCache = "";

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getClickMethod() {
        return this.clickMethod;
    }

    public final String getDeliveryStatusStart() {
        return this.deliveryStatusStart;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterLocalLifeLiveActionParams() {
        return this.enterLocalLifeLiveActionParams;
    }

    public final String getEnterLocalLifeLiveEnvParams() {
        return this.enterLocalLifeLiveEnvParams;
    }

    public final String getEnterLocalLifeLiveParams() {
        return this.enterLocalLifeLiveParams;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final String getFeedRespFrom() {
        return this.feedRespFrom;
    }

    public final String getImTrackerExtra() {
        return this.imTrackerExtra;
    }

    public final String getLifeLivePackComponentConfig() {
        return this.lifeLivePackComponentConfig;
    }

    public final String getLifeRefluxInfo() {
        return this.lifeRefluxInfo;
    }

    public final String getLifeShareId() {
        return this.lifeShareId;
    }

    public final String getLiveLifeEnterParamsString() {
        return this.liveLifeEnterParamsString;
    }

    public final String getLiveRecommendInfo() {
        return this.liveRecommendInfo;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final String getUniqueKey() {
        return this.uniqueKey;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final String isLife() {
        return this.isLife;
    }

    public final String isOtherChannel() {
        return this.isOtherChannel;
    }

    public final boolean isPortrait() {
        return this.isPortrait;
    }

    public final String getLifeInitialInfoWithoutDefault() {
        return getDataFromSessionV2("life_initial_info");
    }

    private final boolean isAlwaysPin() {
        try {
            return new JSONObject(this.enterLocalLifeLiveEnvParams).optBoolean("always_pin");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "isalwpin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final Map<String, String> getLiveSDKLogExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String dataFromSessionV2 = getDataFromSessionV2("livesdk_log_extra");
        if (dataFromSessionV2 != null) {
            getLiveSDKLogExtra$addDataToResult(linkedHashMap, dataFromSessionV2);
        }
        String fromEnterLocalLifeLiveParams = getFromEnterLocalLifeLiveParams("livesdk_log_extra");
        if (fromEnterLocalLifeLiveParams != null) {
            getLiveSDKLogExtra$addDataToResult(linkedHashMap, fromEnterLocalLifeLiveParams);
        }
        return linkedHashMap;
    }

    private final Map<String, Object> getAutoAnchorInfo() {
        try {
            Object objOpt = new JSONObject(this.enterLocalLifeLiveParams).opt("anchor_item_params");
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            return C513001sT.LJIIIIZZ((JSONObject) objOpt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "gautanci", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private final Map<String, Object> getLiveEnvLogInfo() {
        try {
            String strOptString = new JSONObject(this.enterLocalLifeLiveEnvParams).optString("log_info");
            Intrinsics.checkNotNull(strOptString);
            return C513001sT.LJII(strOptString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "glivenvli", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    private final Map<String, Object> getRequestParams() {
        try {
            Object objOpt = new JSONObject(this.enterLocalLifeLiveEnvParams).opt("request_params");
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            return C513001sT.LJIIIIZZ((JSONObject) objOpt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "grep", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String getLifeInitialInfo() throws JSONException {
        String lifeInitialInfoWithoutDefault = getLifeInitialInfoWithoutDefault();
        if (lifeInitialInfoWithoutDefault == null || lifeInitialInfoWithoutDefault.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("initial_container", "livebroadcasting");
            getLifeInitialInfo$lambda$2$addData(jSONObject, "initial_container_enter_page", this.enterFromMerge);
            getLifeInitialInfo$lambda$2$addData(jSONObject, "initial_container_enter_method", this.enterMethod);
            getLifeInitialInfo$lambda$2$addData(jSONObject, "initial_video_id", this.videoId);
            getLifeInitialInfo$lambda$2$addData(jSONObject, "initial_room_id", this.roomId);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                return "";
            }
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return lifeInitialInfoWithoutDefault;
    }

    public final C929590aBm getLiveLifeEnterParams() {
        C929590aBm c929590aBm;
        if (this.liveLifeEnterParams == null) {
            try {
                c929590aBm = (C929590aBm) GsonProvider.CC.get().getGson().fromJson(this.liveLifeEnterParamsString, C929590aBm.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "glivlifenp", "java/lang/Exception", ProfileManager.VERSION);
                c929590aBm = null;
            }
            this.liveLifeEnterParams = c929590aBm;
        }
        return this.liveLifeEnterParams;
    }

    public final String getLiveRoomAddressInfo() {
        boolean z;
        if (this.addrParseCache.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.addrParseCache;
        }
        try {
            String strOptString = new JSONObject(this.enterLocalLifeLiveEnvParams).optString("address_info");
            Intrinsics.checkNotNull(strOptString);
            this.addrParseCache = strOptString;
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "glivroaddi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final Map<String, Object> getAutoAnchorInfoV2() {
        Map<String, Object> autoAnchorInfo;
        Map<String, Object> mapLIZIZ;
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        Object obj = null;
        if (liveLifeEnterParams != null && (mapLIZIZ = liveLifeEnterParams.LIZIZ()) != null) {
            obj = mapLIZIZ.get("anchor_item_params");
        }
        if ((obj instanceof Map) && (autoAnchorInfo = (Map) obj) != null) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "anchor_item_params", null, autoAnchorInfo);
        } else {
            autoAnchorInfo = getAutoAnchorInfo();
            if (autoAnchorInfo != null) {
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "anchor_item_params", null, autoAnchorInfo);
                return autoAnchorInfo;
            }
        }
        return autoAnchorInfo;
    }

    public final Map<String, Object> getLiveRecommendInfoMap() {
        List<String> listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, Object> mapLJII = C513001sT.LJII(this.liveRecommendInfo);
            C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
            if (c2343671Ghu == null || (listListOf = c2343671Ghu.LJIJI()) == null) {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"groupon_anchor_strategy", "anchor_identity", "btm_stand_data", "room_zlb_info"});
            }
            for (String str : listListOf) {
                Object obj = mapLJII.get(str);
                if (obj != null) {
                    linkedHashMap.put(str, obj);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "getLiveRecommendInfoMap", "java/lang/Exception", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public final String getLiveRoomAddressInfoV2() {
        String string;
        Map<String, Object> mapLIZIZ;
        if (this.addrParseCache.length() > 0) {
            return this.addrParseCache;
        }
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        String str = "";
        if (liveLifeEnterParams == null || (mapLIZIZ = liveLifeEnterParams.LIZIZ()) == null || (string = FormatExtensionKtKt.getString(mapLIZIZ, "address_info")) == null) {
            string = "";
        }
        if (string.length() == 0) {
            String liveRoomAddressInfo = getLiveRoomAddressInfo();
            if (liveRoomAddressInfo != null) {
                str = liveRoomAddressInfo;
            }
            if (str.length() != 0) {
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "address_info", null, str);
            }
            string = str;
        } else {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "address_info", null, string);
        }
        this.addrParseCache = string;
        return string;
    }

    public final Map<String, Object> getLogInfoV2() {
        Map<String, Object> mapLIZJ;
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null) {
            mapLIZJ = liveLifeEnterParams.LIZJ();
        } else {
            mapLIZJ = null;
        }
        if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "log_info", null, mapLIZJ);
            return mapLIZJ;
        }
        Map<String, Object> liveEnvLogInfo = getLiveEnvLogInfo();
        if (liveEnvLogInfo != null && !liveEnvLogInfo.isEmpty()) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "log_info", null, liveEnvLogInfo);
        }
        return liveEnvLogInfo;
    }

    public final Map<String, Object> getRequestParamsV2() {
        Map<String, Object> mapLIZLLL;
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null) {
            mapLIZLLL = liveLifeEnterParams.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        if (mapLIZLLL != null && !mapLIZLLL.isEmpty()) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "request_params", null, mapLIZLLL);
            return mapLIZLLL;
        }
        Map<String, Object> requestParams = getRequestParams();
        if (requestParams != null && !requestParams.isEmpty()) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "request_params", null, requestParams);
        }
        return requestParams;
    }

    public final String getSaleChannel() {
        String fromEnterLocalLifeLiveParams;
        Map<String, Object> mapLIZIZ;
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null && (mapLIZIZ = liveLifeEnterParams.LIZIZ()) != null) {
            fromEnterLocalLifeLiveParams = FormatExtensionKtKt.getString(mapLIZIZ, "sale_channel");
        } else {
            fromEnterLocalLifeLiveParams = null;
        }
        if (fromEnterLocalLifeLiveParams != null && fromEnterLocalLifeLiveParams.length() != 0) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "sale_channel", null, fromEnterLocalLifeLiveParams);
        } else {
            fromEnterLocalLifeLiveParams = getFromEnterLocalLifeLiveParams("sale_channel");
            if (fromEnterLocalLifeLiveParams != null && fromEnterLocalLifeLiveParams.length() != 0) {
                ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "sale_channel", null, fromEnterLocalLifeLiveParams);
                return fromEnterLocalLifeLiveParams;
            }
        }
        return fromEnterLocalLifeLiveParams;
    }

    public final boolean isAlwaysPinV2() {
        Boolean boolValueOf;
        Map<String, Object> mapLIZIZ;
        C929590aBm liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null && (mapLIZIZ = liveLifeEnterParams.LIZIZ()) != null && (boolValueOf = FormatExtensionKtKt.LIZJ("always_pin", mapLIZIZ)) != null) {
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "新进房", "always_pin", null, boolValueOf);
        } else {
            boolValueOf = Boolean.valueOf(isAlwaysPin());
            ((IPoiLiveDebugService) ServiceManager.get().getService(IPoiLiveDebugService.class)).addDebugData(this.uniqueKey, "老进房", "always_pin", null, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setLiveLifeEnterParams(C929590aBm c929590aBm) {
        this.liveLifeEnterParams = c929590aBm;
    }

    public final void setLiveLifeEnterParamsString(String str) {
        this.liveLifeEnterParamsString = str;
    }

    public final void setPortrait(boolean z) {
        this.isPortrait = z;
    }

    public final void setActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionType = str;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorId = str;
    }

    public final void setCid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cid = str;
    }

    public final void setClickMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickMethod = str;
    }

    public final void setDeliveryStatusStart(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deliveryStatusStart = str;
    }

    public final void setEnterFromMerge(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFromMerge = str;
    }

    public final void setEnterLocalLifeLiveActionParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterLocalLifeLiveActionParams = str;
    }

    public final void setEnterLocalLifeLiveEnvParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterLocalLifeLiveEnvParams = str;
    }

    public final void setEnterLocalLifeLiveParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterLocalLifeLiveParams = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setExtraParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraParams = str;
    }

    public final void setFeedRespFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feedRespFrom = str;
    }

    public final void setImTrackerExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imTrackerExtra = str;
    }

    public final void setLife(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isLife = str;
    }

    public final void setLifeLivePackComponentConfig(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lifeLivePackComponentConfig = str;
    }

    public final void setLifeRefluxInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lifeRefluxInfo = str;
    }

    public final void setLifeShareId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lifeShareId = str;
    }

    public final void setLiveRecommendInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveRecommendInfo = str;
    }

    public final void setLogExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logExtra = str;
    }

    public final void setLogPb(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logPb = str;
    }

    public final void setOtherChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isOtherChannel = str;
    }

    public final void setRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roomId = str;
    }

    public final void setSearchId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchId = str;
    }

    public final void setSearchParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchParams = str;
    }

    public final void setSearchResultId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchResultId = str;
    }

    public final void setUniqueKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueKey = str;
    }

    public final void setVideoId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoId = str;
    }

    private final String getDataFromSession(String str) {
        JSONObject jSONObjectLIZJ;
        String fromEnterLocalLifeLiveParams = getFromEnterLocalLifeLiveParams("trace_session_id");
        if (fromEnterLocalLifeLiveParams != null && (jSONObjectLIZJ = C2340441Gch.LIZJ(fromEnterLocalLifeLiveParams)) != null) {
            return jSONObjectLIZJ.optString(str);
        }
        return null;
    }

    private final String getFromEnterLocalLifeLiveParams(String str) {
        boolean z;
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String strOptString = null;
        if (!z) {
            if (this.enterLocalLifeLiveParams.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                try {
                    strOptString = new JSONObject(this.enterLocalLifeLiveParams).optString(str);
                    return strOptString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "gfenlocliflivp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return strOptString;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getDataFromSessionV2(java.lang.String r7) {
        /*
            r6 = this;
            X.0aBm r0 = r6.getLiveLifeEnterParams()
            java.lang.String r1 = "trace_session_id"
            r4 = 0
            if (r0 == 0) goto L5f
            java.util.Map r0 = r0.LIZIZ()
            if (r0 == 0) goto L5f
            java.lang.String r5 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.getString(r0, r1)
        L13:
            if (r5 == 0) goto L3d
            int r0 = r5.length()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService> r0 = com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService r0 = (com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService) r0
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "新进房"
            java.lang.String r3 = "trace_session_id"
            r0.addDebugData(r1, r2, r3, r4, r5)
        L30:
            if (r5 == 0) goto L3c
        L32:
            org.json.JSONObject r0 = X.C2340441Gch.LIZJ(r5)
            if (r0 == 0) goto L3c
            java.lang.String r4 = r0.optString(r7)
        L3c:
            return r4
        L3d:
            java.lang.String r5 = r6.getFromEnterLocalLifeLiveParams(r1)
            if (r5 == 0) goto L3c
            int r0 = r5.length()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService> r0 = com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService r0 = (com.ss.android.ugc.aweme.poi.service.IPoiLiveDebugService) r0
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "老进房"
            java.lang.String r3 = "trace_session_id"
            r0.addDebugData(r1, r2, r3, r4, r5)
            goto L30
        L5f:
            r5 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo.getDataFromSessionV2(java.lang.String):java.lang.String");
    }

    public static final void getLiveSDKLogExtra$addDataToResult(Map<String, String> map, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mo.liv40", "glivsdklext14dtres", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void getLifeInitialInfo$lambda$2$addData(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (C2340461Gcj.LIZJ(str2)) {
            jSONObject.put(str, str2);
        }
    }
}
