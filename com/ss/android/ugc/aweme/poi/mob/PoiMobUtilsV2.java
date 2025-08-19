package com.ss.android.ugc.aweme.poi.mob;

import X.C1002310c54;
import X.C1006140cBF;
import X.C1488650ojU;
import X.C1489510oks;
import X.C1489930olY;
import X.C168Y;
import X.InterfaceC207680168l;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.poi.LifeAnchorExceptionInfoStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeCommentAnchorSuffix;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.LifeAnchorShowExtra;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiMobUtilsV2 {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "enter_from"), TuplesKt.to("poi_inner_poi_enter_method", "poi_enter_method"), TuplesKt.to("poi_inner_poi_enter_page", "poi_enter_page"), TuplesKt.to("poi_inner_personal_enter_page", "personal_enter_page"), TuplesKt.to("poi_inner_personal_enter_method", "personal_enter_method"));

    @JvmStatic
    public static final JSONObject LJI(Aweme aweme) {
        try {
            return LIZJ(new JSONObject("{}"), aweme);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi4", "glifexj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            if (r4 == 0) goto Ld
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r4.commonAnchor     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto Ld
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto Ld
            java.lang.String r1 = r0.tracerInfo     // Catch: java.lang.Throwable -> L1c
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
            java.lang.String r3 = "c.s.a.u.aw.p.mob.poi4"
            java.lang.String r2 = "gancexmpar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    public static String LJFF(Aweme aweme) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str = commonAnchorBasicInfoStruct.tracerInfo) != null) {
            try {
                return new JSONObject(str).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi4", "glifancty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJIIJ(Aweme aweme) {
        HotListStruct hotListStruct;
        Long sentenceId;
        if (aweme != null && aweme.isHotListAweme() && (hotListStruct = aweme.getHotListStruct()) != null && (sentenceId = hotListStruct.getSentenceId()) != null && sentenceId.longValue() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIJJI(Aweme aweme) {
        Object objValueOf;
        User author;
        User author2;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            objValueOf = Boolean.valueOf(author2.isLive());
        } else {
            objValueOf = 0L;
        }
        if (!Intrinsics.areEqual(objValueOf, (Object) 0L) && aweme != null && (author = aweme.getAuthor()) != null && author.roomId > 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        PoiItemAnchorTag suffix;
        String str;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        if (aweme == null) {
            return false;
        }
        PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
        PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = null;
        if (poiAnchorStructV2 != null && (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
            suffix = poiItemAnchorInfo.getSuffix();
        } else {
            suffix = null;
        }
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
            str = commonAnchorBasicInfoStruct.extra;
        } else {
            str = null;
        }
        try {
            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class);
            if (poiTradeGoodsLifeComment != null) {
                tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
            }
            if (suffix == null && tradeGoodsCommentAnchorSuffix == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi4", "shossuf", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(InterfaceC207680168l event, Aweme aweme) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (LJI(aweme) != null) {
                strValueOf = String.valueOf(LJI(aweme));
            } else {
                strValueOf = "";
            }
            event.put("life_extra_info", strValueOf);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi4", "helifexi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final String LJII(LocationResult locationResult, PoiStruct poiStruct) {
        double dDoubleValue;
        if (locationResult == null || poiStruct == null || poiStruct.poiLatitude == null || poiStruct.poiLongitude == null) {
            return "";
        }
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        C1489510oks c1489510oks = new C1489510oks();
        Double d = poiStruct.poiLatitude;
        double dDoubleValue2 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        c1489510oks.LIZ = dDoubleValue;
        Double d2 = poiStruct.poiLongitude;
        if (d2 != null) {
            dDoubleValue2 = d2.doubleValue();
        }
        c1489510oks.LIZIZ = dDoubleValue2;
        PoiCoordinate.CoordinateType coordinateType = PoiCoordinate.CoordinateType.WGS84;
        c1489510oks.LIZJ = coordinateType;
        PoiCoordinate poiCoordinateLIZ = c1489510oks.LIZ();
        C1489510oks c1489510oks2 = new C1489510oks();
        c1489510oks2.LIZ = locationResult.getLatitude();
        c1489510oks2.LIZIZ = locationResult.getLongitude();
        if (locationResult.isGaode()) {
            coordinateType = PoiCoordinate.CoordinateType.GCJ02;
        }
        c1489510oks2.LIZJ = coordinateType;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(poiCoordinateLIZ.LIZIZ(c1489510oks2.LIZ()))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZJ(org.json.JSONObject r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) throws org.json.JSONException {
        /*
            java.lang.String r0 = "lifeExtraJson"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r5 = "life_poi_video_log_extra"
            java.lang.String r4 = "1"
            java.lang.String r3 = ""
            r7 = 0
            if (r9 == 0) goto Lf
            goto L11
        Lf:
            r6 = r7
            goto L26
        L11:
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r9.commonAnchor     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto Lf
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto Lf
            java.lang.String r1 = r0.tracerInfo     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto Lf
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L80
            r0.<init>(r1)     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = r0.optString(r5, r3)     // Catch: org.json.JSONException -> L80
        L26:
            boolean r0 = LJIIJJI(r9)     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L43
            java.lang.String r2 = "livehead_room_id"
            if (r9 == 0) goto L53
            com.ss.android.ugc.aweme.profile.model.User r0 = r9.getAuthor()     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L53
            long r0 = r0.roomId     // Catch: org.json.JSONException -> L80
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: org.json.JSONException -> L80
        L3c:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> L80
            r8.put(r2, r0)     // Catch: org.json.JSONException -> L80
        L43:
            com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils$Utils r0 = com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils.Utils.INSTANCE     // Catch: org.json.JSONException -> L80
            boolean r0 = r0.isNotNullOrEmpty(r6)     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L4e
            r8.put(r5, r6)     // Catch: org.json.JSONException -> L80
        L4e:
            boolean r0 = LJIIJ(r9)     // Catch: org.json.JSONException -> L80
            goto L55
        L53:
            r0 = r7
            goto L3c
        L55:
            java.lang.String r2 = "ac_sentence_id"
            java.lang.String r1 = "is_related_to_hot"
            if (r0 == 0) goto L77
            r8.put(r1, r4)     // Catch: org.json.JSONException -> L80
            if (r9 == 0) goto L73
            com.ss.android.ugc.aweme.profile.model.HotListStruct r0 = r9.getHotListStruct()     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L73
            java.lang.Long r0 = r0.getSentenceId()     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.toString()     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto L73
            r3 = r0
        L73:
            r8.put(r2, r3)     // Catch: org.json.JSONException -> L80
            return r8
        L77:
            java.lang.String r0 = "0"
            r8.put(r1, r0)     // Catch: org.json.JSONException -> L80
            r8.put(r2, r3)     // Catch: org.json.JSONException -> L80
            return r8
        L80:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.s.a.u.aw.p.mob.poi4"
            java.lang.String r0 = "fil1lifexp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2.LIZJ(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(9:20|(0)(1:19)|45|23|(1:25)|28|(1:37)(1:32)|33|(2:35|36)(1:(2:43|44)(2:41|42)))(1:12)|13|(0)|45|23|(0)|28|(2:30|37)(0)|33|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.p.mob.poi4", "heneeexp2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032 A[PHI: r5
      0x0032: PHI (r5v1 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>) = 
      (r5v0 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
     binds: [B:21:0x0036, B:14:0x0028, B:16:0x002c, B:18:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[Catch: Exception -> 0x0048, TRY_LEAVE, TryCatch #0 {Exception -> 0x0048, blocks: (B:23:0x0039, B:25:0x0043), top: B:45:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIZ(X.InterfaceC207680168l r15, com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r6 = 0
            r1 = r16
            if (r1 == 0) goto L35
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r1.getPoiAnchorStructV2()
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r0 = r0.getPoiItemAnchorInfo()
            if (r0 == 0) goto L35
            java.util.List r5 = r0.getMinorTags()
        L26:
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r1.commonAnchor
            if (r0 == 0) goto L32
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.extra
            if (r1 != 0) goto L39
        L32:
            java.lang.String r1 = ""
            goto L39
        L35:
            r5 = r6
            if (r1 == 0) goto L32
            goto L26
        L39:
            java.lang.Class<com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment> r0 = com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L48
            com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment r0 = (com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment) r0     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L55
            java.util.List r6 = r0.getMinorTags()     // Catch: java.lang.Exception -> L48
            goto L55
        L48:
            r3 = move-exception
            java.lang.String r2 = "heneeexp2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "c.s.a.u.aw.p.mob.poi4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L55:
            r9 = 0
            if (r5 == 0) goto L80
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L80
            r0 = 0
        L5f:
            java.lang.String r1 = "text_type_detail"
            java.lang.String r2 = "need_expand"
            if (r0 != 0) goto L82
            r15.put(r2, r4)
            java.lang.String r6 = ","
            r7 = 0
            r0 = 172(0xac, float:2.41E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r11 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r11 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r11
            r12 = 30
            r8 = r7
            r10 = r7
            r13 = r7
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r15.put(r1, r0)
            return
        L80:
            r0 = 1
            goto L5f
        L82:
            if (r6 == 0) goto La6
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto La6
            r15.put(r2, r4)
            java.lang.String r7 = ","
            r8 = 0
            r10 = 0
            r0 = 173(0xad, float:2.42E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r12 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r12 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r12
            r13 = 30
            r9 = r8
            r11 = r8
            r14 = r8
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.put(r1, r0)
            return
        La6:
            java.lang.String r0 = "0"
            r15.put(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2.LJIIIZ(X.168l, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @JvmStatic
    public static final void LIZ(Aweme aweme, PoiBundle poiBundle) {
        String str;
        String creativeIdStr;
        String logExtra;
        String bizId;
        JSONObject jSONObject;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiAnchorInfoExtra poiAnchorInfoExtra2;
        String string;
        String string2;
        Pair[] pairArr = new Pair[5];
        if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("ad_entrance", str);
        pairArr[1] = TuplesKt.to("entrance_enter_method", "video_anchor");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String str2 = "";
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        pairArr[2] = TuplesKt.to("creative_id", creativeIdStr);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
            logExtra = "";
        }
        pairArr[3] = TuplesKt.to("log_extra", logExtra);
        pairArr[4] = TuplesKt.to("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        poiBundle.adParams = mapHashMapOf;
        if (mapHashMapOf == null) {
            poiBundle.adParams = new HashMap<>();
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            HashMap<String, String> adParams = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams, "adParams");
            Long groupId = awemeRawAdLIZIZ3.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            adParams.put("group_id", string);
            HashMap<String, String> adParams2 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams2, "adParams");
            Long adId = awemeRawAdLIZIZ3.getAdId();
            if (adId == null || (string2 = adId.toString()) == null) {
                string2 = "";
            }
            adParams2.put("ad_id", string2);
            HashMap<String, String> adParams3 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams3, "adParams");
            adParams3.put("system_origin", String.valueOf(awemeRawAdLIZIZ3.getSystemOrigin()));
        }
        ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
        PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
        String str3 = null;
        if (poiAnchorStructV2 != null && (poiExtJsonStruct2 = poiAnchorStructV2.poiJsonStruct) != null && (poiAnchorInfoExtra2 = poiExtJsonStruct2.getPoiAnchorInfoExtra()) != null) {
            bizId = poiAnchorInfoExtra2.getBizId();
        } else {
            bizId = null;
        }
        if (utils.isNotNullOrEmpty(bizId)) {
            PoiStruct poiAnchorStructV22 = aweme.getPoiAnchorStructV2();
            if (poiAnchorStructV22 != null && (poiExtJsonStruct = poiAnchorStructV22.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null) {
                HashMap<String, String> adParams4 = poiBundle.adParams;
                Intrinsics.checkNotNullExpressionValue(adParams4, "adParams");
                adParams4.put("groupon_id", poiAnchorInfoExtra.getBizId());
                HashMap<String, String> adParams5 = poiBundle.adParams;
                Intrinsics.checkNotNullExpressionValue(adParams5, "adParams");
                adParams5.put("poi_id", poiAnchorInfoExtra.getPoiId());
            }
        } else {
            HashMap<String, String> adParams6 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams6, "adParams");
            adParams6.put("groupon_id", poiBundle.grouponProductId);
            HashMap<String, String> adParams7 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams7, "adParams");
            adParams7.put("poi_id", poiBundle.poiId);
            HashMap<String, String> adParams8 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams8, "adParams");
            adParams8.put("author_id", poiBundle.authorId);
        }
        try {
            jSONObject = new JSONObject("{}");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi4", "res5scadp", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("poi_id", poiBundle.poiId);
        jSONObject2.putOpt("groupon_id", poiBundle.grouponProductId);
        String str4 = poiBundle.authorId;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject2.putOpt("author_id", str4);
        String str5 = poiBundle.awemeid;
        if (str5 != null) {
            str2 = str5;
        }
        jSONObject2.putOpt("group_id", str2);
        HashMap<String, String> map = poiBundle.adParams;
        if (map != null) {
            str3 = map.get("ad_id");
        }
        jSONObject2.putOpt("ad_id", str3);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            ILiveSplitEnterRoomUtils.Utils utils2 = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
            if (utils2.isNotNullOrEmpty(next) && utils2.isNotNullOrEmpty(strOptString)) {
                jSONObject2.put(next, strOptString);
            }
        }
        poiBundle.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, java.util.Map r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.util.Map):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1489930olY r14, X.InterfaceC207680168l r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2.LIZIZ(X.0olY, X.168l, boolean):void");
    }

    @JvmStatic
    public static final void LJIIL(String str, int i, Aweme aweme, String str2) {
        String aid;
        LifeAnchorShowExtra lifeAnchorShowExtra;
        LifeAnchorExceptionInfoStruct lifeAnchorExceptionInfoStructLIZ;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean zEquals;
        int i2;
        String str7;
        List<PoiAnchorContentStruct> minorTags;
        String str8;
        boolean z;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        String cityCode;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorTextInfo anchorTextInfo;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct5;
        if (aweme == null) {
            return;
        }
        String strLJFF = LJFF(aweme);
        if ((strLJFF != null && strLJFF.length() == 0) || C1488650ojU.LIZ(aweme.getAid()) != null) {
            return;
        }
        LifeAnchorExceptionInfoStruct lifeAnchorExceptionInfoStruct = new LifeAnchorExceptionInfoStruct(str, i, aweme, str2);
        HashMap<String, LifeAnchorExceptionInfoStruct> map = C1488650ojU.LIZIZ;
        Aweme awemeLIZ = lifeAnchorExceptionInfoStruct.LIZ();
        List<PoiAnchorContentStruct> minorTags2 = null;
        if (awemeLIZ != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        map.put(aid, lifeAnchorExceptionInfoStruct);
        HashMap<String, Boolean> map2 = C1488650ojU.LIZ;
        if (map2.containsKey(aweme.getAid()) && Intrinsics.areEqual(map2.get(aweme.getAid()), Boolean.FALSE)) {
            String strLJFF2 = LJFF(aweme);
            if (((strLJFF2 != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strLJFF2)) || ((lifeAnchorShowExtra = aweme.lifeAnchorShowExtra) != null && lifeAnchorShowExtra.shouldShow)) && (lifeAnchorExceptionInfoStructLIZ = C1488650ojU.LIZ(aweme.getAid())) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, lifeAnchorExceptionInfoStructLIZ.LIZJ());
                eventMapBuilderNewBuilder.appendParam("code", lifeAnchorExceptionInfoStructLIZ.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("stack_info", lifeAnchorExceptionInfoStructLIZ.LIZLLL());
                CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct5 = commonAnchorStruct.basicInfo) != null) {
                    str3 = commonAnchorBasicInfoStruct5.id;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
                eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("is_ad", Boolean.valueOf(aweme.isAd()));
                CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct4 = commonAnchorStruct2.basicInfo) != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct4.title) != null) {
                    str4 = anchorTextInfo2.content;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("title_tag", str4);
                CommonAnchorStruct commonAnchorStruct3 = aweme.commonAnchor;
                if (commonAnchorStruct3 != null && (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct3.desc) != null) {
                    str5 = anchorTextInfo.content;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str5);
                CommonAnchorStruct commonAnchorStruct4 = aweme.commonAnchor;
                if (commonAnchorStruct4 != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct4.basicInfo) != null) {
                    str6 = commonAnchorBasicInfoStruct2.extra;
                } else {
                    str6 = null;
                }
                eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str6);
                eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
                eventMapBuilderNewBuilder.appendParam("enter_from", lifeAnchorExceptionInfoStructLIZ.LIZJ());
                eventMapBuilderNewBuilder.appendParam("anchor_type", "poi");
                PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
                if (poiAnchorStructV2 != null && (cityCode = poiAnchorStructV2.getCityCode()) != null) {
                    zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
                } else {
                    zEquals = false;
                }
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", Boolean.valueOf(zEquals));
                LifeAnchorShowExtra lifeAnchorShowExtra2 = aweme.lifeAnchorShowExtra;
                if (lifeAnchorShowExtra2 != null && lifeAnchorShowExtra2.hasAnchorInfo) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_anchor_deliver", i2);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                if (!LJIILIIL(aweme)) {
                    str7 = "0";
                } else {
                    str7 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("need_suffix", str7);
                eventMapBuilderNewBuilder.appendParam("fail_reason", lifeAnchorExceptionInfoStructLIZ.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("is_new_anchor_frame", ProfileManager.VERSION);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                PoiStruct poiAnchorStructV22 = aweme.getPoiAnchorStructV2();
                if (poiAnchorStructV22 != null && (poiExtJsonStruct = poiAnchorStructV22.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                    minorTags = poiItemAnchorInfo.getMinorTags();
                } else {
                    minorTags = null;
                }
                CommonAnchorStruct commonAnchorStruct5 = aweme.commonAnchor;
                if (commonAnchorStruct5 == null || (commonAnchorBasicInfoStruct = commonAnchorStruct5.basicInfo) == null || (str8 = commonAnchorBasicInfoStruct.extra) == null) {
                    str8 = "";
                }
                try {
                    PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str8, PoiTradeGoodsLifeComment.class);
                    if (poiTradeGoodsLifeComment != null) {
                        minorTags2 = poiTradeGoodsLifeComment.getMinorTags();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi4", "shosexp2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (minorTags != null && !minorTags.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    eventMapBuilderNewBuilder.appendParam("need_expand", ProfileManager.VERSION);
                    eventMapBuilderNewBuilder.appendParam("text_type_detail", CollectionsKt___CollectionsKt.joinToString$default(minorTags, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(174), 30, null));
                } else if (minorTags2 != null && !minorTags2.isEmpty()) {
                    eventMapBuilderNewBuilder.appendParam("need_expand", ProfileManager.VERSION);
                    eventMapBuilderNewBuilder.appendParam("text_type_detail", CollectionsKt___CollectionsKt.joinToString$default(minorTags2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(175), 30, null));
                } else {
                    eventMapBuilderNewBuilder.appendParam("need_expand", "0");
                }
                LIZIZ(new C1489930olY(aweme), new C168Y("", eventMapBuilderNewBuilder), true);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("life_anchor_show_exception", mapBuilder);
                Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                C1002310c54.LIZJ("life_anchor_fail_show", mapBuilder2);
                C1488650ojU.LIZ.put(aweme.getAid(), Boolean.TRUE);
            }
        }
    }
}
