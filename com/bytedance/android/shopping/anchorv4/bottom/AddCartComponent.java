package com.bytedance.android.shopping.anchorv4.bottom;

import X.C0D0T;
import X.C326810Ckm;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.model.ECAddCartExtraParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartComponent {
    public final View LIZ;
    public final AnchorV4VM LIZIZ;
    public final AddCartMeta LIZJ;

    public AddCartComponent(View theView, AnchorV4VM anchorV4VM, AddCartMeta addCartMeta) {
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(addCartMeta, "addCartMeta");
        this.LIZ = theView;
        this.LIZIZ = anchorV4VM;
        this.LIZJ = addCartMeta;
    }

    public final void LIZ(AddCartMeta addCartMeta, Context context, Function1<? super Integer, Unit> function1) {
        String skuId;
        IECUserTrackerMarketingService marketingService;
        String cpsTrack;
        String skuId2;
        Long productMinPrice;
        Long discountMinPrice;
        Long regularPrice;
        Long subsidyPrice;
        Long subsidyMarketPrice;
        Object obj;
        Object obj2;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c7963.d8736", Boolean.FALSE);
        btmItemBuilder.withView(this.LIZ);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZIZ;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[11];
            pairArr[0] = TuplesKt.to("btm_id", strCreateBtmId);
            pairArr[1] = TuplesKt.to("log_id", this.LIZIZ.vl1().LIZIZ);
            CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
            if (commonMetaBl1 != null) {
                skuId2 = commonMetaBl1.getSkuId();
            } else {
                skuId2 = null;
            }
            pairArr[2] = TuplesKt.to("sku_id", skuId2);
            CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
            if (commonMetaBl12 != null) {
                productMinPrice = commonMetaBl12.getProductMinPrice();
            } else {
                productMinPrice = null;
            }
            pairArr[3] = TuplesKt.to("effective_min_price", productMinPrice);
            CommonMeta commonMetaBl13 = this.LIZIZ.bl1();
            if (commonMetaBl13 != null) {
                discountMinPrice = commonMetaBl13.getDiscountMinPrice();
            } else {
                discountMinPrice = null;
            }
            pairArr[4] = TuplesKt.to("discount_min_price", discountMinPrice);
            CommonMeta commonMetaBl14 = this.LIZIZ.bl1();
            if (commonMetaBl14 != null) {
                regularPrice = commonMetaBl14.getRegularPrice();
            } else {
                regularPrice = null;
            }
            pairArr[5] = TuplesKt.to("regular_price", regularPrice);
            CommonMeta commonMetaBl15 = this.LIZIZ.bl1();
            if (commonMetaBl15 != null) {
                subsidyPrice = commonMetaBl15.getSubsidyPrice();
            } else {
                subsidyPrice = null;
            }
            pairArr[6] = TuplesKt.to("subsidy_price", subsidyPrice);
            CommonMeta commonMetaBl16 = this.LIZIZ.bl1();
            if (commonMetaBl16 != null) {
                subsidyMarketPrice = commonMetaBl16.getSubsidyMarketPrice();
            } else {
                subsidyMarketPrice = null;
            }
            pairArr[7] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
            String str = "0";
            if (addCartMeta.getSetCartGrey()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[8] = TuplesKt.to("cart_button_status", obj);
            if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[9] = TuplesKt.to("is_auth", obj2);
            if (addCartMeta.getWithAddCartGuide()) {
                str = ProfileManager.VERSION;
            }
            pairArr[10] = TuplesKt.to("add_cart_guide_popup_show", str);
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (addCartMeta.getTrackServerMeta() != null) {
                Map<String, Object> trackServerMeta = addCartMeta.getTrackServerMeta();
                Intrinsics.checkNotNull(trackServerMeta);
                mapMutableMapOf.putAll(trackServerMeta);
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
            anchorV4TrackerImplLIZIZ.LIZ("click_add_to_cart", true, "", true, null);
        }
        if (addCartMeta.getSetCartGrey()) {
            UIUtils.displayToast(context, R.string.__res_0x7f1116db);
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_detail"), -4, null, null, null, 14);
            return;
        }
        Integer addCartWithoutCommonskus = addCartMeta.getAddCartWithoutCommonskus();
        if (addCartWithoutCommonskus != null && addCartWithoutCommonskus.intValue() == 1 && addCartMeta.getSkuId() != null) {
            skuId = addCartMeta.getSkuId();
        } else {
            skuId = null;
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECCommonService iECCommonService = (IECCommonService) eCSdk.getService(IECCommonService.class);
        if (iECCommonService != null) {
            String originType = addCartMeta.getOriginType();
            String str2 = "";
            if (originType == null) {
                originType = "";
            }
            String originId = addCartMeta.getOriginId();
            if (originId == null) {
                originId = "";
            }
            String promotionId = addCartMeta.getPromotionId();
            if (promotionId == null) {
                promotionId = "";
            }
            String productId = addCartMeta.getProductId();
            if (productId == null) {
                productId = "";
            }
            String authorId = addCartMeta.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = addCartMeta.getSecAuthorId();
            String liveRoomId = addCartMeta.getLiveRoomId();
            if (liveRoomId == null) {
                liveRoomId = "";
            }
            String shopId = addCartMeta.getShopId();
            if (shopId == null) {
                shopId = "";
            }
            String trackExtra = addCartMeta.getTrackExtra();
            if (trackExtra != null) {
                str2 = trackExtra;
            }
            boolean zIsGroupingBuy = addCartMeta.isGroupingBuy();
            String receiveAddressId = addCartMeta.getReceiveAddressId();
            String marketChannel = addCartMeta.getMarketChannel();
            String pageId = btmSDK.getPageId(PageFinder.via(this.LIZ));
            String bizCampaignType = addCartMeta.getBizCampaignType();
            String channelId = addCartMeta.getChannelId();
            Integer channelType = addCartMeta.getChannelType();
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm("a1.b8094.c7963.d8736");
            PageFinder pageFinderVia = PageFinder.via(this.LIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(new BcmParams());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedTreeMap<String, Object> trackMeta = addCartMeta.getTrackMeta();
            if (trackMeta != null) {
                linkedHashMap.putAll(trackMeta);
            }
            AddCartListener addCartListener = addCartMeta.getAddCartListener();
            ECAddCartExtraParams eCAddCartExtraParams = new ECAddCartExtraParams();
            CommonMeta commonMetaBl17 = this.LIZIZ.bl1();
            if (commonMetaBl17 != null) {
                cpsTrack = commonMetaBl17.getCpsTrack();
            } else {
                cpsTrack = null;
            }
            eCAddCartExtraParams.LIZ = cpsTrack;
            eCAddCartExtraParams.setPageSessionId(this.LIZIZ.c);
            IECCommonService.DefaultImpls.addCartDirectly$default(iECCommonService, context, 101, -1, originType, originId, promotionId, productId, authorId, secAuthorId, liveRoomId, shopId, str2, zIsGroupingBuy, receiveAddressId, marketChannel, false, null, skuId, false, pageId, btmModel, false, null, channelId, channelType, null, null, bizCampaignType, eCAddCartExtraParams, addCartListener, linkedHashMap, null, null, function1, -2040168448, 1, null);
        }
        IVisitUnit iVisitUnit = (IVisitUnit) eCSdk.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.PDP_OUT_ADD_CART.getKey(), new ALambdaS838S0100000_7(addCartMeta, 213));
        }
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("product_detail_add_cart", PostActionType.DO, "product_detail");
        }
    }
}
