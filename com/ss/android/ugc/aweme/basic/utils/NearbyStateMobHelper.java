package com.ss.android.ugc.aweme.basic.utils;

import X.C1009520cGh;
import X.C979750bUg;
import X.C997300bwz;
import X.C997440bxD;
import X.C997450bxE;
import X.C997670bxa;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS13S1210000_23;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyStateMobHelper {
    public static final NearbyStateMobHelper LIZ = new NearbyStateMobHelper();
    public static final Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();

    public final void LJIILL(Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        Map map = (Map) ((LinkedHashMap) LIZIZ).get("collection_poi");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                addFunForEach.invoke(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void LJIILLIIL(String eventType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LIZIZ.put(eventType, map);
    }

    public final void LIZJ(Aweme aweme, String eventType, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LJIIL(aweme, eventType, addFunForEach);
        LIZIZ(aweme, eventType, addFunForEach, false);
    }

    public final void LJ(String eventType, String roomId, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LIZLLL(eventType, roomId, null, null, false, addFunForEach);
    }

    public final void LJI(String eventType, String roomId, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LJFF(eventType, roomId, null, null, false, addFunForEach);
    }

    public final void LJIIJJI(Aweme aweme, String eventType, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LIZIZ(aweme, eventType, addFunForEach, false);
        LIZ(eventType, aweme, false, addFunForEach);
    }

    public final void LJIILJJIL(Aweme aweme, String eventType, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LJIIL(aweme, eventType, addFunForEach);
        LIZIZ(aweme, eventType, addFunForEach, false);
    }

    public static void LJIIL(Aweme aweme, String str, Function2 function2) throws JSONException {
        GrouponTransStruct grouponTransStruct;
        GrouponTransStruct grouponTransStruct2;
        String str2;
        boolean z = true;
        if ((StringUtilsKt.isNonNullOrEmpty(str) && (str2 = C997450bxE.LIZIZ) != null && StringsKt__StringsJVMKt.equals(str2, str, true)) || Intrinsics.areEqual(str, "homepage_fresh")) {
            Integer numValueOf = null;
            if (C997450bxE.LIZ) {
                boolean zLJII = C979750bUg.LJII(str);
                String str3 = ProfileManager.VERSION;
                if (zLJII) {
                    function2.invoke("life_homepage_fresh_type", MobUtil.LIZLLL(aweme));
                    function2.invoke("life_fresh_action_type", "fresh_inner_feed");
                    if (Intrinsics.areEqual(aweme, NearbyInnerPageUtils.LIZ)) {
                        function2.invoke("first_inner_item", ProfileManager.VERSION);
                    } else {
                        function2.invoke("first_inner_item", "0");
                    }
                    if (aweme == null || !aweme.isAd()) {
                        z = false;
                    }
                    if (z) {
                        function2.invoke("life_is_ad", ProfileManager.VERSION);
                    } else {
                        function2.invoke("life_is_ad", "0");
                    }
                    if (aweme != null && (grouponTransStruct2 = aweme.getGrouponTransStruct()) != null) {
                        numValueOf = Integer.valueOf(grouponTransStruct2.LIZIZ());
                    }
                    JSONObject jSONObjectLIZ = C997300bwz.LIZ(aweme, C979750bUg.LIZJ(numValueOf));
                    Iterator<String> itKeys = jSONObjectLIZ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        function2.invoke(next, jSONObjectLIZ.optString(next));
                    }
                    return;
                }
                if (aweme != null) {
                    if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(aweme.grouponOutRecommendInfo)) {
                        function2.invoke("initial_recommend_info", aweme.grouponOutRecommendInfo);
                    }
                    if (!aweme.isSourcFromNearbyInner) {
                        str3 = "0";
                    }
                    function2.invoke("life_ec_inner_feed_type", str3);
                    return;
                }
                return;
            }
            function2.invoke("life_homepage_fresh_type", MobUtil.LIZLLL(aweme));
            function2.invoke("life_fresh_action_type", "fresh_inner_feed");
            if (aweme != null && (grouponTransStruct = aweme.getGrouponTransStruct()) != null) {
                numValueOf = Integer.valueOf(grouponTransStruct.LIZIZ());
            }
            JSONObject jSONObjectLIZ2 = C997300bwz.LIZ(aweme, C979750bUg.LIZJ(numValueOf));
            Iterator<String> itKeys2 = jSONObjectLIZ2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                Intrinsics.checkNotNull(next2);
                function2.invoke(next2, jSONObjectLIZ2.optString(next2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2 A[Catch: JSONException -> 0x0135, TRY_ENTER, TryCatch #0 {JSONException -> 0x0135, blocks: (B:18:0x004f, B:20:0x0059, B:21:0x0060, B:23:0x007c, B:25:0x0082, B:26:0x008a, B:31:0x0095, B:33:0x009b, B:42:0x00ad, B:44:0x00b3, B:45:0x00b9, B:48:0x00c5, B:54:0x00d2, B:56:0x00d9, B:58:0x00df, B:64:0x00ee, B:66:0x00f3, B:68:0x00f9, B:70:0x00ff, B:73:0x0106, B:77:0x0114, B:79:0x011a, B:81:0x0120, B:82:0x0129, B:84:0x0131, B:74:0x010a, B:55:0x00d6), top: B:90:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6 A[Catch: JSONException -> 0x0135, TryCatch #0 {JSONException -> 0x0135, blocks: (B:18:0x004f, B:20:0x0059, B:21:0x0060, B:23:0x007c, B:25:0x0082, B:26:0x008a, B:31:0x0095, B:33:0x009b, B:42:0x00ad, B:44:0x00b3, B:45:0x00b9, B:48:0x00c5, B:54:0x00d2, B:56:0x00d9, B:58:0x00df, B:64:0x00ee, B:66:0x00f3, B:68:0x00f9, B:70:0x00ff, B:73:0x0106, B:77:0x0114, B:79:0x011a, B:81:0x0120, B:82:0x0129, B:84:0x0131, B:74:0x010a, B:55:0x00d6), top: B:90:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ee A[Catch: JSONException -> 0x0135, TRY_ENTER, TryCatch #0 {JSONException -> 0x0135, blocks: (B:18:0x004f, B:20:0x0059, B:21:0x0060, B:23:0x007c, B:25:0x0082, B:26:0x008a, B:31:0x0095, B:33:0x009b, B:42:0x00ad, B:44:0x00b3, B:45:0x00b9, B:48:0x00c5, B:54:0x00d2, B:56:0x00d9, B:58:0x00df, B:64:0x00ee, B:66:0x00f3, B:68:0x00f9, B:70:0x00ff, B:73:0x0106, B:77:0x0114, B:79:0x011a, B:81:0x0120, B:82:0x0129, B:84:0x0131, B:74:0x010a, B:55:0x00d6), top: B:90:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a A[Catch: JSONException -> 0x0135, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0135, blocks: (B:18:0x004f, B:20:0x0059, B:21:0x0060, B:23:0x007c, B:25:0x0082, B:26:0x008a, B:31:0x0095, B:33:0x009b, B:42:0x00ad, B:44:0x00b3, B:45:0x00b9, B:48:0x00c5, B:54:0x00d2, B:56:0x00d9, B:58:0x00df, B:64:0x00ee, B:66:0x00f3, B:68:0x00f9, B:70:0x00ff, B:73:0x0106, B:77:0x0114, B:79:0x011a, B:81:0x0120, B:82:0x0129, B:84:0x0131, B:74:0x010a, B:55:0x00d6), top: B:90:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0131 A[Catch: JSONException -> 0x0135, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0135, blocks: (B:18:0x004f, B:20:0x0059, B:21:0x0060, B:23:0x007c, B:25:0x0082, B:26:0x008a, B:31:0x0095, B:33:0x009b, B:42:0x00ad, B:44:0x00b3, B:45:0x00b9, B:48:0x00c5, B:54:0x00d2, B:56:0x00d9, B:58:0x00df, B:64:0x00ee, B:66:0x00f3, B:68:0x00f9, B:70:0x00ff, B:73:0x0106, B:77:0x0114, B:79:0x011a, B:81:0x0120, B:82:0x0129, B:84:0x0131, B:74:0x010a, B:55:0x00d6), top: B:90:0x004f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.Boolean r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper.LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean, java.lang.String):java.lang.String");
    }

    public final void LJII(Aweme aweme, String eventType, String str, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LJIIIIZZ(eventType, aweme, false, addFunForEach);
    }

    public final void LJIIIZ(Aweme aweme, String eventType, String str, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LJIIJ(eventType, aweme, false, addFunForEach);
    }

    public final void LJIIIIZZ(String eventType, Aweme aweme, boolean z, Function2 addFunForEach) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        if (C997440bxD.LIZIZ(aweme, eventType)) {
            addFunForEach.invoke("live_entrance", "inner_feed");
            LIZIZ(aweme, eventType, addFunForEach, z);
            if (!z) {
                if (aweme == null || (strValueOf = String.valueOf(aweme.feedPosition + 1)) == null) {
                    strValueOf = "";
                }
                addFunForEach.invoke("show_order", strValueOf);
            }
        }
    }

    public final void LJIIJ(String eventType, Aweme aweme, boolean z, Function2 addFunForEach) {
        String string;
        String strValueOf;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        LIZ(eventType, aweme, true, addFunForEach);
        if (C997450bxE.LIZ) {
            addFunForEach.invoke("live_entrance", "inner_feed");
            if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                string = Long.valueOf(roomLIZ.getRoomId()).toString();
            } else {
                string = null;
            }
            addFunForEach.invoke("room_id", string);
            if (z) {
                addFunForEach.invoke("life_fresh_action_type", "fresh_inner_live");
                return;
            }
            if (aweme == null || (strValueOf = String.valueOf(aweme.feedPosition + 1)) == null) {
                strValueOf = "";
            }
            addFunForEach.invoke("show_order", strValueOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, boolean r13, kotlin.jvm.functions.Function2 r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, kotlin.jvm.functions.Function2):void");
    }

    public static void LIZIZ(Aweme aweme, String str, Function2 function2, boolean z) {
        String str2;
        C997670bxa c997670bxaLIZ;
        if (aweme != null && (str2 = aweme.lifeGuessLikeSessionId) != null && str2.length() != 0 && C997440bxD.LIZIZ(aweme, str) && (c997670bxaLIZ = C997440bxD.LIZ(str2)) != null) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            HashMap map = new HashMap();
            if (Intrinsics.areEqual(aweme.getAid(), c997670bxaLIZ.LIZJ.getAid())) {
                map.put("first_inner_item", ProfileManager.VERSION);
            } else {
                map.put("first_inner_item", "0");
            }
            map.put("inner_card_order", String.valueOf(aweme.feedPosition + 1));
            map.put("initial_item_id", c997670bxaLIZ.LIZJ.getAid());
            map.put("outer_card_id", c997670bxaLIZ.LIZJ.getAid());
            Map<String, String> trackParamsPage = c997670bxaLIZ.LIZJ.getTrackParamsPage();
            if (trackParamsPage != null) {
                for (Map.Entry<String, String> entry : trackParamsPage.entrySet()) {
                    if (C1009520cGh.LIZ(entry.getValue()) && !c997670bxaLIZ.LIZLLL.contains(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            Map<String, String> trackParamsSelf = c997670bxaLIZ.LIZJ.getTrackParamsSelf();
            if (trackParamsSelf != null) {
                for (Map.Entry<String, String> entry2 : trackParamsSelf.entrySet()) {
                    if (Intrinsics.areEqual("recommend_info", entry2.getKey())) {
                        map.put("initial_recommend_info", entry2.getValue());
                        if (Intrinsics.areEqual(aweme.getAid(), c997670bxaLIZ.LIZJ.getAid())) {
                            map.put("recommend_info", entry2.getValue());
                        }
                    }
                    if (Intrinsics.areEqual("is_right", entry2.getKey())) {
                        map.put("is_right", entry2.getValue());
                    }
                    if (Intrinsics.areEqual("show_index", entry2.getKey())) {
                        map.put("outer_card_order", entry2.getValue());
                    }
                    if (Intrinsics.areEqual("distance_label", entry2.getKey())) {
                        map.put("distance_label", entry2.getValue());
                    }
                    if (Intrinsics.areEqual("poi_distance", entry2.getKey())) {
                        map.put("poi_distance", entry2.getValue());
                    }
                }
            }
            GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
            if (grouponTransStruct != null && C1009520cGh.LIZ(grouponTransStruct.LIZJ())) {
                map.put("recommend_info", grouponTransStruct.LIZJ());
                if (z) {
                    map.put("initial_recommend_info", grouponTransStruct.LIZJ());
                }
            }
            if (z) {
                map.put("life_fresh_action_type", "fresh_inner_live");
            } else {
                map.put("life_fresh_action_type", "fresh_inner_feed");
                if (aweme.isAd()) {
                    map.put("life_is_ad", ProfileManager.VERSION);
                } else {
                    map.put("life_is_ad", "0");
                }
            }
            for (Map.Entry entry3 : map.entrySet()) {
                if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty((String) entry3.getValue())) {
                    function2.invoke(entry3.getKey(), entry3.getValue());
                }
            }
        }
    }

    public final void LJFF(String eventType, String roomId, String str, Aweme aweme, boolean z, Function2<? super String, ? super String, Unit> addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        C979750bUg.LJIIIZ(eventType, new ALambdaS13S1210000_23(aweme, (Aweme) str, (String) addFunForEach, (Function2<? super String, ? super String, Unit>) z, true));
    }

    public final void LIZLLL(String eventType, String roomId, String str, Aweme aweme, boolean z, Function2<? super String, ? super String, Unit> addFunForEach) {
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        if (C997440bxD.LIZIZ(aweme, eventType)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (aweme == null) {
                aweme = AwemeService.LJIJI().getAwemeById(str);
            }
            jSONObject2.put("live_entrance", "inner_feed");
            LIZIZ(aweme, eventType, new ALambdaS939S0100000_2(jSONObject2, 20), z);
            if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                jSONObject2.put("room_id", String.valueOf(roomLIZ.getRoomId()));
            }
            jSONObject.put("life_extra_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("log_info", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            addFunForEach.invoke("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
