package com.bytedance.android.shopping.anchorv4.dto.meta;

import X.C336480D0x;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.shopping.anchorv4.dto.business.BottomRightControl;
import com.bytedance.android.shopping.anchorv4.dto.business.FindSameGoodsStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.SkuSpecInfo;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class CommonMeta implements Serializable {

    @SerializedName("activity_info")
    public final ActivityVO activityInfo;

    @SerializedName("ad_log_extra")
    public final ECAdLogExtra adLogExtra;

    @SerializedName("apply_coupon")
    public final int applyCoupon;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("avl_discount")
    public final String avlDiscount;

    @SerializedName("base_verified_category")
    public final String baseVerifiedCategory;

    @SerializedName("biz_campaign_type")
    public final String bizCampaignType;

    @SerializedName("bolt_param")
    public final ECBoltParam boltParam;

    @SerializedName("bottom_right_control")
    public final BottomRightControl bottomRightControl;

    @SerializedName("brand_verified")
    public final String brandVerified;

    @SerializedName("button_status")
    public final String buttonStatus;

    @SerializedName("buyin_track")
    public final String buyinTrack;

    @SerializedName("c_biz_combo")
    public final String cBizCombo;

    @SerializedName("campaign_type")
    public final String campaignType;

    @SerializedName("card_status")
    public final String cardStatus;

    @SerializedName("carrier_source")
    public final String carrierSource;

    @SerializedName("channel_id")
    public final String channelId;

    @SerializedName("channel_type")
    public final Integer channelType;

    @SerializedName("choose_panel_text")
    public final String choosePanelText;

    @SerializedName("comment_author_id")
    public final String commentAuthorId;

    @SerializedName("comment_enter_from")
    public final int commentEnterFrom;
    public String commentMonitorName;

    @SerializedName("coupon_id")
    public final String couponId;

    @SerializedName("cps_track")
    public final String cpsTrack;

    @SerializedName("delivery_delay_des")
    public final String deliveryDelayDes;

    @SerializedName("deposit_pre_sale_activity")
    public final PromotionDepositPresaleActivity depositPreSaleActivity;

    @SerializedName("discount_min_price")
    public final Long discountMinPrice;

    @SerializedName("ecom_entrance_form")
    public final String eComEntranceForm;

    @SerializedName("ecom_scene_id")
    public final String ecomSceneId;

    @SerializedName("enlarge_standard_size")
    public final Float enlargeStandardSize;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("entrance_info")
    public String entranceInfo;

    @SerializedName("follow_status")
    public final int followStatus;

    @SerializedName("foot_print")
    public final String footPrint;

    @SerializedName("forbid_sku_switch")
    public final String forbidSkuSwitch;

    @SerializedName("from_live")
    public final boolean fromLive;

    @SerializedName("from_video")
    public final boolean fromVideo;

    @SerializedName("full_screen_find_same")
    public final FindSameGoodsStruct fullScreenFindSame;

    @SerializedName("group_id")
    public final String groupId;

    @SerializedName("guess_like_cache_id")
    public final String gulCacheId;
    public int gulVHCount;

    @SerializedName("has_girdle")
    public final Boolean hasGirdle;

    @SerializedName("has_replay")
    public final String hasReplay;

    @SerializedName("hot_sale_sku_id")
    public final String hotSaleSkuId;

    @SerializedName("hot_sale_type")
    public final String hotSaleType;

    @SerializedName("is_authentic_insure")
    public final String isAuthenticInsure;
    public boolean isBottomTipExist;

    @SerializedName("is_collected")
    public final boolean isCollected;

    @SerializedName("is_cross_border_product")
    public final boolean isCrossBorderProduct;
    public boolean isGalleryOpen;
    public boolean isHeadViewScrollToGUL;

    @SerializedName("is_liked")
    public final boolean isLiked;

    @SerializedName("is_luban")
    public final boolean isLuban;
    public boolean isScreenShotPaused;

    @SerializedName("is_virtual")
    public final boolean isVirtual;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("kol_user_tags")
    public final String kolUserTags;

    @SerializedName("label_name")
    public final String labelName;

    @SerializedName("label_name_live")
    public final String labelNameLive;

    @SerializedName("live_room_id")
    public final String liveRoomId;

    @SerializedName("log_data")
    public final String logData;

    @SerializedName("marketing_channel")
    public final String marketingChannel;

    @SerializedName("meta_param")
    public final String metaParam;

    @SerializedName("need_enlarged")
    public final Boolean needEnlarged;

    @SerializedName("normal_sku_id")
    public final String normalSkuId;

    @SerializedName("on_sale")
    public final Boolean onSale;

    @SerializedName("opt_resp_size")
    public final Boolean optRespSize;

    @SerializedName("origin_id")
    public final String originId;

    @SerializedName("origin_type")
    public final String originType;

    @SerializedName("page_id")
    public final String pageId;

    @SerializedName("pay_type")
    public final String payType;

    @SerializedName("pdp_bcm_params")
    public Map<String, ? extends Object> pdpBcmParams;

    @SerializedName("pdp_business_flags")
    public final PDPBusinessFlags pdpBusinessFlags;

    @SerializedName("pdp_lynx_data")
    public JsonObject pdpLynxData;

    @SerializedName("pre_sell_delay_des")
    public final String preSellDelayDes;

    @SerializedName("pre_sell_type")
    public final int preSellType;

    @SerializedName("presell_type")
    public final int presellType;

    @SerializedName("product_biz_identifier")
    public String productBizIdentifier;

    @SerializedName("product_buy_status")
    public final String productBuyStatus;

    @SerializedName("product_comment_data_type")
    public final Integer productCommentDataType;

    @SerializedName("product_deleted")
    public final boolean productDeleted;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("product_is_invalid")
    public final boolean productIsInvalid;

    @SerializedName("product_min_price")
    public final Long productMinPrice;

    @SerializedName("product_type")
    public final int productType;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("promotion_source")
    public final long promotionSource;

    @SerializedName("rebate_id")
    public final String rebateId;

    @SerializedName("regular_price")
    public final Long regularPrice;

    @SerializedName("request_additions")
    public final String requestAdditions;

    @SerializedName("schema_union")
    public final C336480D0x schemaUnion;

    @SerializedName("screen_shot_params")
    public String screenShotParams;

    @SerializedName("screen_shot_photo_schema")
    public String screenShotPhotoSchema;

    @SerializedName("screen_shot_popup_schema")
    public String screenShotPopupSchema;

    @SerializedName("screen_shot_with_qr")
    public String screenShotWithQr;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("search_item_track_params")
    public final SearchItemTrackParams searchItemTrackParams;

    @SerializedName("search_page_params")
    public final Map<String, Object> searchPageParams;

    @SerializedName("search_page_schema")
    public final String searchPageSchema;

    @SerializedName("search_params")
    public final String searchParams;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    @SerializedName("shop_id")
    public final String shopId;

    @SerializedName("show_installment_flag")
    public final boolean showInstallmentFlag;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("sku_spec_info")
    public final List<SkuSpecInfo> skuSpecInfo;

    @SerializedName("source_method")
    public final String sourceMethod;

    @SerializedName("source_page")
    public final String sourcePage;

    @SerializedName("subsidy_market_price")
    public final Long subsidyMarketPrice;

    @SerializedName("subsidy_price")
    public final Long subsidyPrice;

    @SerializedName("supermarket_type")
    public final int supermarketType;

    @SerializedName("tag_guarantee_header")
    public final String tagGuaranteeHeader;

    @SerializedName("third_party")
    public final boolean thirdParty;

    @SerializedName("three_d_log_data")
    public final String threeDLogData;

    @SerializedName("track_extra")
    public final String trackExtra;

    @SerializedName("transition_tracker_data")
    public final String transitionTrackerData;

    @SerializedName("transmissible_json")
    public final String transmissibleJson;

    @SerializedName("user_addr_id")
    public final String userAddrId;

    @SerializedName("v3_events_additions")
    public final String v3EventsAdditions;

    @SerializedName("which_account")
    public final String whichAccount;

    @SerializedName("with_sku")
    public final String withSku;

    @SerializedName("with_video")
    public final String withVideo;

    public final ActivityVO getActivityInfo() {
        return this.activityInfo;
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAvlDiscount() {
        return this.avlDiscount;
    }

    public final String getBaseVerifiedCategory() {
        return this.baseVerifiedCategory;
    }

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final BottomRightControl getBottomRightControl() {
        return this.bottomRightControl;
    }

    public final String getBrandVerified() {
        return this.brandVerified;
    }

    public final String getButtonStatus() {
        return this.buttonStatus;
    }

    public final String getBuyinTrack() {
        return this.buyinTrack;
    }

    public final String getCBizCombo() {
        return this.cBizCombo;
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getCardStatus() {
        return this.cardStatus;
    }

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getChoosePanelText() {
        return this.choosePanelText;
    }

    public final String getCommentAuthorId() {
        return this.commentAuthorId;
    }

    public final int getCommentEnterFrom() {
        return this.commentEnterFrom;
    }

    public final String getCommentMonitorName() {
        return this.commentMonitorName;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public final String getDeliveryDelayDes() {
        return this.deliveryDelayDes;
    }

    public final PromotionDepositPresaleActivity getDepositPreSaleActivity() {
        return this.depositPreSaleActivity;
    }

    public final Long getDiscountMinPrice() {
        return this.discountMinPrice;
    }

    public final String getEComEntranceForm() {
        return this.eComEntranceForm;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final Float getEnlargeStandardSize() {
        return this.enlargeStandardSize;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getFootPrint() {
        return this.footPrint;
    }

    public final String getForbidSkuSwitch() {
        return this.forbidSkuSwitch;
    }

    public final boolean getFromLive() {
        return this.fromLive;
    }

    public final boolean getFromVideo() {
        return this.fromVideo;
    }

    public final FindSameGoodsStruct getFullScreenFindSame() {
        return this.fullScreenFindSame;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGulCacheId() {
        return this.gulCacheId;
    }

    public final int getGulVHCount() {
        return this.gulVHCount;
    }

    public final Boolean getHasGirdle() {
        return this.hasGirdle;
    }

    public final String getHasReplay() {
        return this.hasReplay;
    }

    public final String getHotSaleSkuId() {
        return this.hotSaleSkuId;
    }

    public final String getHotSaleType() {
        return this.hotSaleType;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getKolUserTags() {
        return this.kolUserTags;
    }

    public final String getLabelName() {
        return this.labelName;
    }

    public final String getLabelNameLive() {
        return this.labelNameLive;
    }

    public final String getLiveRoomId() {
        return this.liveRoomId;
    }

    public final String getLogData() {
        return this.logData;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final Boolean getNeedEnlarged() {
        return this.needEnlarged;
    }

    public final String getNormalSkuId() {
        return this.normalSkuId;
    }

    public final Boolean getOnSale() {
        return this.onSale;
    }

    public final Boolean getOptRespSize() {
        return this.optRespSize;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPayType() {
        return this.payType;
    }

    public final Map<String, Object> getPdpBcmParams() {
        return this.pdpBcmParams;
    }

    public final PDPBusinessFlags getPdpBusinessFlags() {
        return this.pdpBusinessFlags;
    }

    public final JsonObject getPdpLynxData() {
        return this.pdpLynxData;
    }

    public final String getPreSellDelayDes() {
        return this.preSellDelayDes;
    }

    public final int getPreSellType() {
        return this.preSellType;
    }

    public final int getPresellType() {
        return this.presellType;
    }

    public final String getProductBizIdentifier() {
        return this.productBizIdentifier;
    }

    public final String getProductBuyStatus() {
        return this.productBuyStatus;
    }

    public final Integer getProductCommentDataType() {
        return this.productCommentDataType;
    }

    public final boolean getProductDeleted() {
        return this.productDeleted;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final boolean getProductIsInvalid() {
        return this.productIsInvalid;
    }

    public final Long getProductMinPrice() {
        return this.productMinPrice;
    }

    public final int getProductType() {
        return this.productType;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getRebateId() {
        return this.rebateId;
    }

    public final Long getRegularPrice() {
        return this.regularPrice;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final C336480D0x getSchemaUnion() {
        return this.schemaUnion;
    }

    public final String getScreenShotParams() {
        return this.screenShotParams;
    }

    public final String getScreenShotPhotoSchema() {
        return this.screenShotPhotoSchema;
    }

    public final String getScreenShotPopupSchema() {
        return this.screenShotPopupSchema;
    }

    public final String getScreenShotWithQr() {
        return this.screenShotWithQr;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final SearchItemTrackParams getSearchItemTrackParams() {
        return this.searchItemTrackParams;
    }

    public final Map<String, Object> getSearchPageParams() {
        return this.searchPageParams;
    }

    public final String getSearchPageSchema() {
        return this.searchPageSchema;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowInstallmentFlag() {
        return this.showInstallmentFlag;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final List<SkuSpecInfo> getSkuSpecInfo() {
        return this.skuSpecInfo;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Long getSubsidyMarketPrice() {
        return this.subsidyMarketPrice;
    }

    public final Long getSubsidyPrice() {
        return this.subsidyPrice;
    }

    public final int getSupermarketType() {
        return this.supermarketType;
    }

    public final String getTagGuaranteeHeader() {
        return this.tagGuaranteeHeader;
    }

    public final boolean getThirdParty() {
        return this.thirdParty;
    }

    public final String getThreeDLogData() {
        return this.threeDLogData;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final String getTransitionTrackerData() {
        return this.transitionTrackerData;
    }

    public final String getTransmissibleJson() {
        return this.transmissibleJson;
    }

    public final String getUserAddrId() {
        return this.userAddrId;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final String getWithSku() {
        return this.withSku;
    }

    public final String getWithVideo() {
        return this.withVideo;
    }

    public final String isAuthenticInsure() {
        return this.isAuthenticInsure;
    }

    public final boolean isBottomTipExist() {
        return this.isBottomTipExist;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isCrossBorderProduct() {
        return this.isCrossBorderProduct;
    }

    public final boolean isGalleryOpen() {
        return this.isGalleryOpen;
    }

    public final boolean isHeadViewScrollToGUL() {
        return this.isHeadViewScrollToGUL;
    }

    public final boolean isLiked() {
        return this.isLiked;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isScreenShotPaused() {
        return this.isScreenShotPaused;
    }

    public final boolean isVirtual() {
        return this.isVirtual;
    }

    public CommonMeta(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z3, long j, String str15, String str16, String str17, String str18, String str19, boolean z4, boolean z5, String str20, String str21, String str22, String str23, boolean z6, int i, int i2, String str24, String str25, String str26, PromotionDepositPresaleActivity promotionDepositPresaleActivity, String str27, String str28, String str29, String str30, String str31, boolean z7, String str32, String str33, String str34, String str35, int i3, int i4, Long l, Long l2, String str36, boolean z8, String str37, String str38, Long l3, Long l4, Long l5, String str39, String str40, String str41, String str42, String str43, String str44, int i5, String str45, String str46, String str47, boolean z9, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str48, String str49, String str50, String str51, String str52, String str53, boolean z10, int i6, String str54, Boolean bool, Float f, String forbidSkuSwitch, String str55, String str56, FindSameGoodsStruct findSameGoodsStruct, int i7, List<SkuSpecInfo> list, BottomRightControl bottomRightControl, String str57, String str58, String str59, ActivityVO activityVO, PDPBusinessFlags pDPBusinessFlags, String str60, String str61, Integer num, String str62, String str63, String str64, String str65, String str66, Map<String, ? extends Object> map, Integer num2, JsonObject jsonObject, SearchItemTrackParams searchItemTrackParams, String str67, boolean z11, Map<String, ? extends Object> map2, String str68, String str69, C336480D0x c336480D0x, Boolean bool2, String str70, Boolean bool3, Boolean bool4) {
        Intrinsics.checkNotNullParameter(forbidSkuSwitch, "forbidSkuSwitch");
        this.transmissibleJson = str;
        this.sourcePage = str2;
        this.enterMethod = str3;
        this.entranceInfo = str4;
        this.metaParam = str5;
        this.v3EventsAdditions = str6;
        this.eComEntranceForm = str7;
        this.fromLive = z;
        this.fromVideo = z2;
        this.searchId = str8;
        this.searchParams = str9;
        this.sourceMethod = str10;
        this.normalSkuId = str11;
        this.carrierSource = str12;
        this.productId = str13;
        this.promotionId = str14;
        this.thirdParty = z3;
        this.promotionSource = j;
        this.shopId = str15;
        this.groupId = str16;
        this.originType = str17;
        this.originId = str18;
        this.brandVerified = str19;
        this.isCrossBorderProduct = z4;
        this.isLiked = z5;
        this.isAuthenticInsure = str20;
        this.hasReplay = str21;
        this.withVideo = str22;
        this.threeDLogData = str23;
        this.isVirtual = z6;
        this.applyCoupon = i;
        this.preSellType = i2;
        this.preSellDelayDes = str24;
        this.deliveryDelayDes = str25;
        this.logData = str26;
        this.depositPreSaleActivity = promotionDepositPresaleActivity;
        this.rebateId = str27;
        this.withSku = str28;
        this.campaignType = str29;
        this.avlDiscount = str30;
        this.couponId = str31;
        this.showInstallmentFlag = z7;
        this.baseVerifiedCategory = str32;
        this.cardStatus = str33;
        this.requestAdditions = str34;
        this.payType = str35;
        this.presellType = i3;
        this.productType = i4;
        this.discountMinPrice = l;
        this.productMinPrice = l2;
        this.choosePanelText = str36;
        this.productDeleted = z8;
        this.hotSaleType = str37;
        this.hotSaleSkuId = str38;
        this.regularPrice = l3;
        this.subsidyPrice = l4;
        this.subsidyMarketPrice = l5;
        this.skuId = str39;
        this.gulCacheId = str40;
        this.liveRoomId = str41;
        this.itemId = str42;
        this.authorId = str43;
        this.secAuthorId = str44;
        this.followStatus = i5;
        this.whichAccount = str45;
        this.kolUserTags = str46;
        this.commentAuthorId = str47;
        this.isLuban = z9;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.pageId = str48;
        this.trackExtra = str49;
        this.labelNameLive = str50;
        this.labelName = str51;
        this.marketingChannel = str52;
        this.userAddrId = str53;
        this.productIsInvalid = z10;
        this.commentEnterFrom = i6;
        this.buttonStatus = str54;
        this.needEnlarged = bool;
        this.enlargeStandardSize = f;
        this.forbidSkuSwitch = forbidSkuSwitch;
        this.transitionTrackerData = str55;
        this.screenShotPopupSchema = str56;
        this.fullScreenFindSame = findSameGoodsStruct;
        this.supermarketType = i7;
        this.skuSpecInfo = list;
        this.bottomRightControl = bottomRightControl;
        this.productBuyStatus = str57;
        this.screenShotParams = str58;
        this.screenShotWithQr = str59;
        this.activityInfo = activityVO;
        this.pdpBusinessFlags = pDPBusinessFlags;
        this.tagGuaranteeHeader = str60;
        this.channelId = str61;
        this.channelType = num;
        this.cpsTrack = str62;
        this.cBizCombo = str63;
        this.buyinTrack = str64;
        this.ecomSceneId = str65;
        this.searchPageSchema = str66;
        this.searchPageParams = map;
        this.productCommentDataType = num2;
        this.pdpLynxData = jsonObject;
        this.searchItemTrackParams = searchItemTrackParams;
        this.bizCampaignType = str67;
        this.isCollected = z11;
        this.pdpBcmParams = map2;
        this.screenShotPhotoSchema = str68;
        this.productBizIdentifier = str69;
        this.schemaUnion = c336480D0x;
        this.hasGirdle = bool2;
        this.footPrint = str70;
        this.onSale = bool3;
        this.optRespSize = bool4;
        this.commentMonitorName = "";
    }

    public final boolean getEnablePDPOptimize() {
        Integer enablePDPOptimize;
        PDPBusinessFlags pDPBusinessFlags = this.pdpBusinessFlags;
        boolean z = false;
        if (pDPBusinessFlags != null && (enablePDPOptimize = pDPBusinessFlags.getEnablePDPOptimize()) != null && enablePDPOptimize.intValue() == 0) {
            z = true;
        }
        return !z;
    }

    public final String getLastEcomSceneId() {
        boolean z;
        List listSplit$default;
        String str = this.ecomSceneId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null)) == null || listSplit$default.isEmpty()) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, listSplit$default.size() - 1);
    }

    public CommonMeta() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, false, 0L, null, null, "", "", null, false, false, null, null, null, null, false, 0, 0, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, 0, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, false, null, null, "", null, null, null, null, null, false, 0, "", Boolean.FALSE, null, "0", null, null, null, 0, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null);
    }

    public final void setBottomTipExist(boolean z) {
        this.isBottomTipExist = z;
    }

    public final void setCommentMonitorName(String str) {
        this.commentMonitorName = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setGalleryOpen(boolean z) {
        this.isGalleryOpen = z;
    }

    public final void setGulVHCount(int i) {
        this.gulVHCount = i;
    }

    public final void setHeadViewScrollToGUL(boolean z) {
        this.isHeadViewScrollToGUL = z;
    }

    public final void setPdpBcmParams(Map<String, ? extends Object> map) {
        this.pdpBcmParams = map;
    }

    public final void setPdpLynxData(JsonObject jsonObject) {
        this.pdpLynxData = jsonObject;
    }

    public final void setProductBizIdentifier(String str) {
        this.productBizIdentifier = str;
    }

    public final void setScreenShotParams(String str) {
        this.screenShotParams = str;
    }

    public final void setScreenShotPaused(boolean z) {
        this.isScreenShotPaused = z;
    }

    public final void setScreenShotPhotoSchema(String str) {
        this.screenShotPhotoSchema = str;
    }

    public final void setScreenShotPopupSchema(String str) {
        this.screenShotPopupSchema = str;
    }

    public final void setScreenShotWithQr(String str) {
        this.screenShotWithQr = str;
    }
}
