package com.ss.android.ugc.aweme.payment.trackevent;

import X.C1685300tqf;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694940u6D;
import X.C1695730u7U;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.experiment.FeedPlayletCustomAllParamsSetting;
import com.ss.android.ugc.aweme.payment.experiment.FeedPlayletCustomParamsSetting;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedPaymentTrackUtil {
    public static boolean LIZIZ;
    public static final Companion LIZ = new Companion();
    public static final Map<String, C1685300tqf> LIZJ = new LinkedHashMap();

    public static final class Companion {
        public static Map LJIIJ(FeedParam feedParam) {
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            return LJIIJJI(feedParam.getLogExtra().get("track_params"));
        }

        public static Map LIZ(FeedParam feedParam) {
            if (feedParam == null) {
                return new LinkedHashMap();
            }
            Map mapLIZIZ = LIZIZ(feedParam.getLogExtra().get("log_extra"));
            if (FeedPlayletCustomParamsSetting.LIZ()) {
                Intrinsics.checkNotNull(mapLIZIZ, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                LJI(feedParam, (HashMap) mapLIZIZ, null, false);
            }
            return mapLIZIZ;
        }

        public static Map LIZIZ(String str) {
            HashMap map = new HashMap();
            if (str != null && str.length() > 0) {
                AhaUtil.Companion.getClass();
                JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str);
                if (jSONObjectString2JSONObject != null) {
                    LJIL("is_ad", map, jSONObjectString2JSONObject);
                    LJIL("ad_id", map, jSONObjectString2JSONObject);
                    LJIL("is_soft_ad", map, jSONObjectString2JSONObject);
                    LJIL("is_double_stock", map, jSONObjectString2JSONObject);
                    LJIL("from_hot_group_id", map, jSONObjectString2JSONObject);
                    LJIL("play_video_type", map, jSONObjectString2JSONObject);
                }
            }
            return map;
        }

        public static Map LJIIJJI(String str) {
            HashMap map = new HashMap();
            if (str != null && str.length() > 0) {
                AhaUtil.Companion.getClass();
                JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str);
                if (jSONObjectString2JSONObject != null) {
                    LJIL("feed_group_id", map, jSONObjectString2JSONObject);
                    LJIL("play_video_type", map, jSONObjectString2JSONObject);
                }
            }
            return map;
        }

        public static String LJIJ(Aweme aweme) {
            if (aweme == null) {
                return "";
            }
            if (C1693080u3D.LJIIZILJ(aweme)) {
                return SpuType.SERIES.getValue();
            }
            if (C1693080u3D.LJIILLIIL(aweme)) {
                return SpuType.MIX.getValue();
            }
            if (C1693080u3D.LJIIJJI(aweme)) {
                return SpuType.LVIDEO.getValue();
            }
            if (aweme.chargeInfo == null) {
                return "";
            }
            return SpuType.AWEME.getValue();
        }

        public static CampaignAdExtra LJIIL(String str) throws NumberFormatException {
            int i;
            long j;
            String string;
            CampaignAdExtra campaignAdExtra = new CampaignAdExtra();
            int i2 = 0;
            if (str != null) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.tra9.fee31", "buadlext4mod", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str.length() > 0) {
                    AhaUtil.Companion.getClass();
                    JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str);
                    if (jSONObjectString2JSONObject != null) {
                        try {
                            i = JSONObjectProtectorUtils.getInt(jSONObjectString2JSONObject, "is_ad");
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pay.tra9.fee31", "buadlext4mod", "org/json/JSONException", ProfileManager.VERSION);
                            i = 0;
                        }
                        campaignAdExtra.isAd = i;
                        try {
                            String string2 = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "ad_id");
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            j = Long.parseLong(string2);
                        } catch (JSONException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pay.tra9.fee31", "buadlext4mod", "org/json/JSONException", ProfileManager.VERSION);
                            j = 0;
                        }
                        campaignAdExtra.adId = j;
                        try {
                            string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "from_hot_group_id");
                        } catch (JSONException e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pay.tra9.fee31", "buadlext4mod", "org/json/JSONException", ProfileManager.VERSION);
                            string = "";
                        }
                        campaignAdExtra.fromHotGroupId = string;
                        try {
                            i2 = JSONObjectProtectorUtils.getInt(jSONObjectString2JSONObject, "is_soft_ad");
                        } catch (JSONException e5) {
                            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pay.tra9.fee31", "buadlext4mod", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        campaignAdExtra.isSoftAd = i2;
                        return campaignAdExtra;
                    }
                    return campaignAdExtra;
                }
                return null;
            }
            return null;
        }

        public static String LJIIZILJ(Aweme aweme) {
            MixChargeStruct mixChargeStruct;
            SeriesStructV2 seriesStructV2;
            if (aweme != null) {
                if (C1693080u3D.LJIIZILJ(aweme)) {
                    ArrayList arrayList = new ArrayList();
                    if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && C1694940u6D.LJIIJ(seriesStructV2)) {
                        arrayList.add(CeContentSaleType.SERIES_VIP.getValue());
                    }
                    SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                    if (seriesStructV22 != null && C1694940u6D.LJFF(seriesStructV22)) {
                        arrayList.add(CeContentSaleType.IAA.getValue());
                    } else {
                        SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                        if (seriesStructV23 != null && C1694940u6D.LJIIIIZZ(seriesStructV23)) {
                            arrayList.add(CeContentSaleType.IAP.getValue());
                        } else {
                            SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                            if (seriesStructV24 != null && C1694940u6D.LJIIIZ(seriesStructV24)) {
                                arrayList.add(CeContentSaleType.PLAY_AHEAD.getValue());
                            } else {
                                arrayList.add(CeContentSaleType.FREE.getValue());
                            }
                        }
                    }
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                if (C1693080u3D.LJIILLIIL(aweme)) {
                    ArrayList arrayList2 = new ArrayList();
                    MixStruct mixInfo = aweme.getMixInfo();
                    if (mixInfo != null && mixInfo.isIaa == 1) {
                        arrayList2.add(CeContentSaleType.IAA.getValue());
                    } else {
                        MixStruct mixInfo2 = aweme.getMixInfo();
                        if (mixInfo2 != null && (mixChargeStruct = mixInfo2.chargeInfo) != null && mixChargeStruct.chargeType != 0) {
                            arrayList2.add(CeContentSaleType.IAP.getValue());
                        } else {
                            arrayList2.add(CeContentSaleType.FREE.getValue());
                        }
                    }
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                if (C1693080u3D.LJIIJJI(aweme)) {
                    ArrayList arrayList3 = new ArrayList();
                    if (C1693080u3D.LJIIJ(aweme)) {
                        arrayList3.add(CeContentSaleType.IAA.getValue());
                    } else if (C1693080u3D.LIZLLL(aweme)) {
                        arrayList3.add(CeContentSaleType.IAP.getValue());
                    } else {
                        arrayList3.add(CeContentSaleType.FREE.getValue());
                    }
                    return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                return "null";
            }
            return "null";
        }

        public static Map LIZJ(FeedParam feedParam, String str) {
            if (feedParam == null) {
                return new LinkedHashMap();
            }
            return LIZLLL(feedParam.getLogExtra().get("anchor_log_extra"), str, feedParam.getSeriesId());
        }

        public static String LJIILLIIL(Aweme aweme, boolean z) {
            String aid;
            if (aweme == null) {
                return "";
            }
            if (C1693080u3D.LJIIZILJ(aweme)) {
                String seriesId = aweme.getSeriesId();
                Intrinsics.checkNotNull(seriesId);
                return seriesId;
            }
            if (C1693080u3D.LJIILLIIL(aweme)) {
                String mixId = aweme.getMixId();
                Intrinsics.checkNotNull(mixId);
                return mixId;
            }
            if (C1693080u3D.LJIIJJI(aweme)) {
                return C1695730u7U.LJIIZILJ(aweme);
            }
            if ((z && aweme.chargeInfo == null) || (aid = aweme.getAid()) == null) {
                return "";
            }
            return aid;
        }

        public static void LJJIFFI(JSONObject jSONObject, Aweme aweme) {
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            for (Map.Entry entry : LJIILL(aweme, null).entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!jSONObject.has(str)) {
                    jSONObject.put(str, value);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0017, B:10:0x001f, B:12:0x0025, B:14:0x002b, B:20:0x0040, B:15:0x002f, B:17:0x0033, B:19:0x003d), top: B:25:0x0009 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.util.HashMap r5) {
            /*
                java.lang.String r0 = "targetMap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r3 = "recommend_type"
                if (r4 == 0) goto L2f
                org.json.JSONObject r1 = r4.getExtraInfoJson()     // Catch: java.lang.Throwable -> L44
                if (r1 == 0) goto L2f
                java.lang.String r0 = "ug_wy_assist_info"
                java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L44
                if (r1 == 0) goto L2f
                com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils$Utils r0 = com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils.Utils.INSTANCE     // Catch: java.lang.Throwable -> L44
                org.json.JSONObject r0 = r0.toJSONObjectOrNull(r1)     // Catch: java.lang.Throwable -> L44
                if (r0 == 0) goto L2f
                java.lang.String r2 = r0.optString(r3)     // Catch: java.lang.Throwable -> L44
                if (r2 == 0) goto L2f
                int r0 = r2.length()     // Catch: java.lang.Throwable -> L44
                if (r0 <= 0) goto L2f
                r5.put(r3, r2)     // Catch: java.lang.Throwable -> L44
                goto L40
            L2f:
                com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil$Companion r2 = com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.LIZ     // Catch: java.lang.Throwable -> L44
                if (r4 == 0) goto L40
                java.lang.String r1 = X.C2378609Dp.LIZLLL(r4)     // Catch: java.lang.Throwable -> L44
                int r0 = r1.length()     // Catch: java.lang.Throwable -> L44
                if (r0 <= 0) goto L40
                r5.put(r3, r1)     // Catch: java.lang.Throwable -> L44
            L40:
                kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L44
                return
            L44:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.pay.tra9.fee31"
                java.lang.String r2 = "alvirec12ty"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.HashMap):void");
        }

        public static void LJIIIZ(Aweme aweme, HashMap params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (aweme != null && aweme.isSeriesAweme()) {
                PlayletCenterSourceHolder.INSTANCE.getClass();
                HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
                if (mapLIZIZ != null) {
                    for (Map.Entry entry : mapLIZIZ.entrySet()) {
                        if (TextUtils.equals((CharSequence) entry.getKey(), "first_page") && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                            params.put("enter_method", entry.getValue());
                        }
                    }
                }
            }
        }

        public static String LJIILIIL(FeedParam feedParam, String str) {
            Set<Map.Entry<String, String>> setEntrySet;
            HashMap<String, String> map;
            Set<Map.Entry<String, String>> setEntrySet2;
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            String strJoinToString$default = null;
            if (Intrinsics.areEqual(feedParam.playletId, str) && (map = feedParam.customCurrentParams) != null && (!map.isEmpty())) {
                HashMap<String, String> map2 = feedParam.customCurrentParams;
                if (map2 != null && (setEntrySet2 = map2.entrySet()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet2, "&", null, null, 0, null, (FeedPaymentTrackUtil$Companion$buildCustomUrlQuery$1) new Function1<Map.Entry<String, String>, CharSequence>() { // from class: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil$Companion$buildCustomUrlQuery$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, String> entry) {
                            Map.Entry<String, String> it = entry;
                            Intrinsics.checkNotNullParameter(it, "it");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(it.getKey());
                            sb.append('=');
                            sb.append(it.getValue());
                            return StringBuilderCache.release(sb);
                        }
                    }, 30, null);
                }
                return String.valueOf(strJoinToString$default);
            }
            if (feedParam.customAllParams != null && (!r0.isEmpty())) {
                HashMap<String, String> map3 = feedParam.customAllParams;
                if (map3 != null && (setEntrySet = map3.entrySet()) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, "&", null, null, 0, null, (FeedPaymentTrackUtil$Companion$buildCustomUrlQuery$2) new Function1<Map.Entry<String, String>, CharSequence>() { // from class: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil$Companion$buildCustomUrlQuery$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, String> entry) {
                            Map.Entry<String, String> it = entry;
                            Intrinsics.checkNotNullParameter(it, "it");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(it.getKey());
                            sb.append('=');
                            sb.append(it.getValue());
                            return StringBuilderCache.release(sb);
                        }
                    }, 30, null);
                }
                return String.valueOf(strJoinToString$default);
            }
            HashMap<String, String> map4 = feedParam.customCurrentParams;
            if (map4 != null && !map4.isEmpty()) {
                return "";
            }
            HashMap<String, String> map5 = feedParam.customAllParams;
            if (map5 != null && !map5.isEmpty()) {
                return "";
            }
            return "enter_method=null";
        }

        public static String LJIJI(Aweme aweme, String str) {
            String value;
            if (aweme == null) {
                return "";
            }
            if (!C1693080u3D.LJIIZILJ(aweme) && !C1693080u3D.LJIILLIIL(aweme)) {
                if (!C1693080u3D.LJIIJJI(aweme)) {
                    return "";
                }
                if (C1693080u3D.LIZLLL(aweme)) {
                    return CeSaleType.IAP.getValue();
                }
                if (C1693080u3D.LJIIJ(aweme)) {
                    return CeSaleType.IAA.getValue();
                }
                return CeSaleType.FREE.getValue();
            }
            ArrayList arrayList = new ArrayList();
            if (C1693080u3D.LJIILL(aweme)) {
                arrayList.add(CeSaleType.SERIES_VIP.getValue());
            }
            if (C1693090u3E.LJIIL(aweme) && Intrinsics.areEqual(str, "playlet")) {
                value = CeSaleType.IAP2IAA.getValue();
            } else if (C1693080u3D.LIZLLL(aweme)) {
                value = CeSaleType.IAP.getValue();
            } else if (C1693080u3D.LIZJ(aweme)) {
                value = CeSaleType.IAA.getValue();
            } else if (C1693080u3D.LJIILJJIL(aweme)) {
                value = CeSaleType.PLAY_AHEAD.getValue();
            } else {
                value = CeSaleType.FREE.getValue();
            }
            arrayList.add(value);
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0253  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x015f  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01c2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.util.Map LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r16, java.lang.String r17) {
            /*
                Method dump skipped, instructions count: 673
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.util.Map");
        }

        public static void LJIJJ(String str, String str2, Map map) {
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                map.put(str, str2);
            }
        }

        public static void LJIL(String str, HashMap map, JSONObject jSONObject) {
            if (jSONObject.has(str)) {
                map.put(str, jSONObject.get(str).toString());
            }
        }

        public static Map LIZLLL(String str, String str2, String str3) {
            HashMap map = new HashMap();
            if (Intrinsics.areEqual(str2, str3) && str != null && str.length() > 0) {
                AhaUtil.Companion.getClass();
                JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(str);
                if (jSONObjectString2JSONObject != null) {
                    LJIL("from_content_id", map, jSONObjectString2JSONObject);
                    LJIL("from_content_type", map, jSONObjectString2JSONObject);
                    LJIL("from_author_id", map, jSONObjectString2JSONObject);
                }
            }
            return map;
        }

        public static HashMap LJJ(Aweme aweme, FeedParam feedParam, boolean z) {
            HashMap<String, String> map;
            Map<? extends String, ? extends String> mapEmptyMap;
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            if (!Intrinsics.areEqual(feedParam.playletId, LJIILLIIL(aweme, false)) && !Intrinsics.areEqual(feedParam.playletId, feedParam.getSeriesId())) {
                map = feedParam.customAllParams;
            } else if (((Number) FeedPlayletCustomAllParamsSetting.LIZ.getValue()).intValue() == 1) {
                map = feedParam.customCurrentParams;
                if (map == null) {
                    map = new HashMap<>();
                }
                HashMap<String, String> map2 = feedParam.customAllParams;
                if (map2 == null || (mapEmptyMap = MapsKt__MapsKt.toMap(map2)) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                map.putAll(mapEmptyMap);
            } else {
                map = feedParam.customCurrentParams;
            }
            if (z && map != null) {
                map.put("url_query", LJIILIIL(feedParam, LJIILLIIL(aweme, false)));
            }
            return map;
        }

        public static void LJIJJLI(String str, String str2, JSONObject jSONObject, HashMap map) {
            if (jSONObject.has(str)) {
                map.put(str2, jSONObject.get(str).toString());
            }
        }

        public static void LJI(FeedParam feedParam, HashMap targetMap, Aweme aweme, boolean z) {
            Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            Intrinsics.checkNotNullParameter(targetMap, "targetMap");
            if (!Intrinsics.areEqual(feedParam.playletId, LJIILLIIL(aweme, false)) && !Intrinsics.areEqual(feedParam.playletId, feedParam.getSeriesId())) {
                HashMap<String, String> map = feedParam.customAllParams;
                if (map != null) {
                    targetMap.putAll(map);
                }
            } else {
                HashMap<String, String> map2 = feedParam.customCurrentParams;
                if (map2 != null) {
                    targetMap.putAll(map2);
                }
            }
            if (z) {
                targetMap.put("url_query", LJIILIIL(feedParam, LJIILLIIL(aweme, false)));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0240  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00fb A[PHI: r13 r15
          0x00fb: PHI (r13v2 java.lang.String) = (r13v1 java.lang.String), (r13v9 java.lang.String) binds: [B:45:0x00f8, B:31:0x00a4] A[DONT_GENERATE, DONT_INLINE]
          0x00fb: PHI (r15v1 java.lang.Long) = (r15v0 java.lang.Long), (r15v7 java.lang.Long) binds: [B:45:0x00f8, B:31:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0100 A[PHI: r13 r15 r16
          0x0100: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v8 java.lang.String) binds: [B:48:0x00fd, B:34:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          0x0100: PHI (r15v2 java.lang.Long) = (r15v1 java.lang.Long), (r15v6 java.lang.Long) binds: [B:48:0x00fd, B:34:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          0x0100: PHI (r16v1 java.lang.Long) = (r16v0 java.lang.Long), (r16v5 java.lang.Long) binds: [B:48:0x00fd, B:34:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0140  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0160  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x016f  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x018f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01ae  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01da A[LOOP:2: B:86:0x01d4->B:88:0x01da, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0206  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LJIILJJIL(android.content.Context r21, java.lang.String r22, java.lang.String r23, com.ss.android.ugc.aweme.feed.model.Aweme r24, java.lang.Object r25, com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance r26, java.lang.String r27) {
            /*
                Method dump skipped, instructions count: 606
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJIILJJIL(android.content.Context, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object, com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance, java.lang.String):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static org.json.JSONObject LJ(java.lang.Boolean r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.Long r12, java.lang.Long r13, boolean r14, java.lang.String r15, java.lang.String r16) {
            /*
                Method dump skipped, instructions count: 386
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil.Companion.LJ(java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, boolean, java.lang.String, java.lang.String):org.json.JSONObject");
        }
    }
}
