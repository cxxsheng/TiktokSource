package com.bytedance.locallife.live.model;

import X.C02MG;
import X.C1022990ccQ;
import X.C1GM0;
import X.C2340451Gci;
import X.C2340471Gck;
import X.C2342301Gfh;
import X.C2343681Ghv;
import X.C929580aBl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
    public static final C1GM0 Companion = new Object() { // from class: X.1GM0
    };
    public boolean isAnchor;
    public boolean isPortrait;
    public C929580aBl liveLifeEnterParams;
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "isalwpin", "java/lang/Exception", ProfileManager.VERSION);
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
            return C02MG.LJIIIIZZ((JSONObject) objOpt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "gautanci", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private final Map<String, Object> getLiveEnvLogInfo() {
        try {
            String logInfo = new JSONObject(this.enterLocalLifeLiveEnvParams).optString("log_info");
            Intrinsics.checkNotNullExpressionValue(logInfo, "logInfo");
            return C02MG.LJII(logInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "glivenvli", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }

    private final Map<String, Object> getRequestParams() {
        try {
            Object objOpt = new JSONObject(this.enterLocalLifeLiveEnvParams).opt("request_params");
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            return C02MG.LJIIIIZZ((JSONObject) objOpt);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "grep", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final Map<String, Object> getAutoAnchorInfoV2() {
        Map<String, Object> autoAnchorInfo;
        Map<String, Object> mapLIZIZ;
        C929580aBl liveLifeEnterParams = getLiveLifeEnterParams();
        Object obj = null;
        if (liveLifeEnterParams != null && (mapLIZIZ = liveLifeEnterParams.LIZIZ()) != null) {
            obj = mapLIZIZ.get("anchor_item_params");
        }
        if ((obj instanceof Map) && (autoAnchorInfo = (Map) obj) != null) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "新进房", "anchor_item_params", null, autoAnchorInfo);
        } else {
            autoAnchorInfo = getAutoAnchorInfo();
            if (autoAnchorInfo != null) {
                HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "老进房", "anchor_item_params", null, autoAnchorInfo);
                return autoAnchorInfo;
            }
        }
        return autoAnchorInfo;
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

    public final C929580aBl getLiveLifeEnterParams() {
        C929580aBl c929580aBl;
        if (this.liveLifeEnterParams == null) {
            try {
                c929580aBl = (C929580aBl) LiveLifeSaaSUtil.LIZJ().fromJson(this.liveLifeEnterParamsString, C929580aBl.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "glivlifenp", "java/lang/Exception", ProfileManager.VERSION);
                c929580aBl = null;
            }
            this.liveLifeEnterParams = c929580aBl;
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
            String addr = new JSONObject(this.enterLocalLifeLiveEnvParams).optString("address_info");
            Intrinsics.checkNotNullExpressionValue(addr, "addr");
            this.addrParseCache = addr;
            return addr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "glivroaddi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final Map<String, Object> getLogInfoV2() {
        Map<String, Object> mapLIZJ;
        C929580aBl liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null) {
            mapLIZJ = liveLifeEnterParams.LIZJ();
        } else {
            mapLIZJ = null;
        }
        if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "新进房", "log_info", null, mapLIZJ);
            return mapLIZJ;
        }
        Map<String, Object> liveEnvLogInfo = getLiveEnvLogInfo();
        if (liveEnvLogInfo != null && !liveEnvLogInfo.isEmpty()) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "老进房", "log_info", null, liveEnvLogInfo);
        }
        return liveEnvLogInfo;
    }

    public final Map<String, Object> getRequestParamsV2() {
        Map<String, Object> mapLIZLLL;
        C929580aBl liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null) {
            mapLIZLLL = liveLifeEnterParams.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        if (mapLIZLLL != null && !mapLIZLLL.isEmpty()) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "新进房", "request_params", null, mapLIZLLL);
            return mapLIZLLL;
        }
        Map<String, Object> requestParams = getRequestParams();
        if (requestParams != null && !requestParams.isEmpty()) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "老进房", "request_params", null, requestParams);
        }
        return requestParams;
    }

    public final Map<String, Object> getLiveRecommendInfoMap() {
        List<String> listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, Object> mapLJII = C02MG.LJII(this.liveRecommendInfo);
            C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
            if (c2343681GhvLJFF == null || (listListOf = c2343681GhvLJFF.LJIJI()) == null) {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"groupon_anchor_strategy", "anchor_identity", "btm_stand_data", "room_zlb_info"});
            }
            for (String str : listListOf) {
                Object obj = mapLJII.get(str);
                if (obj != null) {
                    linkedHashMap.put(str, obj);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "getLiveRecommendInfoMap", "java/lang/Exception", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public final String getLiveRoomAddressInfoV2() {
        String strLIZ;
        Map<String, Object> mapLIZIZ;
        if (this.addrParseCache.length() > 0) {
            return this.addrParseCache;
        }
        C929580aBl liveLifeEnterParams = getLiveLifeEnterParams();
        String str = "";
        if (liveLifeEnterParams == null || (mapLIZIZ = liveLifeEnterParams.LIZIZ()) == null || (strLIZ = C1022990ccQ.LIZ(mapLIZIZ, "address_info")) == null) {
            strLIZ = "";
        }
        if (strLIZ.length() == 0) {
            String liveRoomAddressInfo = getLiveRoomAddressInfo();
            if (liveRoomAddressInfo != null) {
                str = liveRoomAddressInfo;
            }
            if (str.length() != 0) {
                HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "老进房", "address_info", null, str);
            }
            strLIZ = str;
        } else {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "新进房", "address_info", null, strLIZ);
        }
        this.addrParseCache = strLIZ;
        return strLIZ;
    }

    public final String getSaleChannel() {
        String fromEnterLocalLifeLiveParams;
        Map<String, Object> mapLIZIZ;
        C929580aBl liveLifeEnterParams = getLiveLifeEnterParams();
        if (liveLifeEnterParams != null && (mapLIZIZ = liveLifeEnterParams.LIZIZ()) != null) {
            fromEnterLocalLifeLiveParams = C1022990ccQ.LIZ(mapLIZIZ, "sale_channel");
        } else {
            fromEnterLocalLifeLiveParams = null;
        }
        if (fromEnterLocalLifeLiveParams != null && fromEnterLocalLifeLiveParams.length() != 0) {
            HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "新进房", "sale_channel", null, fromEnterLocalLifeLiveParams);
        } else {
            fromEnterLocalLifeLiveParams = getFromEnterLocalLifeLiveParams("sale_channel");
            if (fromEnterLocalLifeLiveParams != null && fromEnterLocalLifeLiveParams.length() != 0) {
                HostServiceUtilsKt.LJJIIZ().addDebugData(this.uniqueKey, "老进房", "sale_channel", null, fromEnterLocalLifeLiveParams);
                return fromEnterLocalLifeLiveParams;
            }
        }
        return fromEnterLocalLifeLiveParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isAlwaysPinV2() {
        /*
            r6 = this;
            X.0aBl r0 = r6.getLiveLifeEnterParams()
            if (r0 == 0) goto L46
            java.util.Map r1 = r0.LIZIZ()
            if (r1 == 0) goto L46
            java.lang.String r0 = "always_pin"
            java.lang.Object r5 = r1.get(r0)
            if (r5 == 0) goto L46
            kotlin.jvm.internal.BooleanCompanionObject r0 = kotlin.jvm.internal.BooleanCompanionObject.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L33
            java.lang.Boolean r5 = (java.lang.Boolean) r5
        L1e:
            if (r5 == 0) goto L46
            X.16VP r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIIZ()
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "新进房"
            java.lang.String r3 = "always_pin"
            r4 = 0
            r0.addDebugData(r1, r2, r3, r4, r5)
        L2e:
            boolean r0 = r5.booleanValue()
            return r0
        L33:
            kotlin.jvm.internal.StringCompanionObject r0 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L46
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = java.lang.Boolean.parseBoolean(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            goto L1e
        L46:
            boolean r0 = r6.isAlwaysPin()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            X.16VP r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIIZ()
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "老进房"
            java.lang.String r3 = "always_pin"
            r4 = 0
            r0.addDebugData(r1, r2, r3, r4, r5)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo.isAlwaysPinV2():boolean");
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setLiveLifeEnterParams(C929580aBl c929580aBl) {
        this.liveLifeEnterParams = c929580aBl;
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
        if (fromEnterLocalLifeLiveParams != null && (jSONObjectLIZJ = C2340451Gci.LIZJ(fromEnterLocalLifeLiveParams)) != null) {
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "gfenlocliflivp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return strOptString;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getDataFromSessionV2(java.lang.String r7) {
        /*
            r6 = this;
            X.0aBl r0 = r6.getLiveLifeEnterParams()
            java.lang.String r1 = "trace_session_id"
            r4 = 0
            if (r0 == 0) goto L4f
            java.util.Map r0 = r0.LIZIZ()
            if (r0 == 0) goto L4f
            java.lang.String r5 = X.C1022990ccQ.LIZ(r0, r1)
        L13:
            if (r5 == 0) goto L35
            int r0 = r5.length()
            if (r0 == 0) goto L35
            X.16VP r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIIZ()
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "新进房"
            java.lang.String r3 = "trace_session_id"
            r0.addDebugData(r1, r2, r3, r4, r5)
        L28:
            if (r5 == 0) goto L34
        L2a:
            org.json.JSONObject r0 = X.C2340451Gci.LIZJ(r5)
            if (r0 == 0) goto L34
            java.lang.String r4 = r0.optString(r7)
        L34:
            return r4
        L35:
            java.lang.String r5 = r6.getFromEnterLocalLifeLiveParams(r1)
            if (r5 == 0) goto L34
            int r0 = r5.length()
            if (r0 == 0) goto L2a
            X.16VP r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIIZ()
            java.lang.String r1 = r6.uniqueKey
            java.lang.String r2 = "老进房"
            java.lang.String r3 = "trace_session_id"
            r0.addDebugData(r1, r2, r3, r4, r5)
            goto L28
        L4f:
            r5 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo.getDataFromSessionV2(java.lang.String):java.lang.String");
    }

    public static final void getLiveSDKLogExtra$addDataToResult(Map<String, String> map, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "dataJson.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String strOptString = jSONObject.optString(key);
                Intrinsics.checkNotNullExpressionValue(strOptString, "dataJson.optString(key)");
                map.put(key, strOptString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.mo.liv40", "glivsdklext14dtres", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void getLifeInitialInfo$lambda$2$addData(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (C2340471Gck.LIZJ(str2)) {
            jSONObject.put(str, str2);
        }
    }
}
