package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder;

import X.C1006140cBF;
import X.C1009520cGh;
import X.C16EO;
import X.C1972707hK;
import X.C547560LSt;
import X.C975750bOE;
import X.C979750bUg;
import X.C980760bWJ;
import X.C986890bgC;
import X.C988060bi5;
import X.C997120bwh;
import X.C997130bwi;
import X.C997300bwz;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyVideoMobHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyC2CardMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJI() {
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

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            if (r4 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r4.getAnchorInfo()     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto Ld
            java.lang.String r1 = r0.getLogExtra()     // Catch: java.lang.Throwable -> L1c
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 != 0) goto L16
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1c
            r0.<init>()     // Catch: java.lang.Throwable -> L1c
            return r0
        L16:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
            return r0
        L1c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.c2.f.hol.nea57"
            java.lang.String r2 = "gancexmpar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    public static JSONObject LIZIZ(Aweme aweme) {
        String extra;
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                    String strOptString = new JSONObject(extra).optString("log_extra");
                    if (strOptString == null) {
                        return new JSONObject();
                    }
                    return new JSONObject(strOptString);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.hol.nea57", "ganclex", "java/lang/Throwable", ProfileManager.VERSION);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    public static String LIZLLL(Aweme aweme) {
        String str;
        if (aweme == null) {
            return "unknown";
        }
        if (aweme.isLive()) {
            if (C997120bwh.LIZIZ(aweme)) {
                str = "sales_rooms";
            } else {
                str = "live";
            }
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        if (aweme.isMultiImage()) {
            return "picture";
        }
        return str;
    }

    public static String LJII(NearbyPageType pageType) {
        String name;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C1006140cBF.LJIIJ(pageType) != null) {
            return C1006140cBF.LJIIJ(pageType).getName();
        }
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(pageType);
        if (cityBeanLIZIZ != null && (name = cityBeanLIZIZ.getName()) != null) {
            return name;
        }
        NearbyCities.CityBean cityBeanLIZIZ2 = C1006140cBF.LIZIZ(pageType);
        if (cityBeanLIZIZ2 != null) {
            return cityBeanLIZIZ2.getName();
        }
        return null;
    }

    public static Map LIZJ(Aweme aweme, NearbyPageType pageType, C980760bWJ c980760bWJ) {
        Object obj;
        Object obj2;
        String str;
        String code;
        String productId;
        String strOptString;
        String strOptString2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiExtJsonStruct poiExtJsonStruct2;
        String cityCode;
        PoiExtJsonStruct poiExtJsonStruct3;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiBackendType poiBackendType;
        GrouponTransStruct grouponTransStruct;
        HashMap<String, String> nearbyTrackParam;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        MobUtil.LIZIZ(aweme, pageType, c980760bWJ, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils$getCommonMobParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String key = str2;
                String value = str3;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                linkedHashMap.put(key, value);
                return Unit.INSTANCE;
            }
        });
        String str2 = ProfileManager.VERSION;
        if (aweme == null || !aweme.isAd()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("life_is_ad", obj);
        linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
        if (aweme == null || !aweme.nearbyIsRight) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_right", obj2);
        if (aweme != null) {
            str = aweme.nearbyOuterCardId;
        } else {
            str = null;
        }
        linkedHashMap.put("outer_card_id", str);
        if (aweme != null && (nearbyTrackParam = aweme.getNearbyTrackParam()) != null) {
            for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (c980760bWJ != null) {
            linkedHashMap.put("groupon_session_id", c980760bWJ.c);
            linkedHashMap.put("fresh_session_id", c980760bWJ.b);
            linkedHashMap.put("feed_list_id", c980760bWJ.a);
        }
        if (aweme != null && (grouponTransStruct = aweme.getGrouponTransStruct()) != null) {
            linkedHashMap.put("recommend_info", grouponTransStruct.LIZJ());
        }
        String str3 = "";
        NearbyVideoMobHelper.LIZ.LIZIZ(aweme, C979750bUg.LJIIJ(pageType), "", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils$getCommonMobParams$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str4, String str5) {
                String key = str4;
                String str6 = str5;
                Intrinsics.checkNotNullParameter(key, "key");
                Map<String, String> map = linkedHashMap;
                if (str6 == null) {
                    str6 = "";
                }
                map.put(key, str6);
                return Unit.INSTANCE;
            }
        });
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        if (aweme != null) {
            if (!C986890bgC.LJ(aweme)) {
                str2 = "0";
            }
            linkedHashMap.put("is_bigcard", str2);
            linkedHashMap.put("group_id", C16EO.LIZIZ(aweme));
            linkedHashMap.put("author_id", C16EO.LIZJ(aweme));
            linkedHashMap.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            linkedHashMap.put("poi_id", C16EO.LJJIFFI(aweme));
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
                code = "";
            }
            linkedHashMap.put("poi_backend_type", code);
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 == null || (poiExtJsonStruct3 = poiStruct2.poiJsonStruct) == null || (poiAnchorInfoExtra = poiExtJsonStruct3.getPoiAnchorInfoExtra()) == null || (productId = poiAnchorInfoExtra.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("product_id", productId);
            linkedHashMap.put("life_anchor_product_id", LIZ(aweme).optString("life_anchor_product_id"));
            linkedHashMap.put("life_anchor_type", LIZ(aweme).optString("life_anchor_type"));
            linkedHashMap.put("life_anchor_poi_combo_id", LIZ(aweme).optString("life_anchor_poi_combo_id"));
            PoiStruct poiStruct3 = aweme.getPoiStruct();
            if (poiStruct3 != null && (cityCode = poiStruct3.getCityCode()) != null) {
                str3 = cityCode;
            }
            linkedHashMap.put("poi_city", str3);
            PoiStruct poiStruct4 = aweme.getPoiStruct();
            if (poiStruct4 == null || (poiExtJsonStruct2 = poiStruct4.poiJsonStruct) == null || (strOptString = poiExtJsonStruct2.getProductType()) == null) {
                strOptString = LIZIZ(aweme).optString("product_type");
            }
            linkedHashMap.put("product_type", strOptString);
            PoiStruct poiStruct5 = aweme.getPoiStruct();
            if (poiStruct5 == null || (poiExtJsonStruct = poiStruct5.poiJsonStruct) == null || (strOptString2 = poiExtJsonStruct.getProductBizline()) == null) {
                strOptString2 = LIZIZ(aweme).optString("product_bizline");
            }
            linkedHashMap.put("product_bizline", strOptString2);
            linkedHashMap.put("feed_type", LIZLLL(aweme));
        }
        linkedHashMap.put("tab_city", LJI());
        linkedHashMap.put("enter_from", C979750bUg.LJIIJ(pageType));
        return linkedHashMap;
    }

    public static Map LJFF(Aweme aweme, NearbyPageType pageType, C980760bWJ c980760bWJ) {
        Object obj;
        Object obj2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zIsAd = aweme.isAd();
        String str = ProfileManager.VERSION;
        if (!zIsAd) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("life_is_ad", obj);
        MobUtil.LIZ(aweme, c980760bWJ, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils$getLiveShowParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String key = str2;
                String value = str3;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                linkedHashMap.put(key, value);
                return Unit.INSTANCE;
            }
        });
        linkedHashMap.put("is_cache_data", "0");
        linkedHashMap.put("is_life_preload", "0");
        GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
        if (grouponTransStruct != null) {
            linkedHashMap.put("room_type_v2", grouponTransStruct.LIZLLL());
            linkedHashMap.put("brand_id", grouponTransStruct.LIZ());
            linkedHashMap.put("recommend_info", grouponTransStruct.LIZJ());
        }
        if (!aweme.nearbyIsRight) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_right", obj2);
        linkedHashMap.put("outer_card_id", aweme.nearbyOuterCardId);
        HashMap<String, String> nearbyTrackParam = aweme.getNearbyTrackParam();
        if (nearbyTrackParam != null) {
            for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (c980760bWJ != null) {
            linkedHashMap.put("groupon_session_id", c980760bWJ.c);
            linkedHashMap.put("fresh_session_id", c980760bWJ.b);
        }
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType));
        linkedHashMap.put("tab_city", LJII(pageType));
        linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
        linkedHashMap.put("enter_from_merge", C979750bUg.LJIIJ(pageType));
        linkedHashMap.put("enter_method", "double_cover");
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null && (ownerUserIdString = roomLIZ.getOwnerUserIdString()) != null) {
            linkedHashMap.put("anchor_id", ownerUserIdString);
        }
        Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ2 != null) {
            linkedHashMap.put("room_id", String.valueOf(roomLIZ2.getRoomId()));
        }
        linkedHashMap.put("request_id", aweme.getRequestId());
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("video_id", aweme.getAid());
        Room roomLIZ3 = AwemeUtilsKt.LIZ(aweme);
        Boolean boolValueOf = null;
        if (roomLIZ3 != null && (roomSpecificSceneTypeInfo = roomLIZ3.sceneTypeInfo) != null) {
            boolValueOf = Boolean.valueOf(C547560LSt.LIZLLL(Boolean.valueOf(roomSpecificSceneTypeInfo.isLife()), false));
        }
        linkedHashMap.put("is_life", C547560LSt.LIZ(boolValueOf));
        NearbyVideoAttribute nearbyVideoAttribute = aweme.nearbyVideoAttribute;
        if (nearbyVideoAttribute == null || !C997130bwi.LIZ(nearbyVideoAttribute)) {
            str = "0";
        }
        linkedHashMap.put("is_watching", str);
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(pageType);
        if (nearbyEnterStatusHelperLIZ != null) {
            C988060bi5 c988060bi5LIZ = nearbyEnterStatusHelperLIZ.LIZ();
            linkedHashMap.put("previous_enter_from", c988060bi5LIZ.LIZJ);
            linkedHashMap.put("previous_enter_method", c988060bi5LIZ.LIZLLL);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(true ^ mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry2 : mapCreateReportParams.entrySet()) {
            if (entry2.getValue() != null) {
                linkedHashMap.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        return linkedHashMap;
    }

    public static Map LJIIIIZZ(NearbyC2CardData nearbyC2CardData, C980760bWJ c980760bWJ, Aweme aweme, NearbyPageType pageType) {
        String string;
        boolean z;
        Object obj;
        String cityCode;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map mapLIZJ = LIZJ(aweme, pageType, c980760bWJ);
        boolean z2 = true;
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct == null || (cityCode = poiStruct.getCityCode()) == null || !StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            mapLIZJ.put("poi_device_samecity", obj);
        }
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            string = Long.valueOf(statistics.getDiggCount()).toString();
        } else {
            string = null;
        }
        mapLIZJ.put("like_cnt", string);
        if (nearbyC2CardData != null && nearbyC2CardData.isCache()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            mapLIZJ.put("is_cache_data", ProfileManager.VERSION);
        } else {
            mapLIZJ.put("is_cache_data", "0");
        }
        if (nearbyC2CardData == null || !nearbyC2CardData.isPreload()) {
            z2 = false;
        }
        if (z2) {
            mapLIZJ.put("is_life_preload", ProfileManager.VERSION);
        } else {
            mapLIZJ.put("is_life_preload", "0");
        }
        if (!aweme.isLive() && C1009520cGh.LIZ(aweme.getAid())) {
            mapLIZJ.put("item_id", aweme.getAid());
        }
        return mapLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r8, X.C980760bWJ r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r11) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils.LJ(com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, X.0bWJ, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):java.util.Map");
    }
}
