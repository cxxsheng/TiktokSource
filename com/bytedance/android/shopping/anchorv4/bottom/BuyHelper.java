package com.bytedance.android.shopping.anchorv4.bottom;

import X.C01PF;
import X.C0D0C;
import X.C0D0G;
import X.C0D0J;
import X.C0DAK;
import X.C326810Ckm;
import X.C333640Cvn;
import X.C334590CxK;
import X.C335990Cza;
import X.C337620D5h;
import X.InterfaceC327280ClX;
import Y.AConsumerS95S0100000_7;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.listener.BuyNowNextPage;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.event.CloseAnchorV3PageEvent;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.response.anchorv3.OrderStatus;
import com.bytedance.android.ec.model.third.TaobaoParam;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.ec.model.third.TrackParam;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECMiniAppService;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.android.shopping.anchorv3.utils.OpenThirdPlatformUtil;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BuyHelper {
    public String LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(276));

    public final JSONObject LIZ(BuyMeta buyMeta, C0D0C c0d0c) {
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString;
        String str;
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("productDetail", "orderUrl"), buyMeta.getEntranceInfo());
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        if (iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[14];
            pairArr[0] = TuplesKt.to("auto_coupon", Integer.valueOf(buyMeta.getApplyCoupon()));
            String str2 = this.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("coupon_id", str2);
            pairArr[2] = TuplesKt.to("brand_verified", buyMeta.getBrandVerified());
            pairArr[3] = TuplesKt.to("label_name", buyMeta.getLabelName());
            pairArr[4] = TuplesKt.to("label_name_live", buyMeta.getLabelNameLive());
            pairArr[5] = TuplesKt.to("base_verified_category", buyMeta.getBaseVerifiedCategory());
            String str3 = "0";
            pairArr[6] = TuplesKt.to("with_sku", "0");
            pairArr[7] = TuplesKt.to("is_replay", buyMeta.getHasReplay());
            pairArr[8] = TuplesKt.to("card_status", buyMeta.getCardStatus());
            String packageSale = buyMeta.getPackageSale();
            if (packageSale != null) {
                str3 = packageSale;
            }
            pairArr[9] = TuplesKt.to("is_package_sale", str3);
            pairArr[10] = TuplesKt.to("item_id", buyMeta.getItemId());
            pairArr[11] = TuplesKt.to("commodity_id", buyMeta.getPromotionId());
            pairArr[12] = TuplesKt.to("commodity_type", Long.valueOf(buyMeta.getPromotionSource()));
            pairArr[13] = TuplesKt.to("product_id", buyMeta.getProductId());
            iEntranceInfoInitEntranceInfo.putAll(pairArr);
            iEntranceInfoInitEntranceInfo.putAll(StringExtensionsKt.toJSONObjectOrNull(buyMeta.getPassThroughEventData()));
            iEntranceInfoInitEntranceInfo.delete("apt_path_id");
        }
        if (buyMeta.getHasSecActivity() && iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr2 = new Pair[1];
            if (buyMeta.secKillActivityOnGoing()) {
                str = "seckill";
            } else {
                str = "pre_seckill";
            }
            pairArr2[0] = TuplesKt.to("product_activity_type", str);
            iEntranceInfoInitEntranceInfo.putAll(pairArr2);
        }
        ECAdLogExtra adLogExtra = buyMeta.getAdLogExtra();
        if (adLogExtra != null && iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("cid", adLogExtra.getCreativeId()));
        }
        if (!c0d0c.LJ && !C0DAK.LJFF(buyMeta.getPassThroughEventData())) {
            if (iEntranceInfoInitEntranceInfo != null) {
                entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            } else {
                entranceInfoString = null;
            }
        } else {
            if (iEntranceInfoInitEntranceInfo != null) {
                iEntranceInfoInitEntranceInfo.deleteAll((String[]) C334590CxK.LIZ.toArray(new String[0]));
                entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            }
            entranceInfoString = null;
        }
        JSONObject jSONObjectLJIIZILJ = C337620D5h.LJIIZILJ(entranceInfoString);
        JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo((PageFinder) null, jSONObjectLJIIZILJ);
        if (jSONObjectAppendEntranceInfo != null) {
            return jSONObjectAppendEntranceInfo;
        }
        return jSONObjectLJIIZILJ;
    }

    public final JSONObject LIZIZ(String str, BuyMeta buyMeta, C0D0C c0d0c) throws JSONException {
        JSONObject jSONObject;
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOrNull2;
        Iterator<String> itKeys;
        String queryParameter = Uri.parse(str).getQueryParameter("log_data");
        if (queryParameter != null) {
            jSONObject = new JSONObject(queryParameter);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("auto_coupon", buyMeta.getApplyCoupon());
        String str2 = this.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("coupon_id", str2);
        jSONObject.put("cash_rebate", buyMeta.getCashRebate());
        String logData = buyMeta.getLogData();
        if (logData != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(logData)) != null && (itKeys = jSONObjectOrNull2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOrNull2.optString(next));
            }
        }
        String str3 = "0";
        jSONObject.put("with_sku", "0");
        if (!c0d0c.LJFF) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_groupbuying", obj);
        jSONObject.put("is_explain_apply", C337620D5h.LJIIZILJ(buyMeta.getEntranceInfo()).optString("is_explain_apply", "0"));
        jSONObject.put("base_verified_category", buyMeta.getBaseVerifiedCategory());
        jSONObject.put("is_crossborder_goods", buyMeta.getGoodsType());
        if (!buyMeta.isCrossBorderProduct()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        jSONObject.put("goods_type", obj2);
        jSONObject.put("brand_verified", buyMeta.getBrandVerified());
        jSONObject.put("ecom_entrance_form", buyMeta.getEComEntranceFrom());
        jSONObject.put("author_id", buyMeta.getAuthorId());
        jSONObject.put("is_authentic_insure", buyMeta.isAuthenticInsure());
        jSONObject.put("label_name", buyMeta.getLabelName());
        jSONObject.put("label_name_live", buyMeta.getLabelNameLive());
        jSONObject.put("base_verified_category", buyMeta.getBaseVerifiedCategory());
        if (!buyMeta.isDepositPreSaleProduct()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        jSONObject.put("upfront_presell", obj3);
        jSONObject.put("source_page", buyMeta.getSourcePage());
        jSONObject.put("card_status", buyMeta.getCardStatus());
        String packageSale = buyMeta.getPackageSale();
        if (packageSale != null) {
            str3 = packageSale;
        }
        jSONObject.put("is_package_sale", str3);
        jSONObject.put("item_id", buyMeta.getItemId());
        jSONObject.put("coupon_id", buyMeta.getJoinedCouponIdsStr());
        String campaignSubType = buyMeta.getCampaignSubType();
        if (campaignSubType != null) {
            jSONObject.put("campaign_sub_type", campaignSubType);
        }
        String transmissibleJson = buyMeta.getTransmissibleJson();
        if (transmissibleJson != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(transmissibleJson)) != null) {
            Iterator<String> itKeys2 = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject.put(next2, jSONObjectOrNull.get(next2));
            }
        }
        String passThroughEventData = buyMeta.getPassThroughEventData();
        if (passThroughEventData != null) {
            if (passThroughEventData.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                passThroughEventData = null;
            }
            if (passThroughEventData != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(passThroughEventData);
                    Iterator<String> itKeys3 = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        jSONObject.put(next3, jSONObject2.optString(next3));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.buy3", "puordtra7d", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019e  */
    /* JADX WARN: Type inference failed for: r0v109, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v114, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v120, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v79, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v86, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v13, types: [T, java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r1v40, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r24, com.bytedance.android.shopping.anchorv4.bottom.BuyMeta r25, X.C0D0C r26, com.bytedance.android.shopping.data.api.IChainMonitor r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1011
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.bottom.BuyHelper.LIZJ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM, com.bytedance.android.shopping.anchorv4.bottom.BuyMeta, X.0D0C, com.bytedance.android.shopping.data.api.IChainMonitor):void");
    }

    public final void LIZLLL(final AnchorV4VM anchorV4VM, final BuyMeta buyMeta, final C0D0C buyNativeParam, C01PF buyTrackParam, final BuyNowPreloadParams buyNowPreloadParams, InterfaceC327280ClX interfaceC327280ClX, Boolean bool, final IChainMonitor iChainMonitor) {
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString;
        boolean z;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(buyMeta, "buyMeta");
        Intrinsics.checkNotNullParameter(buyNativeParam, "buyNativeParam");
        Intrinsics.checkNotNullParameter(buyTrackParam, "buyTrackParam");
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("productDetail", "orderTrackerData"), buyMeta.getEntranceInfo());
        } else {
            iEntranceInfoInitEntranceInfo = null;
        }
        String str = "";
        if (iEntranceInfoInitEntranceInfo != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            String itemId = buyMeta.getItemId();
            if (itemId == null) {
                itemId = "";
            }
            pairArr[0] = TuplesKt.to("item_id", itemId);
            iEntranceInfoInitEntranceInfo.putAll(pairArr);
        }
        String passThroughEventData = buyMeta.getPassThroughEventData();
        if (passThroughEventData != null && (map = StringExtensionsKt.toMap(C337620D5h.LJIIZILJ(passThroughEventData))) != null && iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.putAll(map);
        }
        if ((buyNativeParam.LJ || C0DAK.LJFF(buyMeta.getPassThroughEventData())) && iEntranceInfoInitEntranceInfo != null) {
            iEntranceInfoInitEntranceInfo.deleteAll((String[]) C334590CxK.LIZ.toArray(new String[0]));
        }
        if (iEntranceInfoInitEntranceInfo != null) {
            entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
        } else {
            entranceInfoString = null;
        }
        String sourcePage = buyMeta.getSourcePage();
        if (sourcePage == null) {
            sourcePage = "";
        }
        ECOrderTrackerData eCOrderTrackerData = new ECOrderTrackerData(entranceInfoString, sourcePage, Integer.valueOf(buyMeta.getFollowStatus()), buyMeta.getAuthorId(), buyMeta.getSecAuthorId(), buyMeta.getItemId(), buyMeta.getEComEntranceFrom(), buyMeta.getEnterMethod(), buyMeta.getAdLogExtra(), buyMeta.getBoltParam(), null, buyMeta.getLabelNameLive(), buyMeta.getBaseVerifiedCategory(), null, buyNativeParam.LJ, buyMeta.getCardStatus(), buyMeta.getRecommendInfo(), null);
        if (buyMeta.getThirdParty()) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJIIIIZZ(BuyNowNextPage.THIRD_PARTY);
            FragmentActivity fragmentActivity = buyNativeParam.LIZ;
            long promotionSource = buyMeta.getPromotionSource();
            String promotionId = buyMeta.getPromotionId();
            String orderUrl = buyMeta.getOrderUrl();
            String smallAppUrl = buyMeta.getSmallAppUrl();
            String openAppUrl = buyMeta.getOpenAppUrl();
            TaobaoParam taobaoParam = new TaobaoParam(String.valueOf(buyMeta.getPromotionSource()), eCOrderTrackerData.getVideoId(), eCOrderTrackerData.getSecAuthorId(), "");
            TrackParam trackParam = new TrackParam();
            trackParam.setCarrierType("full_screen_card");
            trackParam.setGroupId(eCOrderTrackerData.getVideoId());
            trackParam.setAuthorId(eCOrderTrackerData.getAuthorId());
            trackParam.setCommodityId(buyMeta.getPromotionId());
            trackParam.setCommodityType(String.valueOf(buyMeta.getPromotionSource()));
            trackParam.setFollowStatus(eCOrderTrackerData.getFollowStatus());
            trackParam.setSourcePage(eCOrderTrackerData.getSourcePage());
            trackParam.setEnterFrom(eCOrderTrackerData.getSourcePage());
            trackParam.setPageName("product_detail");
            trackParam.setAdLogExtra(eCOrderTrackerData.getAdLogExtra());
            trackParam.setProductId(buyMeta.getProductId());
            ThirdParam thirdParam = new ThirdParam(promotionSource, promotionId, orderUrl, smallAppUrl, openAppUrl, taobaoParam, trackParam);
            OpenThirdPlatformUtil openThirdPlatformUtil = OpenThirdPlatformUtil.LIZ;
            AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(81);
            openThirdPlatformUtil.getClass();
            OpenThirdPlatformUtil.LIZIZ(fragmentActivity, thirdParam, anchorV4VM, aFLambdaS359S0000000_7);
            return;
        }
        if (buyMeta.isVirtual() && buyMeta.getOrderStatus() > OrderStatus.UN_BUY.getSTATUS()) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJIIIIZZ(BuyNowNextPage.VIRTUAL);
            if (buyMeta.getOrderStatus() >= OrderStatus.CAN_EXPERIENCE.getSTATUS()) {
                z = true;
            } else {
                z = false;
            }
            if (ECAppInfoService.INSTANCE.isDyLite() && z) {
                ECHostUIService.INSTANCE.showToast(buyNativeParam.LIZ, C333640Cvn.LIZJ(R.string.__res_0x7f112602), false, false);
                C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -1, null, 30);
                return;
            }
            String smallAppUrl2 = buyMeta.getSmallAppUrl();
            if (smallAppUrl2 != null && smallAppUrl2.length() != 0 && ECMiniAppService.INSTANCE.openMiniApp(buyNativeParam.LIZ, buyMeta.getSmallAppUrl())) {
                ECProcessMonitor.LIZLLL("ec_product_detail").LJI();
                return;
            } else {
                LIZJ(anchorV4VM, buyMeta, buyNativeParam, null);
                return;
            }
        }
        if (buyMeta.isScarceBuyProduct()) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJIIIIZZ(BuyNowNextPage.SCARCE_BUY);
            if (interfaceC327280ClX != null) {
                interfaceC327280ClX.closeAnchorV4(false, false);
            }
            EventBusWrapper.post(new CloseAnchorV3PageEvent(buyMeta.getLynxUrl()));
            ECProcessMonitor.LIZLLL("ec_product_detail").LJI();
            return;
        }
        if (buyMeta.isMemberSampleProduct() && AnchorV3ParamKt.isNotNullOrEmpty(buyMeta.getJoinMemberUrl())) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJIIIIZZ(BuyNowNextPage.MEMBER_SAMPLE_APPLY);
            String joinMemberUrl = buyMeta.getJoinMemberUrl();
            if (joinMemberUrl != null && AnchorV3ParamKt.isNotNullOrEmpty(joinMemberUrl)) {
                ECLiveHybridUtil.LIZLLL(buyNativeParam.LIZ, joinMemberUrl, null, false, false);
                ECProcessMonitor.LIZLLL("ec_product_detail").LJI();
            } else {
                C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -2, null, 30);
            }
            if (!Intrinsics.areEqual(buyMeta.getJoinMemberType(), "follow")) {
                return;
            }
            C326810Ckm.LIZ.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ == null) {
                return;
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_name", buyMeta.getJoinMemberType()));
            anchorV4TrackerImplLIZIZ.LIZ("pd_click_button_click", true, "", false, null);
            return;
        }
        if (buyMeta.isAuctionProduct()) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJIIIIZZ(BuyNowNextPage.AUCTION_PRODUCT);
            String strChooseTheRightOrderUrl = buyMeta.chooseTheRightOrderUrl(buyNativeParam.LJFF, buyNativeParam.LJI);
            if (strChooseTheRightOrderUrl != null) {
                try {
                    Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"creative_id", "product_id"});
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, ? extends Object> map2 = buyTrackParam.LIZ;
                    if (map2 != null) {
                        for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        if (CollectionsKt___CollectionsKt.contains(of, (String) entry2.getKey())) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap2);
                    mutableMap.put("from_type", "detail");
                    JSONObject jSONObject = new JSONObject();
                    String v3EventsAdditions = buyMeta.getV3EventsAdditions();
                    if (v3EventsAdditions == null) {
                        v3EventsAdditions = "{}";
                    }
                    JSONObject jSONObject2 = new JSONObject(v3EventsAdditions);
                    jSONObject2.put("product_id", linkedHashMap.get("product_id"));
                    jSONObject.put("ecom_live_lynx_log_data", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("order_entrance_info", LIZ(buyMeta, buyNativeParam));
                    jSONObject3.put("order_log_data", LIZIZ(strChooseTheRightOrderUrl, buyMeta, buyNativeParam));
                    jSONObject.put("ecom_live_lynx_data", jSONObject3);
                    mutableMap.put("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    strChooseTheRightOrderUrl = ECUrlUtil.INSTANCE.appendOrReplaceParamsToSchema(strChooseTheRightOrderUrl, mutableMap);
                    if (strChooseTheRightOrderUrl == null) {
                        strChooseTheRightOrderUrl = "";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.buy3", "apeptaucur", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    }
                }
            }
            FragmentActivity fragmentActivity2 = buyNativeParam.LIZ;
            if (strChooseTheRightOrderUrl != null) {
                str = strChooseTheRightOrderUrl;
            }
            ECLiveHybridUtil.LIZLLL(fragmentActivity2, str, null, false, false);
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZLLL("ec_product_detail").LJI();
            return;
        }
        AuthUtils authUtils = AuthUtils.LIZ;
        FragmentActivity fragmentActivity3 = buyNativeParam.LIZ;
        long promotionSource2 = buyMeta.getPromotionSource();
        Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BuyHelper$handleClickBuyReal$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2, Boolean bool3) throws JSONException {
                boolean zBooleanValue = bool2.booleanValue();
                bool3.booleanValue();
                if (zBooleanValue) {
                    if (buyMeta.getApplyCoupon() == 1 && ECSettingKeys.getIESEC_AUTO_COUPON_OPT_AB() == 0) {
                        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                        final String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_COUPON_APPLY_API_DURATION, null);
                        ECProcessMonitor.LIZ.getClass();
                        ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/shop/coupon/apply/auto/").LIZLLL();
                        commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
                        commerceMonitorManager.setCategory(strCreateDurationMonitor, "type", "single");
                        commerceMonitorManager.setCategory(strCreateDurationMonitor, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "coupon/apply/auto/");
                        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.API_DURATION, null);
                        IChainMonitor iChainMonitor2 = iChainMonitor;
                        if (iChainMonitor2 != null) {
                            iChainMonitor2.addPoint(ChainPoint.AUTO_COUPON_START, Long.valueOf(System.currentTimeMillis()));
                        }
                        AnchorV4VM anchorV4VM2 = anchorV4VM;
                        String productId = buyMeta.getProductId();
                        String str2 = "";
                        if (productId == null) {
                            productId = "";
                        }
                        String shopId = buyMeta.getShopId();
                        if (shopId == null) {
                            shopId = "";
                        }
                        long productMinPrice = buyMeta.getProductMinPrice();
                        String marketingChannel = buyMeta.getMarketingChannel();
                        if (marketingChannel == null) {
                            marketingChannel = "";
                        }
                        String authorId = buyMeta.getAuthorId();
                        if (authorId == null) {
                            authorId = "";
                        }
                        String secAuthorId = buyMeta.getSecAuthorId();
                        if (secAuthorId != null) {
                            str2 = secAuthorId;
                        }
                        PromotionAutoApplyCouponRequestParam promotionAutoApplyCouponRequestParam = new PromotionAutoApplyCouponRequestParam(productId, shopId, productMinPrice, marketingChannel, authorId, str2, buyMeta.getChannelId(), buyMeta.getChannelType());
                        final IChainMonitor iChainMonitor3 = iChainMonitor;
                        final BuyHelper buyHelper = this;
                        final AnchorV4VM anchorV4VM3 = anchorV4VM;
                        final BuyNowPreloadParams buyNowPreloadParams2 = buyNowPreloadParams;
                        final BuyMeta buyMeta2 = buyMeta;
                        final C0D0C c0d0c = buyNativeParam;
                        final Function2<String, String, Unit> function22 = new Function2<String, String, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BuyHelper$handleClickBuyReal$2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) throws JSONException {
                                String str5 = str3;
                                String str6 = str4;
                                CommerceMonitorManager commerceMonitorManager2 = CommerceMonitorManager.INSTANCE;
                                commerceMonitorManager2.stopMetricDurationMonitor(strCreateDurationMonitor, MetricNames.API_DURATION);
                                IChainMonitor iChainMonitor4 = iChainMonitor3;
                                if (iChainMonitor4 != null) {
                                    iChainMonitor4.addPoint(ChainPoint.AUTO_COUPON_END, Long.valueOf(System.currentTimeMillis()));
                                }
                                if (str5 != null) {
                                    UIUtils.displayToast(c0d0c.LIZ, str5);
                                }
                                C0D0G c0d0g = (C0D0G) buyHelper.LIZIZ.getValue();
                                if (c0d0g != null) {
                                    c0d0g.LIZIZ = str6;
                                }
                                BuyHelper buyHelper2 = buyHelper;
                                buyHelper2.LIZ = str6;
                                buyHelper2.LIZJ(anchorV4VM3, buyMeta2, c0d0c, iChainMonitor3);
                                try {
                                    commerceMonitorManager2.reportAndRemoveDurationMonitor(strCreateDurationMonitor);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.BuyHelper$handleClickBuyReal$2$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        anchorV4VM2.getClass();
                        String str3 = anchorV4VM2.c;
                        if (str3 != null) {
                            AnchorV4DataManager.LIZ.getClass();
                            AnchorV4Repository anchorV4RepositoryLJII = AnchorV4DataManager.LJII(str3);
                            anchorV4RepositoryLJII.LJJIIJ().add(((AbstractFetcher) anchorV4RepositoryLJII.s.getValue()).request(promotionAutoApplyCouponRequestParam).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PromotionAutoApplyCouponResponse, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$applyCouponResult$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(PromotionAutoApplyCouponResponse promotionAutoApplyCouponResponse) throws JSONException {
                                    PromotionAutoApplyCouponResponse promotionAutoApplyCouponResponse2 = promotionAutoApplyCouponResponse;
                                    function22.invoke(promotionAutoApplyCouponResponse2.getToast(), promotionAutoApplyCouponResponse2.getCouponIds());
                                    ECProcessMonitor.LIZ.getClass();
                                    C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/shop/coupon/apply/auto/");
                                    c335990CzaLIZIZ.LIZIZ(TuplesKt.to("toast", promotionAutoApplyCouponResponse2.getToast()), TuplesKt.to("coupon_ids", promotionAutoApplyCouponResponse2.getCouponIds()));
                                    if (promotionAutoApplyCouponResponse2.getStatusCode() == 0) {
                                        c335990CzaLIZIZ.LJI();
                                    } else {
                                        int statusCode = promotionAutoApplyCouponResponse2.getStatusCode();
                                        String statusMsg = promotionAutoApplyCouponResponse2.getStatusMsg();
                                        if (statusMsg == null) {
                                            statusMsg = "";
                                        }
                                        c335990CzaLIZIZ.LJIIIIZZ(statusCode, statusMsg);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 27), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository$applyCouponResult$2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                                    ECProcessMonitor.LIZ.getClass();
                                    ECProcessMonitor.LIZIZ("ec_product_detail", "/aweme/v2/shop/coupon/apply/auto/").LJIIIIZZ(-1, "");
                                    return Unit.INSTANCE;
                                }
                            }, 27)));
                        }
                    } else {
                        this.LIZJ(anchorV4VM, buyMeta, buyNativeParam, iChainMonitor);
                    }
                }
                return Unit.INSTANCE;
            }
        };
        authUtils.getClass();
        AuthUtils.LIZ(fragmentActivity3, promotionSource2, bool, function2);
    }
}
