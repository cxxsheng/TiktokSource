package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuMeta implements Serializable {
    public ECAdLogExtra adLogExtra;
    public AddCartMeta addCartMeta;
    public int applyCoupon;
    public String applyCouponIds;
    public String authorId;
    public String avlDiscount;
    public String baseVerifiedCategory;

    @SerializedName("biz_campaign_type")
    public final String bizCampaignType;
    public ECBoltParam boltParam;
    public String brandVerified;
    public String campaignType;
    public String cardStatus;

    @SerializedName("cash_rebate")
    public final String cashRebate;

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("channel_type")
    public Integer channelType;
    public String couponId;

    @SerializedName("cps_track")
    public String cpsTrack;

    @SerializedName("custom_buy_order_url")
    public final String customBuyOrderUrl;

    @SerializedName("default_spec_ids")
    public List<String> defaultSpecIds;
    public String deliveryDelayDes;
    public PromotionDepositPresaleActivity depositPreSaleActivity;
    public String eComEntranceFrom;
    public String enterFrom;
    public String enterMethod;
    public String entranceInfo;

    @SerializedName("first_image")
    public final ECUrlModel firstImage;
    public int followStatus;
    public boolean fromLive;
    public boolean fromVideo;

    @SerializedName("goods_type")
    public final String goodsType;

    @SerializedName("group_buy_order_url")
    public final String groupBuyOrderUrl;
    public String groupId;
    public String hasReplay;

    @SerializedName("has_sec_activity")
    public final boolean hasSecActivity;
    public String hotSaleSkuId;
    public String hotSaleType;
    public String isAuthenticInsure;
    public boolean isCrossBorderProduct;
    public boolean isLuban;
    public boolean isVirtual;
    public String itemId;
    public String kolUserTags;
    public String labelName;
    public String labelNameLive;
    public String liveRoomId;
    public String logData;
    public String marketingChannel;
    public String metaParam;

    @SerializedName("ngroup_buy_token")
    public final String nGroupBuyToken;

    @SerializedName("order_url")
    public final String orderUrl;
    public String originId;
    public String originType;
    public String pageId;
    public String passThroughEventData;
    public String preSellDelayDes;
    public int preSellType;
    public String productId;

    @SerializedName("product_type_verified")
    public final String productTypeVerified;
    public String promotionId;
    public long promotionSource;
    public String rebateId;

    @SerializedName("receive_address_id")
    public final String receiveAddressId;

    @SerializedName("recommend_info")
    public final String recommendInfo;
    public String requestAdditions;

    @SerializedName("scroll_to_dou_installment")
    public final boolean scrollToDouInstallment;

    @SerializedName("sec_activity_begin_time")
    public final long secActivityBeginTime;

    @SerializedName("sec_activity_end_time")
    public final long secActivityEndTime;

    @SerializedName("sec_activity_server_time")
    public final long secActivityServerTime;
    public String secAuthorId;

    @SerializedName("selected_car_id")
    public final String selectedCarId;

    @SerializedName("set_cart_gray")
    public final boolean setCartGray;
    public String shopId;
    public boolean showInstallmentFlag;

    @SerializedName("sku_add_cart_action")
    public final Map<?, ?> skuAddCartAction;

    @SerializedName("sku_buy_action")
    public final Map<?, ?> skuBuyAction;

    @SerializedName("sku_custombuy_action")
    public final Map<?, ?> skuCustomBuyAction;

    @SerializedName("sku_groupbuy_action")
    public final Map<?, ?> skuGroupBuyAction;
    public String sourcePage;
    public boolean thirdParty;
    public String threeDLogData;
    public String trackExtra;

    @SerializedName("track_meta")
    public final LinkedTreeMap<String, Object> trackMeta;
    public String transmissibleJson;
    public String v3EventsAdditions;
    public String whichAccount;
    public String withSku;
    public String withVideo;

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final AddCartMeta getAddCartMeta() {
        return this.addCartMeta;
    }

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final String getApplyCouponIds() {
        return this.applyCouponIds;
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

    public final String getBrandVerified() {
        return this.brandVerified;
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getCardStatus() {
        return this.cardStatus;
    }

    public final String getCashRebate() {
        return this.cashRebate;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public final String getCustomBuyOrderUrl() {
        return this.customBuyOrderUrl;
    }

    public final List<String> getDefaultSpecIds() {
        return this.defaultSpecIds;
    }

    public final String getDeliveryDelayDes() {
        return this.deliveryDelayDes;
    }

    public final PromotionDepositPresaleActivity getDepositPreSaleActivity() {
        return this.depositPreSaleActivity;
    }

    public final String getEComEntranceFrom() {
        return this.eComEntranceFrom;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final ECUrlModel getFirstImage() {
        return this.firstImage;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final boolean getFromLive() {
        return this.fromLive;
    }

    public final boolean getFromVideo() {
        return this.fromVideo;
    }

    public final String getGoodsType() {
        return this.goodsType;
    }

    public final String getGroupBuyOrderUrl() {
        return this.groupBuyOrderUrl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getHasReplay() {
        return this.hasReplay;
    }

    public final boolean getHasSecActivity() {
        return this.hasSecActivity;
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

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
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

    public final String getPassThroughEventData() {
        return this.passThroughEventData;
    }

    public final String getPreSellDelayDes() {
        return this.preSellDelayDes;
    }

    public final int getPreSellType() {
        return this.preSellType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductTypeVerified() {
        return this.productTypeVerified;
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

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final boolean getScrollToDouInstallment() {
        return this.scrollToDouInstallment;
    }

    public final long getSecActivityBeginTime() {
        return this.secActivityBeginTime;
    }

    public final long getSecActivityEndTime() {
        return this.secActivityEndTime;
    }

    public final long getSecActivityServerTime() {
        return this.secActivityServerTime;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSelectedCarId() {
        return this.selectedCarId;
    }

    public final boolean getSetCartGray() {
        return this.setCartGray;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowInstallmentFlag() {
        return this.showInstallmentFlag;
    }

    public final Map<?, ?> getSkuAddCartAction() {
        return this.skuAddCartAction;
    }

    public final Map<?, ?> getSkuBuyAction() {
        return this.skuBuyAction;
    }

    public final Map<?, ?> getSkuCustomBuyAction() {
        return this.skuCustomBuyAction;
    }

    public final Map<?, ?> getSkuGroupBuyAction() {
        return this.skuGroupBuyAction;
    }

    public final String getSourcePage() {
        return this.sourcePage;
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

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public final String getTransmissibleJson() {
        return this.transmissibleJson;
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

    public final boolean isCrossBorderProduct() {
        return this.isCrossBorderProduct;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isVirtual() {
        return this.isVirtual;
    }

    public SkuMeta(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, boolean z3, String str14, String str15, String str16, String str17, String str18, int i, String str19, String str20, String str21, PromotionDepositPresaleActivity promotionDepositPresaleActivity, String str22, String str23, String str24, String str25, String str26, boolean z4, String str27, boolean z5, boolean z6, String str28, String str29, long j, String str30, String str31, int i2, String str32, String str33, String str34, String str35, AddCartMeta addCartMeta, String str36, String str37, String str38, String str39, int i3, String str40, String str41, boolean z7, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str42, String str43, String str44, String str45, String str46, ECUrlModel eCUrlModel, boolean z8, String str47, LinkedTreeMap<String, Object> linkedTreeMap, String str48, String str49, String str50, String str51, String str52, String str53, boolean z9, long j2, long j3, long j4, boolean z10, String str54, String str55, Integer num, String str56, List<String> list, String str57, String str58, Map<?, ?> map, Map<?, ?> map2, Map<?, ?> map3, Map<?, ?> map4) {
        this.transmissibleJson = str;
        this.sourcePage = str2;
        this.enterMethod = str3;
        this.entranceInfo = str4;
        this.metaParam = str5;
        this.v3EventsAdditions = str6;
        this.eComEntranceFrom = str7;
        this.fromLive = z;
        this.fromVideo = z2;
        this.passThroughEventData = str8;
        this.enterFrom = str9;
        this.groupId = str10;
        this.originType = str11;
        this.originId = str12;
        this.brandVerified = str13;
        this.isCrossBorderProduct = z3;
        this.goodsType = str14;
        this.isAuthenticInsure = str15;
        this.hasReplay = str16;
        this.withVideo = str17;
        this.threeDLogData = str18;
        this.preSellType = i;
        this.preSellDelayDes = str19;
        this.deliveryDelayDes = str20;
        this.logData = str21;
        this.depositPreSaleActivity = promotionDepositPresaleActivity;
        this.rebateId = str22;
        this.avlDiscount = str23;
        this.couponId = str24;
        this.withSku = str25;
        this.campaignType = str26;
        this.showInstallmentFlag = z4;
        this.requestAdditions = str27;
        this.thirdParty = z5;
        this.isVirtual = z6;
        this.productId = str28;
        this.promotionId = str29;
        this.promotionSource = j;
        this.shopId = str30;
        this.applyCouponIds = str31;
        this.applyCoupon = i2;
        this.baseVerifiedCategory = str32;
        this.cardStatus = str33;
        this.hotSaleType = str34;
        this.hotSaleSkuId = str35;
        this.addCartMeta = addCartMeta;
        this.liveRoomId = str36;
        this.itemId = str37;
        this.authorId = str38;
        this.secAuthorId = str39;
        this.followStatus = i3;
        this.whichAccount = str40;
        this.kolUserTags = str41;
        this.isLuban = z7;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.pageId = str42;
        this.labelNameLive = str43;
        this.labelName = str44;
        this.trackExtra = str45;
        this.marketingChannel = str46;
        this.firstImage = eCUrlModel;
        this.setCartGray = z8;
        this.productTypeVerified = str47;
        this.trackMeta = linkedTreeMap;
        this.recommendInfo = str48;
        this.receiveAddressId = str49;
        this.cashRebate = str50;
        this.orderUrl = str51;
        this.groupBuyOrderUrl = str52;
        this.customBuyOrderUrl = str53;
        this.hasSecActivity = z9;
        this.secActivityBeginTime = j2;
        this.secActivityEndTime = j3;
        this.secActivityServerTime = j4;
        this.scrollToDouInstallment = z10;
        this.selectedCarId = str54;
        this.channelId = str55;
        this.channelType = num;
        this.cpsTrack = str56;
        this.defaultSpecIds = list;
        this.bizCampaignType = str57;
        this.nGroupBuyToken = str58;
        this.skuAddCartAction = map;
        this.skuGroupBuyAction = map2;
        this.skuCustomBuyAction = map3;
        this.skuBuyAction = map4;
    }

    public SkuMeta() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, false, null, false, false, null, null, 0L, null, null, 0, null, null, null, null, null, null, null, null, null, 0, null, null, false, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, 0L, 0L, 0L, false, null, null, 0, null, null, null, null, null, null, null, null);
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setAddCartMeta(AddCartMeta addCartMeta) {
        this.addCartMeta = addCartMeta;
    }

    public final void setApplyCoupon(int i) {
        this.applyCoupon = i;
    }

    public final void setApplyCouponIds(String str) {
        this.applyCouponIds = str;
    }

    public final void setAuthenticInsure(String str) {
        this.isAuthenticInsure = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAvlDiscount(String str) {
        this.avlDiscount = str;
    }

    public final void setBaseVerifiedCategory(String str) {
        this.baseVerifiedCategory = str;
    }

    public final void setBoltParam(ECBoltParam eCBoltParam) {
        this.boltParam = eCBoltParam;
    }

    public final void setBrandVerified(String str) {
        this.brandVerified = str;
    }

    public final void setCampaignType(String str) {
        this.campaignType = str;
    }

    public final void setCardStatus(String str) {
        this.cardStatus = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public final void setCpsTrack(String str) {
        this.cpsTrack = str;
    }

    public final void setCrossBorderProduct(boolean z) {
        this.isCrossBorderProduct = z;
    }

    public final void setDefaultSpecIds(List<String> list) {
        this.defaultSpecIds = list;
    }

    public final void setDeliveryDelayDes(String str) {
        this.deliveryDelayDes = str;
    }

    public final void setDepositPreSaleActivity(PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        this.depositPreSaleActivity = promotionDepositPresaleActivity;
    }

    public final void setEComEntranceFrom(String str) {
        this.eComEntranceFrom = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setFromLive(boolean z) {
        this.fromLive = z;
    }

    public final void setFromVideo(boolean z) {
        this.fromVideo = z;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasReplay(String str) {
        this.hasReplay = str;
    }

    public final void setHotSaleSkuId(String str) {
        this.hotSaleSkuId = str;
    }

    public final void setHotSaleType(String str) {
        this.hotSaleType = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setKolUserTags(String str) {
        this.kolUserTags = str;
    }

    public final void setLabelName(String str) {
        this.labelName = str;
    }

    public final void setLabelNameLive(String str) {
        this.labelNameLive = str;
    }

    public final void setLiveRoomId(String str) {
        this.liveRoomId = str;
    }

    public final void setLogData(String str) {
        this.logData = str;
    }

    public final void setLuban(boolean z) {
        this.isLuban = z;
    }

    public final void setMarketingChannel(String str) {
        this.marketingChannel = str;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setOriginId(String str) {
        this.originId = str;
    }

    public final void setOriginType(String str) {
        this.originType = str;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setPassThroughEventData(String str) {
        this.passThroughEventData = str;
    }

    public final void setPreSellDelayDes(String str) {
        this.preSellDelayDes = str;
    }

    public final void setPreSellType(int i) {
        this.preSellType = i;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setRebateId(String str) {
        this.rebateId = str;
    }

    public final void setRequestAdditions(String str) {
        this.requestAdditions = str;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShowInstallmentFlag(boolean z) {
        this.showInstallmentFlag = z;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public final void setThirdParty(boolean z) {
        this.thirdParty = z;
    }

    public final void setThreeDLogData(String str) {
        this.threeDLogData = str;
    }

    public final void setTrackExtra(String str) {
        this.trackExtra = str;
    }

    public final void setTransmissibleJson(String str) {
        this.transmissibleJson = str;
    }

    public final void setV3EventsAdditions(String str) {
        this.v3EventsAdditions = str;
    }

    public final void setVirtual(boolean z) {
        this.isVirtual = z;
    }

    public final void setWhichAccount(String str) {
        this.whichAccount = str;
    }

    public final void setWithSku(String str) {
        this.withSku = str;
    }

    public final void setWithVideo(String str) {
        this.withVideo = str;
    }

    public final SkuMeta fillCommonMeta(CommonMeta commonMeta) {
        String transmissibleJson;
        String sourcePage;
        String enterMethod;
        String entranceInfo;
        String metaParam;
        String v3EventsAdditions;
        String eComEntranceForm;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String transitionTrackerData;
        String marketingChannel;
        String requestAdditions;
        String strOptString;
        String groupId;
        String originType;
        String originId;
        String brandVerified;
        Boolean boolValueOf3;
        String strIsAuthenticInsure;
        String hasReplay;
        String withVideo;
        String threeDLogData;
        Integer numValueOf;
        String preSellDelayDes;
        String deliveryDelayDes;
        String logData;
        PromotionDepositPresaleActivity depositPreSaleActivity;
        String rebateId;
        String avlDiscount;
        String couponId;
        String withSku;
        String campaignType;
        Boolean boolValueOf4;
        String requestAdditions2;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        String productId;
        String promotionId;
        Long lValueOf;
        String shopId;
        Integer numValueOf2;
        String baseVerifiedCategory;
        String cardStatus;
        String hotSaleType;
        String hotSaleSkuId;
        String liveRoomId;
        String itemId;
        String authorId;
        String secAuthorId;
        Integer numValueOf3;
        String whichAccount;
        String kolUserTags;
        Boolean boolValueOf7;
        ECAdLogExtra adLogExtra;
        ECBoltParam boltParam;
        String pageId;
        String trackExtra;
        String labelNameLive;
        String labelName;
        String channelId;
        Integer channelType;
        String cpsTrack = null;
        if (commonMeta != null) {
            transmissibleJson = commonMeta.getTransmissibleJson();
        } else {
            transmissibleJson = null;
        }
        this.transmissibleJson = transmissibleJson;
        if (commonMeta != null) {
            sourcePage = commonMeta.getSourcePage();
        } else {
            sourcePage = null;
        }
        this.sourcePage = sourcePage;
        if (commonMeta != null) {
            enterMethod = commonMeta.getEnterMethod();
        } else {
            enterMethod = null;
        }
        this.enterMethod = enterMethod;
        if (commonMeta == null || (entranceInfo = commonMeta.getEntranceInfo()) == null) {
            entranceInfo = "";
        }
        this.entranceInfo = entranceInfo;
        if (commonMeta != null) {
            metaParam = commonMeta.getMetaParam();
        } else {
            metaParam = null;
        }
        this.metaParam = metaParam;
        if (commonMeta != null) {
            v3EventsAdditions = commonMeta.getV3EventsAdditions();
        } else {
            v3EventsAdditions = null;
        }
        this.v3EventsAdditions = v3EventsAdditions;
        if (commonMeta != null) {
            eComEntranceForm = commonMeta.getEComEntranceForm();
        } else {
            eComEntranceForm = null;
        }
        this.eComEntranceFrom = eComEntranceForm;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.getFromLive());
        } else {
            boolValueOf = null;
        }
        this.fromLive = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta != null) {
            boolValueOf2 = Boolean.valueOf(commonMeta.getFromVideo());
        } else {
            boolValueOf2 = null;
        }
        this.fromVideo = C337620D5h.LJIIIIZZ(boolValueOf2);
        if (commonMeta != null) {
            transitionTrackerData = commonMeta.getTransitionTrackerData();
        } else {
            transitionTrackerData = null;
        }
        this.passThroughEventData = transitionTrackerData;
        if (commonMeta != null) {
            marketingChannel = commonMeta.getMarketingChannel();
        } else {
            marketingChannel = null;
        }
        this.marketingChannel = marketingChannel;
        if (commonMeta != null) {
            requestAdditions = commonMeta.getRequestAdditions();
        } else {
            requestAdditions = null;
        }
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(requestAdditions);
        if (jSONObjectLJIJI != null) {
            strOptString = jSONObjectLJIJI.optString("enter_from");
        } else {
            strOptString = null;
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strOptString);
        if (strTakeIfNotEmpty == null) {
            if (commonMeta != null) {
                strTakeIfNotEmpty = commonMeta.getSourcePage();
            } else {
                strTakeIfNotEmpty = null;
            }
        }
        this.enterFrom = strTakeIfNotEmpty;
        if (commonMeta != null) {
            groupId = commonMeta.getGroupId();
        } else {
            groupId = null;
        }
        this.groupId = groupId;
        if (commonMeta != null) {
            originType = commonMeta.getOriginType();
        } else {
            originType = null;
        }
        this.originType = originType;
        if (commonMeta != null) {
            originId = commonMeta.getOriginId();
        } else {
            originId = null;
        }
        this.originId = originId;
        if (commonMeta != null) {
            brandVerified = commonMeta.getBrandVerified();
        } else {
            brandVerified = null;
        }
        this.brandVerified = brandVerified;
        if (commonMeta != null) {
            boolValueOf3 = Boolean.valueOf(commonMeta.isCrossBorderProduct());
        } else {
            boolValueOf3 = null;
        }
        this.isCrossBorderProduct = C337620D5h.LJIIIIZZ(boolValueOf3);
        if (commonMeta != null) {
            strIsAuthenticInsure = commonMeta.isAuthenticInsure();
        } else {
            strIsAuthenticInsure = null;
        }
        this.isAuthenticInsure = strIsAuthenticInsure;
        if (commonMeta != null) {
            hasReplay = commonMeta.getHasReplay();
        } else {
            hasReplay = null;
        }
        this.hasReplay = hasReplay;
        if (commonMeta != null) {
            withVideo = commonMeta.getWithVideo();
        } else {
            withVideo = null;
        }
        this.withVideo = withVideo;
        if (commonMeta != null) {
            threeDLogData = commonMeta.getThreeDLogData();
        } else {
            threeDLogData = null;
        }
        this.threeDLogData = threeDLogData;
        if (commonMeta != null) {
            numValueOf = Integer.valueOf(commonMeta.getPreSellType());
        } else {
            numValueOf = null;
        }
        this.preSellType = C337620D5h.LJI(numValueOf);
        if (commonMeta != null) {
            preSellDelayDes = commonMeta.getPreSellDelayDes();
        } else {
            preSellDelayDes = null;
        }
        this.preSellDelayDes = preSellDelayDes;
        if (commonMeta != null) {
            deliveryDelayDes = commonMeta.getDeliveryDelayDes();
        } else {
            deliveryDelayDes = null;
        }
        this.deliveryDelayDes = deliveryDelayDes;
        if (commonMeta != null) {
            logData = commonMeta.getLogData();
        } else {
            logData = null;
        }
        this.logData = logData;
        if (commonMeta != null) {
            depositPreSaleActivity = commonMeta.getDepositPreSaleActivity();
        } else {
            depositPreSaleActivity = null;
        }
        this.depositPreSaleActivity = depositPreSaleActivity;
        if (commonMeta != null) {
            rebateId = commonMeta.getRebateId();
        } else {
            rebateId = null;
        }
        this.rebateId = rebateId;
        if (commonMeta != null) {
            avlDiscount = commonMeta.getAvlDiscount();
        } else {
            avlDiscount = null;
        }
        this.avlDiscount = avlDiscount;
        if (commonMeta != null) {
            couponId = commonMeta.getCouponId();
        } else {
            couponId = null;
        }
        this.couponId = couponId;
        if (commonMeta != null) {
            withSku = commonMeta.getWithSku();
        } else {
            withSku = null;
        }
        this.withSku = withSku;
        if (commonMeta != null) {
            campaignType = commonMeta.getCampaignType();
        } else {
            campaignType = null;
        }
        this.campaignType = campaignType;
        if (commonMeta != null) {
            boolValueOf4 = Boolean.valueOf(commonMeta.getShowInstallmentFlag());
        } else {
            boolValueOf4 = null;
        }
        this.showInstallmentFlag = C337620D5h.LJIIIIZZ(boolValueOf4);
        if (commonMeta != null) {
            requestAdditions2 = commonMeta.getRequestAdditions();
        } else {
            requestAdditions2 = null;
        }
        this.requestAdditions = requestAdditions2;
        if (commonMeta != null) {
            boolValueOf5 = Boolean.valueOf(commonMeta.getThirdParty());
        } else {
            boolValueOf5 = null;
        }
        this.thirdParty = C337620D5h.LJIIIIZZ(boolValueOf5);
        if (commonMeta != null) {
            boolValueOf6 = Boolean.valueOf(commonMeta.isVirtual());
        } else {
            boolValueOf6 = null;
        }
        this.isVirtual = C337620D5h.LJIIIIZZ(boolValueOf6);
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        if (commonMeta != null) {
            promotionId = commonMeta.getPromotionId();
        } else {
            promotionId = null;
        }
        this.promotionId = promotionId;
        if (commonMeta != null) {
            lValueOf = Long.valueOf(commonMeta.getPromotionSource());
        } else {
            lValueOf = null;
        }
        this.promotionSource = C337620D5h.LJII(lValueOf);
        if (commonMeta != null) {
            shopId = commonMeta.getShopId();
        } else {
            shopId = null;
        }
        this.shopId = shopId;
        if (commonMeta != null) {
            numValueOf2 = Integer.valueOf(commonMeta.getApplyCoupon());
        } else {
            numValueOf2 = null;
        }
        this.applyCoupon = C337620D5h.LJI(numValueOf2);
        if (commonMeta != null) {
            baseVerifiedCategory = commonMeta.getBaseVerifiedCategory();
        } else {
            baseVerifiedCategory = null;
        }
        this.baseVerifiedCategory = baseVerifiedCategory;
        if (commonMeta != null) {
            cardStatus = commonMeta.getCardStatus();
        } else {
            cardStatus = null;
        }
        this.cardStatus = cardStatus;
        if (commonMeta != null) {
            hotSaleType = commonMeta.getHotSaleType();
        } else {
            hotSaleType = null;
        }
        this.hotSaleType = hotSaleType;
        if (commonMeta != null) {
            hotSaleSkuId = commonMeta.getHotSaleSkuId();
        } else {
            hotSaleSkuId = null;
        }
        this.hotSaleSkuId = hotSaleSkuId;
        if (commonMeta != null) {
            liveRoomId = commonMeta.getLiveRoomId();
        } else {
            liveRoomId = null;
        }
        this.liveRoomId = liveRoomId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        if (commonMeta != null) {
            authorId = commonMeta.getAuthorId();
        } else {
            authorId = null;
        }
        this.authorId = authorId;
        if (commonMeta != null) {
            secAuthorId = commonMeta.getSecAuthorId();
        } else {
            secAuthorId = null;
        }
        this.secAuthorId = secAuthorId;
        if (commonMeta != null) {
            numValueOf3 = Integer.valueOf(commonMeta.getFollowStatus());
        } else {
            numValueOf3 = null;
        }
        this.followStatus = C337620D5h.LJI(numValueOf3);
        if (commonMeta != null) {
            whichAccount = commonMeta.getWhichAccount();
        } else {
            whichAccount = null;
        }
        this.whichAccount = whichAccount;
        if (commonMeta != null) {
            kolUserTags = commonMeta.getKolUserTags();
        } else {
            kolUserTags = null;
        }
        this.kolUserTags = kolUserTags;
        if (commonMeta != null) {
            boolValueOf7 = Boolean.valueOf(commonMeta.isLuban());
        } else {
            boolValueOf7 = null;
        }
        this.isLuban = C337620D5h.LJIIIIZZ(boolValueOf7);
        if (commonMeta != null) {
            adLogExtra = commonMeta.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        this.adLogExtra = adLogExtra;
        if (commonMeta != null) {
            boltParam = commonMeta.getBoltParam();
        } else {
            boltParam = null;
        }
        this.boltParam = boltParam;
        if (commonMeta != null) {
            pageId = commonMeta.getPageId();
        } else {
            pageId = null;
        }
        this.pageId = pageId;
        if (commonMeta != null) {
            trackExtra = commonMeta.getTrackExtra();
        } else {
            trackExtra = null;
        }
        this.trackExtra = trackExtra;
        if (commonMeta != null) {
            labelNameLive = commonMeta.getLabelNameLive();
        } else {
            labelNameLive = null;
        }
        this.labelNameLive = labelNameLive;
        if (commonMeta != null) {
            labelName = commonMeta.getLabelName();
        } else {
            labelName = null;
        }
        this.labelName = labelName;
        if (commonMeta != null) {
            channelId = commonMeta.getChannelId();
        } else {
            channelId = null;
        }
        this.channelId = channelId;
        if (commonMeta != null) {
            channelType = commonMeta.getChannelType();
        } else {
            channelType = null;
        }
        this.channelType = channelType;
        if (commonMeta != null) {
            cpsTrack = commonMeta.getCpsTrack();
        }
        this.cpsTrack = cpsTrack;
        return this;
    }

    public final String chooseTheRightOrderUrl(boolean z, boolean z2) {
        if (z2) {
            return this.customBuyOrderUrl;
        }
        if (z) {
            return this.groupBuyOrderUrl;
        }
        return this.orderUrl;
    }

    public final IAction getSchemaSkuAction(boolean z, boolean z2, boolean z3) {
        if (z) {
            return IActionKt.asSlcAction(this.skuAddCartAction);
        }
        if (z2) {
            return IActionKt.asSlcAction(this.skuGroupBuyAction);
        }
        if (z3) {
            return IActionKt.asSlcAction(this.skuCustomBuyAction);
        }
        return IActionKt.asSlcAction(this.skuBuyAction);
    }
}
