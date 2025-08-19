package com.bytedance.android.shopping.anchorv3;

import X.C322300CdV;
import X.C330200CqF;
import X.C330210CqG;
import X.C337620D5h;
import X.InterfaceC330220CqH;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.anchorv3.ECUIParamKt;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAnchorV3Helper implements IECAnchorV3StoreService {
    public static final ECAnchorV3Helper LIZ = new ECAnchorV3Helper();

    public static String LIZIZ(Uri uri, JSONObject metaParam) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        String queryParameter = uri.getQueryParameter("channel_id");
        if (AnchorV3ParamKt.isNotNullOrEmpty(queryParameter)) {
            return queryParameter;
        }
        return metaParam.optString("channel_id");
    }

    public static int LIZJ(Uri uri, JSONObject metaParam) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        int iLJIILJJIL = C337620D5h.LJIILJJIL(uri.getQueryParameter("channel_type"), 0);
        if (iLJIILJJIL != 0) {
            return iLJIILJJIL;
        }
        return C337620D5h.LJIILJJIL(metaParam.optString("channel_type"), 0);
    }

    public static void LIZ(String key, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        if (str != null) {
            jSONObject.put(key, c330210CqG.LIZ(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[Catch: Exception -> 0x00f8, TryCatch #1 {Exception -> 0x00f8, blocks: (B:38:0x00c7, B:39:0x00cc, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e1, B:48:0x00e7, B:49:0x00f3, B:35:0x00bb, B:37:0x00c1), top: B:67:0x00bb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r83, java.lang.String r84, boolean r85) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper.LJ(android.content.Context, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0542  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(android.content.Context r146, final java.lang.String r147, boolean r148) {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper.LJI(android.content.Context, java.lang.String, boolean):void");
    }

    public static void LIZLLL(String str, Long l, Integer num, String str2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECRouterManager.INSTANCE.open(context, Uri.parse("sslocal://ec_comment_detail").buildUpon().appendQueryParameter("product_id", str).appendQueryParameter("comment_id", String.valueOf(l)).appendQueryParameter("comment_cursor", String.valueOf(num)).appendQueryParameter("comment_entrance", str2).build(), false, false);
    }

    public static void LJFF(ECAnchorV3Helper eCAnchorV3Helper, Context context, String str, String str2, long j, String str3, String str4, String str5, String str6, Function0 function0) {
        eCAnchorV3Helper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && !C322300CdV.LIZ(1001, 800L)) {
            new AnchorV3Starter(context, new ECProductInfo(str, str2, null, null, 0L, null, null, null, j, 1, null, 0, 0L, null, null, null, null, null, 0, Boolean.FALSE, null, null, Boolean.FALSE), new ECAwemeItemInfo(null, "", "", null, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false), new JSONObject(), null, null, str3, str6, null, new ECProductDetailPageShowStyle(true, false, 0, true), null, new ECLogExtraData("product_detail", "rec_in_shop_product", "store_recommend", null, null, str4, str5, null, null, null, null, null, null, null, null, null, null, null), null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073722672).LJIILJJIL();
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService
    public final void startFromStore(Context context, String currentPromotionId, String enterFrom, String enterMethod, String str, String kolId, String secKolId, String str2, Integer num, String str3, String str4, String str5, String metaParamsEntranceInfo, String str6, JSONObject jSONObject, String str7, boolean z, String str8, String str9, long j, Boolean bool, String str10, Integer num2, String str11, Integer num3, String str12, String str13, String str14) throws JSONException {
        String str15;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(secKolId, "secKolId");
        Intrinsics.checkNotNullParameter(metaParamsEntranceInfo, "metaParamsEntranceInfo");
        ECProductInfo eCProductInfo = new ECProductInfo(currentPromotionId, str2, null, null, 0L, null, str7, null, j, 1, null, 0, 0L, null, null, null, null, str10, num2, Boolean.FALSE, null, null, Boolean.FALSE);
        JSONObject jSONObject2 = new JSONObject(str5);
        String strOptString = jSONObject2.optString("ecom_scene_id");
        if ((strOptString == null || strOptString.length() == 0) && AnchorV3ParamKt.isNotNullOrEmpty(kolId)) {
            if (Intrinsics.areEqual(jSONObject2.optString("store_type"), "shop")) {
                str15 = "1003";
            } else {
                str15 = "1004";
            }
            jSONObject2.put("ecom_scene_id", str15);
        }
        jSONObject2.put("ecom_group_type", "product_card");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        ECAwemeItemInfo eCAwemeItemInfo = new ECAwemeItemInfo(str, kolId, secKolId, num, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("small_video_id", str);
        jSONObject3.put("live_room_id", str8);
        jSONObject3.put("entrance_info", metaParamsEntranceInfo);
        if (str14 != null) {
            jSONObject3.put("header_config", str14);
        }
        ECProductDetailPageShowStyle eCProductDetailPageShowStyle = new ECProductDetailPageShowStyle(z, Intrinsics.areEqual(bool, Boolean.TRUE), 0, true);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("search_params", str6);
        new AnchorV3Starter(context, eCProductInfo, eCAwemeItemInfo, jSONObject3, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str13, null, eCProductDetailPageShowStyle, null, new ECLogExtraData(enterFrom, enterMethod, str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4), str4, null, null, null, null, null, null, null, null, null, null, null, null, null), jSONObject, new ECUIParam(null, false, false, null, null, "", str9, null, null, null, null, null, null, false, true, null, null, null, null, null, (WireFrameSchemaInfo) ECUIParamKt.toObjectOrNull(str12, WireFrameSchemaInfo.class), num3, null, null, null, false, false, false, null), false, str8, null, null, null, null, null, str11, null, null, null, null, null, null, null, null, 1071580464).LJIILJJIL();
    }
}
