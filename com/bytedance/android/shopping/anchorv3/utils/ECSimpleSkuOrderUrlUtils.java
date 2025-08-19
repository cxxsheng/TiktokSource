package com.bytedance.android.shopping.anchorv3.utils;

import X.C0D9W;
import X.C0DAK;
import X.C334590CxK;
import X.C337620D5h;
import X.C338630D9e;
import X.C347850Ddc;
import android.net.Uri;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStructKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECSimpleSkuOrderUrlUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZJ() {
        if (!BuyNowPerformanceOpt.LJII()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("biometric_params", ProfileManager.VERSION);
            jSONObject.put("is_jailbreak", C347850Ddc.LIZJ());
            jSONObject.put("cj_sdk", C347850Ddc.LIZLLL());
            jSONObject.put("bio_type", C347850Ddc.LIZ());
            return jSONObject;
        }
        return null;
    }

    public static void LJ(String str, JSONObject jSONObject) throws JSONException {
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.ecs46", "puordtra7d", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public static JSONObject LIZ(ECOrderTrackerData param, PromotionProductStruct promotion, String str) {
        JSONObject jSONObject;
        Integer applyCoupon;
        String str2;
        String str3;
        String promotionId;
        String productId;
        Integer promotionSource;
        String string;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        String entranceInfo = param.getEntranceInfo();
        if (entranceInfo != null) {
            jSONObject = new JSONObject(entranceInfo);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.remove("apt_path_id");
        PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
        if (extraInfo != null) {
            applyCoupon = extraInfo.getApplyCoupon();
        } else {
            applyCoupon = null;
        }
        jSONObject.put("auto_coupon", applyCoupon);
        String applyCouponIds = param.getApplyCouponIds();
        String str4 = "";
        if (applyCouponIds == null) {
            applyCouponIds = "";
        }
        jSONObject.put("coupon_id", applyCouponIds);
        if (promotion.hasSecKillActivity()) {
            if (promotion.isInSecKillActivity()) {
                str2 = "seckill";
            } else {
                str2 = "pre_seckill";
            }
        } else {
            str2 = null;
        }
        jSONObject.put("product_activity_type", str2);
        ECAdLogExtra adLogExtra = param.getAdLogExtra();
        if (adLogExtra != null) {
            jSONObject.put("cid", adLogExtra.getCreativeId());
        }
        jSONObject.put("brand_verified", C0D9W.LIZLLL(promotion));
        jSONObject.put("label_name", C0D9W.LJIIIZ(promotion, param.getLabelNameFromLive()));
        jSONObject.put("label_name_live", param.getLabelNameLive());
        jSONObject.put("base_verified_category", param.getBaseVerifiedCategory());
        PromotionProductExtraStruct extraInfo2 = promotion.getExtraInfo();
        if (extraInfo2 != null && Intrinsics.areEqual(extraInfo2.getNeedCheck(), Boolean.FALSE)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        jSONObject.put("with_sku", str3);
        jSONObject.put("is_replay", C0D9W.LJIILLIIL(promotion));
        jSONObject.put("card_status", param.getCardStatus());
        jSONObject.put("is_package_sale", C0D9W.LJIJJ(promotion));
        jSONObject.put("item_id", param.getVideoId());
        PromotionProductBaseStruct baseInfo = promotion.getBaseInfo();
        if (baseInfo != null) {
            promotionId = baseInfo.getPromotionId();
        } else {
            promotionId = null;
        }
        jSONObject.put("commodity_id", promotionId);
        PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
        if (baseInfo2 != null && (promotionSource = baseInfo2.getPromotionSource()) != null && (string = promotionSource.toString()) != null) {
            str4 = string;
        }
        jSONObject.put("commodity_type", str4);
        PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
        if (baseInfo3 != null) {
            productId = baseInfo3.getProductId();
        } else {
            productId = null;
        }
        jSONObject.put("product_id", productId);
        LJ(str, jSONObject);
        if (param.isFromFeedProductGuessULike() || C0DAK.LJFF(str)) {
            Iterator<String> it = C334590CxK.LIZ.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
        }
        JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo((PageFinder) null, jSONObject);
        if (jSONObjectAppendEntranceInfo != null) {
            return jSONObjectAppendEntranceInfo;
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r14, android.app.Activity r15, com.bytedance.android.ec.model.order.ECOrderTrackerData r16, com.bytedance.android.ec.model.order.ProductPurchaseInfo r17, com.bytedance.android.ec.model.order.ProductDetailPageParams r18) {
        /*
            java.lang.String r0 = "h5Url"
            r8 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "activity"
            r5 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "orderTrackerData"
            r10 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "purchaseInfo"
            r7 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.IECCommonService> r0 = com.bytedance.android.ec.common.api.IECCommonService.class
            java.lang.Object r2 = r1.getService(r0)
            com.bytedance.android.ec.common.api.IECCommonService r2 = (com.bytedance.android.ec.common.api.IECCommonService) r2
            if (r2 == 0) goto L80
            java.lang.Class<X.0D9U> r1 = X.C0D9U.class
            r0 = 273(0x111, float:3.83E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper r6 = r2.getOpenOrderSchemaHelper(r1, r0)
            if (r6 == 0) goto L80
            com.bytedance.android.ec.model.ECAdLogExtra r0 = r10.getAdLogExtra()
            if (r0 == 0) goto L7e
            com.bytedance.android.ec.model.order.AdParams r4 = new com.bytedance.android.ec.model.order.AdParams
            java.lang.String r3 = r0.getCreativeId()
            java.lang.String r2 = r0.getLogExtra()
            java.lang.String r1 = r0.getAdExtraData()
            r0 = 0
            r4.<init>(r3, r2, r1, r0)
        L4e:
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r12 = r7.getPromotion()
            boolean r13 = r7.isUserJoinActivity()
            java.lang.String r14 = r7.getPassThroughEventData()
            com.bytedance.android.ec.model.order.OrderSchemaVO r9 = new com.bytedance.android.ec.model.order.OrderSchemaVO
            r16 = 0
            r15 = -1
            r11 = r18
            r18 = r16
            r17 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.String r2 = r6.generateOrderSchema(r8, r9)
            if (r2 == 0) goto L80
        L6e:
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r1 = r7.getPromotion()
            if (r1 == 0) goto L7d
            X.0D9L r0 = X.C0D9L.LIZ
            r0.getClass()
            java.lang.String r2 = X.C0D9L.LIZ(r5, r1, r2)
        L7d:
            return r2
        L7e:
            r4 = 0
            goto L4e
        L80:
            java.lang.String r2 = ""
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.utils.ECSimpleSkuOrderUrlUtils.LIZLLL(java.lang.String, android.app.Activity, com.bytedance.android.ec.model.order.ECOrderTrackerData, com.bytedance.android.ec.model.order.ProductPurchaseInfo, com.bytedance.android.ec.model.order.ProductDetailPageParams):java.lang.String");
    }

    public static JSONObject LIZIZ(String url, ECOrderTrackerData param, PromotionProductStruct promotion, boolean z, String str, ProductDetailPageParams productDetailPageParams) {
        JSONObject jSONObject;
        Integer applyCoupon;
        boolean zAreEqual;
        Object obj;
        Object obj2;
        Object obj3;
        JSONObject jSONObjectLJIJI;
        String transmissibleJson;
        JSONObject jSONObjectLJIJI2;
        PromotionProductActivitiesStruct activities;
        String logExtra;
        JSONObject jSONObjectLJIJI3;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        String queryParameter = Uri.parse(url).getQueryParameter("log_data");
        if (queryParameter != null) {
            jSONObject = new JSONObject(queryParameter);
        } else {
            jSONObject = new JSONObject();
        }
        PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
        PromotionProductCouponsStruct coupons = null;
        if (extraInfo != null) {
            applyCoupon = extraInfo.getApplyCoupon();
        } else {
            applyCoupon = null;
        }
        jSONObject.put("auto_coupon", applyCoupon);
        String applyCouponIds = param.getApplyCouponIds();
        if (applyCouponIds == null) {
            applyCouponIds = "";
        }
        jSONObject.put("coupon_id", applyCouponIds);
        jSONObject.put("cash_rebate", C338630D9e.LIZ(promotion));
        PromotionProductExtraStruct extraInfo2 = promotion.getExtraInfo();
        if (extraInfo2 != null && (logExtra = extraInfo2.getLogExtra()) != null && (jSONObjectLJIJI3 = C337620D5h.LJIJI(logExtra)) != null && (itKeys = jSONObjectLJIJI3.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLJIJI3.optString(next));
            }
        }
        PromotionProductExtraStruct extraInfo3 = promotion.getExtraInfo();
        if (extraInfo3 != null) {
            zAreEqual = Intrinsics.areEqual(extraInfo3.getNeedCheck(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        String str2 = ProfileManager.VERSION;
        if (zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("with_sku", obj);
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        jSONObject.put("is_groupbuying", obj2);
        jSONObject.put("is_explain_apply", C337620D5h.LJIIZILJ(param.getEntranceInfo()).optString("is_explain_apply", "0"));
        jSONObject.put("base_verified_category", param.getBaseVerifiedCategory());
        jSONObject.put("is_crossborder_goods", C0D9W.LJI(promotion));
        if (!C0D9W.LJIJ(promotion)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        jSONObject.put("goods_type", obj3);
        jSONObject.put("brand_verified", C0D9W.LIZLLL(promotion));
        jSONObject.put("ecom_entrance_form", param.getEComEntranceFrom());
        jSONObject.put("author_id", param.getAuthorId());
        jSONObject.put("is_authentic_insure", C0D9W.LJIJI(promotion));
        jSONObject.put("label_name", C0D9W.LJIIIZ(promotion, param.getLabelNameFromLive()));
        jSONObject.put("label_name_live", param.getLabelNameLive());
        jSONObject.put("base_verified_category", param.getBaseVerifiedCategory());
        PromotionProductPrivilegesStruct privilegeInfo = promotion.getPrivilegeInfo();
        if (privilegeInfo == null || (activities = privilegeInfo.getActivities()) == null || activities.getDepositPresaleActivity() == null) {
            str2 = "0";
        }
        jSONObject.put("upfront_presell", str2);
        jSONObject.put("source_page", param.getSourcePage());
        jSONObject.put("card_status", param.getCardStatus());
        jSONObject.put("is_package_sale", C0D9W.LJIJJ(promotion));
        jSONObject.put("item_id", param.getVideoId());
        PromotionProductPrivilegesStruct privilegeInfo2 = promotion.getPrivilegeInfo();
        if (privilegeInfo2 != null) {
            coupons = privilegeInfo2.getCoupons();
        }
        jSONObject.put("coupon_id", PromotionProductCouponsStructKt.getCouponsId(coupons));
        String strLJFF = C0D9W.LJFF(promotion);
        if (strLJFF != null) {
            jSONObject.put("campaign_sub_type", strLJFF);
        }
        if (productDetailPageParams != null && (transmissibleJson = productDetailPageParams.getTransmissibleJson()) != null && (jSONObjectLJIJI2 = C337620D5h.LJIJI(transmissibleJson)) != null) {
            Iterator<String> itKeys2 = jSONObjectLJIJI2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject.put(next2, jSONObjectLJIJI2.get(next2));
            }
        }
        LJ(str, jSONObject);
        String entranceInfo = param.getEntranceInfo();
        if (entranceInfo != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            jSONObject.put("carrier_source", jSONObjectLJIJI.optString("carrier_source"));
            jSONObject.put("source_method", jSONObjectLJIJI.optString("source_method"));
            jSONObject.put("similar_type", jSONObjectLJIJI.optString("similar_type"));
            jSONObject.put("ecom_tag_type", jSONObjectLJIJI.optString("ecom_tag_type"));
            if (jSONObject.isNull("module_label")) {
                jSONObject.put("module_label", jSONObjectLJIJI.optString("module_label"));
            }
        }
        return jSONObject;
    }
}
