package com.ss.android.ugc.aweme.poi.mob;

import X.C0BEH;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1488650ojU;
import X.C1489510oks;
import X.C1489940olZ;
import X.C160M;
import X.C168Y;
import X.C1IUN;
import X.C20745915zy;
import X.C207613165w;
import X.C488301oU;
import X.InterfaceC207680168l;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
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
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.LifeAnchorShowExtra;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiMobUtils {
    public static final PoiMobUtils LIZ = new PoiMobUtils();
    public static final Map<String, String> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "enter_from"), TuplesKt.to("poi_inner_poi_enter_method", "poi_enter_method"), TuplesKt.to("poi_inner_poi_enter_page", "poi_enter_page"), TuplesKt.to("poi_inner_personal_enter_page", "personal_enter_page"), TuplesKt.to("poi_inner_personal_enter_method", "personal_enter_method"));
    public static final String[] LIZJ = {"detail_enter_page", "detail_enter_method", "poi_enter_page", "poi_enter_method", "showcase_enter_page", "showcase_enter_method", "personal_enter_page", "personal_enter_method", "room_id", "enter_method", "action_type", "enter_from_merge"};

    @JvmStatic
    public static final JSONObject LJIILL(Aweme aweme) {
        try {
            return LJIIIIZZ(new JSONObject("{}"), aweme);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "glifexj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final HashMap<String, String> LJIIZILJ(String str) {
        if (str == null) {
            return new HashMap<>();
        }
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_share_ext", str));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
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
            java.lang.String r3 = "c.s.a.u.aw.p.mob.poi17"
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    @JvmStatic
    public static final Map<String, String> LJIIJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = sharePackage.getExtras().getString("business_log_params");
        if (string == null) {
            return linkedHashMap;
        }
        try {
            linkedHashMap.putAll(LIZ(string));
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi17", "getCouponShareParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    public static String LJIILJJIL(Aweme aweme) {
        AnchorInfo anchorInfo;
        String logExtra;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            try {
                return new JSONObject(logExtra).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi17", "glifancty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJIL(Aweme aweme) {
        HotListStruct hotListStruct;
        Long sentenceId;
        if (aweme != null && aweme.isHotListAweme() && (hotListStruct = aweme.getHotListStruct()) != null && (sentenceId = hotListStruct.getSentenceId()) != null && sentenceId.longValue() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJJ(Aweme aweme) {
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

    public static JSONObject LJJIIZ(String str) {
        Object objCreateFailure;
        try {
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi17", "safpa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new JSONObject();
        }
        return (JSONObject) objCreateFailure;
    }

    @JvmStatic
    public static final Map<String, String> LIZ(String str) {
        String json;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            return linkedHashMap;
        }
        Gson gson = GsonProvider.CC.get().getGson();
        try {
            Object objFromJson = gson.fromJson(str, new TypeToken<Map<String, Object>>() { // from class: X.01oS
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry<String, Object> entry : C488301oU.LIZLLL(objFromJson).entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    json = (String) value;
                } else {
                    json = gson.toJson(value);
                }
                linkedHashMap.put(entry.getKey(), json);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi17", "jsontstrma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    @JvmStatic
    public static final void LJJIIJ(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_id", params.LJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_from", params.LIZLLL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("coupon_id", params.LJIIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("coupon_type", params.LJIILIIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_method", params.LJIIJJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("source_type", params.LJIIZILJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_page", params.LJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("anchor_id", params.LJJIJL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("room_id", params.LJJIJLIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_type", params.LJJIL, eventMapBuilderNewBuilder);
        Map<String, String> map = params.LJJJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C0BEH.LIZ(entry.getKey(), entry.getValue(), eventMapBuilderNewBuilder);
            }
        }
        C207613165w.LIZJ(params, "show_coupon", eventMapBuilderNewBuilder);
    }

    @JvmStatic
    public static final boolean LJJIJ(Aweme aweme) {
        PoiItemAnchorTag suffix;
        String extra;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        if (aweme == null) {
            return false;
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix = null;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
            suffix = poiItemAnchorInfo.getSuffix();
        } else {
            suffix = null;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            extra = anchorInfo.getExtra();
        } else {
            extra = null;
        }
        try {
            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class);
            if (poiTradeGoodsLifeComment != null) {
                tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorSuffix();
            }
            if (suffix == null && tradeGoodsCommentAnchorSuffix == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "shossuf", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @JvmStatic
    public static final void LJJIFFI(C20745915zy params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_id", params.LJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_poi_id", params.LJJIII, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_from", params.LIZLLL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_enter_from", params.LJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_type", params.LJII, eventMapBuilderNewBuilder);
        C0BEH.LIZ("group_id", params.LJIIIIZZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("author_id", params.LJIILJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_page", params.LJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_method", params.LJIIJJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_page", params.LJJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("anchor_id", params.LJJIJL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("room_id", params.LJJIJLIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_type", params.LJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_poi_backend_type", params.LJJIIZI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_backend_type", params.LJJIIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("is_recommend_card", params.LJJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("is_important_poi", params.LJJIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("life_extra_info", params.LJJIIJZLJL, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("order", params.LJJII);
        PoiMobUtils poiMobUtils = LIZ;
        String str2 = params.LJJI;
        String str3 = params.LJJIJ;
        poiMobUtils.getClass();
        C0BEH.LIZ("poi_device_samecity", LJIILIIL(str2, str3), eventMapBuilderNewBuilder);
        String str4 = params.LJJIJIIJI;
        if (str4 != null && str4.length() != 0) {
            Intrinsics.checkNotNull(str4);
            if (C160M.LIZJ(params.LJJIJIIJI)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C0BEH.LIZ("page_poi_device_samecity", str, eventMapBuilderNewBuilder);
        }
        C0BEH.LIZ("tag_id", params.LIZJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_id", params.LIZIZ, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("cid", params.LJJJLIIL);
        eventMapBuilderNewBuilder.appendParam("log_extra", params.LJJJLL);
        eventMapBuilderNewBuilder.appendParam("is_other_channel", params.LJJJLZIJ);
        C207613165w.LIZJ(params, "cancel_favourite_poi", eventMapBuilderNewBuilder);
    }

    @JvmStatic
    public static final void LJJII(C20745915zy params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_id", params.LJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_from", params.LIZLLL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("coupon_id", params.LJIIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("coupon_type", params.LJIILIIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_method", params.LJIIJJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("source_type", params.LJIIZILJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_page", params.LJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("anchor_id", params.LJJIJL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("room_id", params.LJJIJLIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_type", params.LJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("author_id", params.LJIILJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_page", params.LJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("from_group_id", params.LJIIIIZZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("group_id", params.LJIIIIZZ, eventMapBuilderNewBuilder);
        Map<String, String> map = params.LJJJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C0BEH.LIZ(entry.getKey(), entry.getValue(), eventMapBuilderNewBuilder);
            }
        }
        C207613165w.LIZJ(params, "click_coupon", eventMapBuilderNewBuilder);
    }

    @JvmStatic
    public static final void LJJIII(C20745915zy params) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_id", params.LJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_poi_id", params.LJJIII, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_from", params.LIZLLL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_enter_from", params.LJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_type", params.LJII, eventMapBuilderNewBuilder);
        C0BEH.LIZ("group_id", params.LJIIIIZZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("author_id", params.LJIILJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("previous_page", params.LJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("enter_method", params.LJIIJJI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("anchor_id", params.LJJIJL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_location_typeone", params.LJJIJIIJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_location_typetwo", params.LJJIJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("room_id", params.LJJIJLIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_type", params.LJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_id", params.LIZIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_poi_backend_type", params.LJJIIZI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_backend_type", params.LJJIIZ, eventMapBuilderNewBuilder);
        PoiMobUtils poiMobUtils = LIZ;
        String str = params.LJJI;
        String str2 = params.LJJIJ;
        poiMobUtils.getClass();
        C0BEH.LIZ("poi_device_samecity", LJIILIIL(str, str2), eventMapBuilderNewBuilder);
        C0BEH.LIZ("page_poi_device_samecity", LJIILIIL(params.LJJIFFI, params.LJJIJIIJI), eventMapBuilderNewBuilder);
        C0BEH.LIZ("is_intention_page", params.LIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("video_like", String.valueOf(params.LJIIIZ), eventMapBuilderNewBuilder);
        Map<String, String> map = params.LJJJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                C0BEH.LIZ(entry.getKey(), entry.getValue(), eventMapBuilderNewBuilder);
            }
        }
        C0BEH.LIZ("tag_id", params.LIZJ, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("has_travel_tips", 0);
        C0BEH.LIZ("from_group_id", params.LJIIIIZZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("is_important_poi", params.LJJIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_id", params.LIZIZ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_page", params.LJJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_enter_method", params.LJFF, eventMapBuilderNewBuilder);
        C0BEH.LIZ("is_recommend_card", params.LJJIIJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("life_extra_info", params.LJJIIJZLJL, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("order", params.LJJII);
        LIZ.getClass();
        Aweme awemeLJI = AwemeService.LJIJI().LJI(params.LJIIIIZZ);
        if (awemeLJI != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJI)) != null) {
            if (awemeRawAdLIZIZ.getCreativeId() != null) {
                eventMapBuilderNewBuilder.appendParam("value", awemeRawAdLIZIZ.getCreativeId());
            }
            if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getLogExtra())) {
                String logExtra = awemeRawAdLIZIZ.getLogExtra();
                Intrinsics.checkNotNull(logExtra);
                JSONObject jSONObject = new JSONObject(logExtra);
                String strOptString = jSONObject.optString("req_id");
                ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                if (utils.isNotNullOrEmpty(strOptString)) {
                    eventMapBuilderNewBuilder.appendParam("req_id", strOptString);
                }
                String strOptString2 = jSONObject.optString("rit");
                if (utils.isNotNullOrEmpty(strOptString2)) {
                    eventMapBuilderNewBuilder.appendParam("rit", strOptString2);
                }
            }
        }
        eventMapBuilderNewBuilder.appendParam("has_kol_comment", 0);
        eventMapBuilderNewBuilder.appendParam("enter_source", params.LJJJJIZL);
        C0BEH.LIZ("poi_device_distance_m", params.LJJJIL, eventMapBuilderNewBuilder);
        C0BEH.LIZ("poi_device_distance_type", params.LJJJJ, eventMapBuilderNewBuilder);
        C0BEH.LIZ("sort_id", params.LJJJJZI, eventMapBuilderNewBuilder);
        C0BEH.LIZ("coi_req_id", null, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("cid", params.LJJJLIIL);
        eventMapBuilderNewBuilder.appendParam("log_extra", params.LJJJLL);
        eventMapBuilderNewBuilder.appendParam("is_other_channel", params.LJJJLZIJ);
        String str3 = params.LJJJJZ;
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("life_card_channel_req_id", str3);
        C207613165w.LIZJ(params, "favourite_poi", eventMapBuilderNewBuilder);
    }

    @JvmStatic
    public static final void LJJIJIIJI(Aweme aweme) {
        LifeAnchorShowExtra lifeAnchorShowExtra;
        LifeAnchorExceptionInfoStruct lifeAnchorExceptionInfoStructLIZ;
        String id;
        String titleTag;
        String title;
        String extra;
        boolean zEquals;
        int i;
        String str;
        List<PoiAnchorContentStruct> minorTags;
        String extra2;
        boolean z;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        String cityCode;
        if (aweme == null) {
            return;
        }
        LIZ.getClass();
        String strLJIILJJIL = LJIILJJIL(aweme);
        if (((strLJIILJJIL != null && ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(strLJIILJJIL)) || ((lifeAnchorShowExtra = aweme.lifeAnchorShowExtra) != null && lifeAnchorShowExtra.shouldShow)) && (lifeAnchorExceptionInfoStructLIZ = C1488650ojU.LIZ(aweme.getAid())) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, lifeAnchorExceptionInfoStructLIZ.LIZJ());
            eventMapBuilderNewBuilder.appendParam("code", lifeAnchorExceptionInfoStructLIZ.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("stack_info", lifeAnchorExceptionInfoStructLIZ.LIZLLL());
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            List<PoiAnchorContentStruct> minorTags2 = null;
            if (anchorInfo != null) {
                id = anchorInfo.getId();
            } else {
                id = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", id);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("is_ad", Boolean.valueOf(aweme.isAd()));
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                titleTag = anchorInfo2.getTitleTag();
            } else {
                titleTag = null;
            }
            eventMapBuilderNewBuilder.appendParam("title_tag", titleTag);
            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
            if (anchorInfo3 != null) {
                title = anchorInfo3.getTitle();
            } else {
                title = null;
            }
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, title);
            AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
            if (anchorInfo4 != null) {
                extra = anchorInfo4.getExtra();
            } else {
                extra = null;
            }
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, extra);
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("enter_from", lifeAnchorExceptionInfoStructLIZ.LIZJ());
            eventMapBuilderNewBuilder.appendParam("anchor_type", "poi");
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null && (cityCode = poiStruct.getCityCode()) != null) {
                zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
            } else {
                zEquals = false;
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", Boolean.valueOf(zEquals));
            LifeAnchorShowExtra lifeAnchorShowExtra2 = aweme.lifeAnchorShowExtra;
            if (lifeAnchorShowExtra2 != null && lifeAnchorShowExtra2.hasAnchorInfo) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_anchor_deliver", i);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            if (!LJJIJ(aweme)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("need_suffix", str);
            eventMapBuilderNewBuilder.appendParam("fail_reason", lifeAnchorExceptionInfoStructLIZ.LIZIZ());
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                minorTags = poiItemAnchorInfo.getMinorTags();
            } else {
                minorTags = null;
            }
            AnchorInfo anchorInfo5 = aweme.getAnchorInfo();
            if (anchorInfo5 == null || (extra2 = anchorInfo5.getExtra()) == null) {
                extra2 = "";
            }
            try {
                PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra2, PoiTradeGoodsLifeComment.class);
                if (poiTradeGoodsLifeComment != null) {
                    minorTags2 = poiTradeGoodsLifeComment.getMinorTags();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "shosexp2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (minorTags != null && !minorTags.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                eventMapBuilderNewBuilder.appendParam("need_expand", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("text_type_detail", CollectionsKt___CollectionsKt.joinToString$default(minorTags, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(170), 30, null));
            } else if (minorTags2 != null && !minorTags2.isEmpty()) {
                eventMapBuilderNewBuilder.appendParam("need_expand", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("text_type_detail", CollectionsKt___CollectionsKt.joinToString$default(minorTags2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(171), 30, null));
            } else {
                eventMapBuilderNewBuilder.appendParam("need_expand", "0");
            }
            LJFF(new C1489940olZ(aweme), new C168Y("", eventMapBuilderNewBuilder), true);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("life_anchor_show_exception", mapBuilder);
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            C1002310c54.LIZJ("life_anchor_fail_show", mapBuilder2);
            C1488650ojU.LIZ.put(aweme.getAid(), Boolean.TRUE);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (str == null) {
            return;
        }
        builder.appendParam("life_share_ext", str);
    }

    public static String LJIILIIL(String str, String str2) {
        if (str != null && str.length() != 0) {
            return str;
        }
        if (str2 != null && str2.length() != 0) {
            if (C160M.LIZJ(str2)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "";
    }

    public static String LIZIZ(String str, Map map) {
        if (map == null) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : LIZJ) {
            Object obj = map.get(str2);
            if (obj != null) {
                linkedHashMap.put(str2, obj);
            }
        }
        linkedHashMap.put("enter_from", "project_detail_page");
        return LIZJ(str, linkedHashMap);
    }

    @JvmStatic
    public static final void LJIJJ(InterfaceC207680168l event, Aweme aweme) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (LJIILL(aweme) != null) {
                strValueOf = String.valueOf(LJIILL(aweme));
            } else {
                strValueOf = "";
            }
            event.put("life_extra_info", strValueOf);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "helifexi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ(String str, Map map) {
        boolean z;
        String str2;
        if (str == null) {
            return str;
        }
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.mob.poi17", "aptlifshext1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            str2 = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(str2) == null) {
            str = str2;
        }
        return str;
    }

    @JvmStatic
    public static final String LJIILLIIL(LocationResult locationResult, PoiStruct poiStruct) {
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

    public static String LJJI(String targetJsonStr, String jsonStr) throws JSONException {
        Intrinsics.checkNotNullParameter(targetJsonStr, "targetJsonStr");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        int i = 0;
        JSONObject[] jSONObjectArr = {LJJIIZ(targetJsonStr), LJJIIZ(jsonStr)};
        JSONObject jSONObject = new JSONObject();
        do {
            JSONObject jSONObject2 = jSONObjectArr[i];
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            i++;
        } while (i < 2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LJIIIIZZ(org.json.JSONObject r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) throws org.json.JSONException {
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
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r9.getAnchorInfo()     // Catch: org.json.JSONException -> L80
            if (r0 == 0) goto Lf
            java.lang.String r1 = r0.getLogExtra()     // Catch: org.json.JSONException -> L80
            if (r1 == 0) goto Lf
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L80
            r0.<init>(r1)     // Catch: org.json.JSONException -> L80
            java.lang.String r6 = r0.optString(r5, r3)     // Catch: org.json.JSONException -> L80
        L26:
            boolean r0 = LJJ(r9)     // Catch: org.json.JSONException -> L80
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
            boolean r0 = LJIL(r9)     // Catch: org.json.JSONException -> L80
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
            java.lang.String r1 = "c.s.a.u.aw.p.mob.poi17"
            java.lang.String r0 = "fil1lifexp"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJIIIIZZ(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):org.json.JSONObject");
    }

    @JvmStatic
    public static final String[] LJIJ(LocationResult locationResult, PoiStruct poiStruct) {
        double dDoubleValue;
        String str;
        if (locationResult == null) {
            return new String[]{"", ""};
        }
        if (poiStruct != null && poiStruct.poiLatitude != null && poiStruct.poiLongitude != null) {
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
            double dLIZIZ = poiCoordinateLIZ.LIZIZ(c1489510oks2.LIZ());
            LocationResult locationResult2 = new LocationResult();
            locationResult2.setGaode(locationResult.isGaode());
            locationResult2.setLatitude(locationResult.getLatitude());
            locationResult2.setLongitude(locationResult.getLongitude());
            locationResult2.setCountry(locationResult.getCountry());
            locationResult2.setProvince(locationResult.getProvince());
            locationResult2.setCity(locationResult.getCity());
            locationResult2.setDistrict(locationResult.getDistrict());
            locationResult2.setAddress(locationResult.getAddress());
            locationResult2.setTime(locationResult.getTime());
            locationResult2.setAccuracy(locationResult.getAccuracy());
            String str2 = "0";
            if (!C160M.LIZ(locationResult2, poiStruct)) {
                str = "2";
            } else if (C160M.LIZLLL(locationResult2, poiStruct)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (dLIZIZ > 5.0d) {
                if (!C160M.LIZ(locationResult2, poiStruct)) {
                    str2 = "2";
                } else {
                    str2 = ProfileManager.VERSION;
                }
            }
            return new String[]{str, str2};
        }
        return new String[]{"", ""};
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(9:18|(0)(1:17)|43|21|(1:23)|26|(1:35)(1:30)|31|(2:33|34)(1:(2:41|42)(2:39|40)))(1:12)|13|(0)|43|21|(0)|26|(2:28|35)(0)|31|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.p.mob.poi17", "heneeexp2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[PHI: r5
      0x0030: PHI (r5v1 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>) = 
      (r5v0 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct>)
     binds: [B:19:0x0034, B:14:0x0028, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #0 {Exception -> 0x0046, blocks: (B:21:0x0037, B:23:0x0041), top: B:43:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJJLI(X.InterfaceC207680168l r15, com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            java.lang.String r4 = "1"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r6 = 0
            if (r16 == 0) goto L33
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r16.getPoiStruct()
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r0 = r0.getPoiItemAnchorInfo()
            if (r0 == 0) goto L33
            java.util.List r5 = r0.getMinorTags()
        L24:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r16.getAnchorInfo()
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.getExtra()
            if (r1 != 0) goto L37
        L30:
            java.lang.String r1 = ""
            goto L37
        L33:
            r5 = r6
            if (r16 == 0) goto L30
            goto L24
        L37:
            java.lang.Class<com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment> r0 = com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L46
            com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment r0 = (com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment) r0     // Catch: java.lang.Exception -> L46
            if (r0 == 0) goto L53
            java.util.List r6 = r0.getMinorTags()     // Catch: java.lang.Exception -> L46
            goto L53
        L46:
            r3 = move-exception
            java.lang.String r2 = "heneeexp2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "c.s.a.u.aw.p.mob.poi17"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L53:
            r9 = 0
            if (r5 == 0) goto L7e
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L7e
            r0 = 0
        L5d:
            java.lang.String r1 = "text_type_detail"
            java.lang.String r2 = "need_expand"
            if (r0 != 0) goto L80
            r15.put(r2, r4)
            java.lang.String r6 = ","
            r7 = 0
            r0 = 168(0xa8, float:2.35E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r11 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r11 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r11
            r12 = 30
            r8 = r7
            r10 = r7
            r13 = r7
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r15.put(r1, r0)
            return
        L7e:
            r0 = 1
            goto L5d
        L80:
            if (r6 == 0) goto La4
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto La4
            r15.put(r2, r4)
            java.lang.String r7 = ","
            r8 = 0
            r10 = 0
            r0 = 169(0xa9, float:2.37E-43)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r12 = kotlin.jvm.internal.AFLambdaS378S0000000_20.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS378S0000000_20 r12 = (kotlin.jvm.internal.AFLambdaS378S0000000_20) r12
            r13 = 30
            r9 = r8
            r11 = r8
            r14 = r8
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.put(r1, r0)
            return
        La4:
            java.lang.String r0 = "0"
            r15.put(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJIJJLI(X.168l, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @JvmStatic
    public static final Map LJIJI(Activity activity, PoiBundle poiBundle, String eventName) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (poiBundle != null && (str = poiBundle.searchParams) != null && str.length() != 0) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", str));
        }
        return C1IUN.LIZJ.F().LIZIZ(activity, eventName, new ParamsBundle());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap<java.lang.String, java.lang.String> LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, java.lang.String r6) {
        /*
            boolean r0 = X.C193I.LJIIJJI(r5)
            if (r0 == 0) goto L77
            boolean r0 = com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings.LIZ()
            if (r0 == 0) goto L77
            if (r6 != 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager.INSTANCE
            r0.getClass()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager.LIZ(r4)
            if (r0 == 0) goto L84
            java.lang.String r6 = r0.getLogExtra()
        L1d:
            r0 = 5
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJL(r4)
            if (r0 == 0) goto L74
            java.lang.String r1 = "1"
        L28:
            java.lang.String r0 = "ad_entrance"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r3[r0] = r1
            java.lang.String r1 = "entrance_enter_method"
            java.lang.String r0 = "video_anchor"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r3[r0] = r1
            java.lang.String r2 = ""
            if (r4 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.getCreativeIdStr()
            if (r1 != 0) goto L4d
        L4c:
            r1 = r2
        L4d:
            java.lang.String r0 = "creative_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r3[r0] = r1
            if (r6 != 0) goto L59
            r6 = r2
        L59:
            java.lang.String r0 = "log_extra"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)
            r0 = 3
            r3[r0] = r1
            java.lang.String r1 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIIZ(r4)
            java.lang.String r0 = "is_other_channel"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r3[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r3)
            return r0
        L74:
            java.lang.String r1 = "0"
            goto L28
        L77:
            if (r4 == 0) goto L84
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L84
            java.lang.String r6 = r0.getLogExtra()
            goto L1d
        L84:
            r6 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):java.util.HashMap");
    }

    @JvmStatic
    public static final void LJ(Aweme aweme, PoiBundle poiBundle, Intent intent) {
        String bizId;
        String stringExtra;
        JSONObject jSONObject;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiAnchorInfoExtra poiAnchorInfoExtra2;
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        String string2;
        if (aweme != null) {
            poiBundle.adParams = LJIIJ(aweme, poiBundle.from, poiBundle.adLogExtra);
        }
        if (poiBundle.adParams == null) {
            poiBundle.adParams = new HashMap<>();
        }
        String str = "";
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            HashMap<String, String> adParams = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams, "adParams");
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            adParams.put("group_id", string);
            HashMap<String, String> adParams2 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams2, "adParams");
            Long adId = awemeRawAdLIZIZ.getAdId();
            if (adId == null || (string2 = adId.toString()) == null) {
                string2 = "";
            }
            adParams2.put("ad_id", string2);
            HashMap<String, String> adParams3 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams3, "adParams");
            adParams3.put("system_origin", String.valueOf(awemeRawAdLIZIZ.getSystemOrigin()));
        }
        ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
        String str2 = null;
        if (aweme != null && (poiStruct2 = aweme.getPoiStruct()) != null && (poiExtJsonStruct2 = poiStruct2.poiJsonStruct) != null && (poiAnchorInfoExtra2 = poiExtJsonStruct2.getPoiAnchorInfoExtra()) != null) {
            bizId = poiAnchorInfoExtra2.getBizId();
        } else {
            bizId = null;
        }
        if (utils.isNotNullOrEmpty(bizId)) {
            if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null) {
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
        if (intent == null || (stringExtra = intent.getStringExtra("ad_extra_data")) == null) {
            stringExtra = "{}";
        }
        try {
            jSONObject = new JSONObject(stringExtra);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mob.poi17", "res5scadp", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("poi_id", poiBundle.poiId);
        jSONObject2.putOpt("groupon_id", poiBundle.grouponProductId);
        String str3 = poiBundle.authorId;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject2.putOpt("author_id", str3);
        String str4 = poiBundle.awemeid;
        if (str4 != null) {
            str = str4;
        }
        jSONObject2.putOpt("group_id", str);
        HashMap<String, String> map = poiBundle.adParams;
        if (map != null) {
            str2 = map.get("ad_id");
        }
        jSONObject2.putOpt("ad_id", str2);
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
        if (intent != null) {
            HashMap<String, String> adParams9 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams9, "adParams");
            LJJIIJZLJL(intent, "ad_logextra", adParams9, "log_extra");
            HashMap<String, String> adParams10 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams10, "adParams");
            LJJIIJZLJL(intent, "ad_creativeid", adParams10, "creative_id");
            HashMap<String, String> adParams11 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams11, "adParams");
            LJJIIJZLJL(intent, "ad_groupid", adParams11, "group_id");
            HashMap<String, String> adParams12 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams12, "adParams");
            LJJIIJZLJL(intent, "ad_isOtherChannel", adParams12, "is_other_channel");
            HashMap<String, String> adParams13 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams13, "adParams");
            LJJIIJZLJL(intent, "ad_type", adParams13, "ad_type");
            HashMap<String, String> adParams14 = poiBundle.adParams;
            Intrinsics.checkNotNullExpressionValue(adParams14, "adParams");
            LJJIIJZLJL(intent, "ad_entrance", adParams14, "ad_entrance");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(X.C1489940olZ r14, X.InterfaceC207680168l r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJFF(X.0olZ, X.168l, boolean):void");
    }

    @JvmStatic
    public static final void LJJIIJZLJL(Intent intent, String str, HashMap<String, String> map, String str2) {
        String stringExtra = intent.getStringExtra(str);
        if (!TextUtils.isEmpty(stringExtra)) {
            Intrinsics.checkNotNull(stringExtra);
            map.put(str2, stringExtra);
        }
    }

    @JvmStatic
    public static final void LJJIIZI(String str, int i, Aweme aweme, String str2) {
        String aid;
        if (aweme == null) {
            return;
        }
        LIZ.getClass();
        String strLJIILJJIL = LJIILJJIL(aweme);
        if ((strLJIILJJIL != null && strLJIILJJIL.length() == 0) || C1488650ojU.LIZ(aweme.getAid()) != null) {
            return;
        }
        LifeAnchorExceptionInfoStruct lifeAnchorExceptionInfoStruct = new LifeAnchorExceptionInfoStruct(str, i, aweme, str2);
        HashMap<String, LifeAnchorExceptionInfoStruct> map = C1488650ojU.LIZIZ;
        Aweme awemeLIZ = lifeAnchorExceptionInfoStruct.LIZ();
        if (awemeLIZ != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        map.put(aid, lifeAnchorExceptionInfoStruct);
        HashMap<String, Boolean> map2 = C1488650ojU.LIZ;
        if (map2.containsKey(aweme.getAid()) && Intrinsics.areEqual(map2.get(aweme.getAid()), Boolean.FALSE)) {
            LJJIJIIJI(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0141  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.poi.model.PoiBundle LJI(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.poi.model.PoiStruct r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJI(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.poi.model.PoiStruct, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012a  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.poi.model.PoiBundle LJII(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r11, com.ss.android.ugc.aweme.poi.model.PoiStruct r12, com.ss.android.ugc.aweme.poi.model.PoiSpuStruct r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct, com.ss.android.ugc.aweme.poi.model.PoiStruct, com.ss.android.ugc.aweme.poi.model.PoiSpuStruct):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.util.Map r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.mob.PoiMobUtils.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, java.util.Map):java.lang.String");
    }
}
