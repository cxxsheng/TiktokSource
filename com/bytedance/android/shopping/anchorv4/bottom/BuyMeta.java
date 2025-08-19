package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import android.os.SystemClock;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class BuyMeta implements Serializable {

    @SerializedName("join_member_type")
    public final String JoinMemberType;

    @SerializedName("activity_group_id")
    public final String activityGroupId;
    public ECAdLogExtra adLogExtra;
    public int applyCoupon;
    public String authorId;
    public String baseVerifiedCategory;
    public ECBoltParam boltParam;
    public String brandVerified;

    @SerializedName("campaign_sub_type")
    public final String campaignSubType;
    public String cardStatus;

    @SerializedName("cash_rebate")
    public final String cashRebate;
    public String channelId;
    public Integer channelType;

    @SerializedName("common_schema")
    public final String commonSchema;

    @SerializedName("custom_buy_order_url")
    public final String customBuyOrderUrl;

    @SerializedName("custom_buy_order_url_v2")
    public final String customBuyOrderUrlV2;
    public String eComEntranceFrom;
    public String enterMethod;
    public String entranceInfo;

    @SerializedName("find_same_goods_url")
    public final String findSameGoodsUrl;
    public int followStatus;
    public boolean fromLive;
    public boolean fromVideo;

    @SerializedName("good_title")
    public final String goodTitle;

    @SerializedName("good_title_tags")
    public final String goodTitleTags;
    public String goodsType;

    @SerializedName("group_buy_order_url")
    public final String groupBuyOrderUrl;

    @SerializedName("group_buy_order_url_v2")
    public final String groupBuyOrderUrlV2;
    public String hasReplay;

    @SerializedName("has_sec_activity")
    public final boolean hasSecActivity;

    @SerializedName("icon")
    public String icon;

    @SerializedName("is_auction_product")
    public final boolean isAuctionProduct;
    public String isAuthenticInsure;
    public boolean isCrossBorderProduct;

    @SerializedName("is_deposit_pre_sale_product")
    public final boolean isDepositPreSaleProduct;

    @SerializedName("is_insurance_product")
    public final boolean isInsuranceProduct;

    @SerializedName("is_member_sample_product")
    public final boolean isMemberSampleProduct;

    @SerializedName("is_scarce_buy_product")
    public final boolean isScarceBuyProduct;
    public boolean isVirtual;
    public String itemId;

    @SerializedName("join_member_url")
    public final String joinMemberUrl;

    @SerializedName("joined_coupon_ids")
    public final String joinedCouponIdsStr;
    public String labelName;
    public String labelNameLive;
    public String liveRoomId;
    public String logData;

    @SerializedName("lynx_url")
    public final String lynxUrl;
    public String marketingChannel;
    public String metaParam;

    @SerializedName("open_app_url")
    public final String openAppUrl;

    @SerializedName("order_status")
    public final int orderStatus;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("order_url_v2")
    public final String orderUrlV2;

    @SerializedName("package_sale")
    public final String packageSale;
    public String passThroughEventData;
    public String productId;

    @SerializedName("product_min_price")
    public final long productMinPrice;
    public String promotionId;
    public long promotionSource;

    @SerializedName("recommend_info")
    public final String recommendInfo;
    public String requestAdditions;

    @SerializedName("sec_activity_begin_time")
    public final long secActivityBeginTime;

    @SerializedName("sec_activity_end_time")
    public final long secActivityEndTime;

    @SerializedName("sec_activity_server_time")
    public final long secActivityServerTime;
    public String secAuthorId;

    @SerializedName("shop_cover")
    public final String shopCover;
    public String shopId;

    @SerializedName("shop_name")
    public final String shopName;

    @SerializedName("small_app_url")
    public final String smallAppUrl;
    public String sourcePage;

    @SerializedName("sub_title_text_color")
    public final String subTitleTextColor;

    @SerializedName("sub_title")
    public final String subtitle;
    public boolean thirdParty;

    @SerializedName("toast")
    public final String toast;
    public String transmissibleJson;

    @SerializedName("use_native_buy")
    public final boolean useNativeBuy;

    @SerializedName("use_new_order_schema")
    public final boolean useNewOrderSchema;
    public String v3EventsAdditions;

    public final String getActivityGroupId() {
        return this.activityGroupId;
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

    public final String getBaseVerifiedCategory() {
        return this.baseVerifiedCategory;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final String getBrandVerified() {
        return this.brandVerified;
    }

    public final String getCampaignSubType() {
        return this.campaignSubType;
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

    public final String getCommonSchema() {
        return this.commonSchema;
    }

    public final String getCustomBuyOrderUrl() {
        return this.customBuyOrderUrl;
    }

    public final String getCustomBuyOrderUrlV2() {
        return this.customBuyOrderUrlV2;
    }

    public final String getEComEntranceFrom() {
        return this.eComEntranceFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getFindSameGoodsUrl() {
        return this.findSameGoodsUrl;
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

    public final String getGoodTitle() {
        return this.goodTitle;
    }

    public final String getGoodTitleTags() {
        return this.goodTitleTags;
    }

    public final String getGoodsType() {
        return this.goodsType;
    }

    public final String getGroupBuyOrderUrl() {
        return this.groupBuyOrderUrl;
    }

    public final String getGroupBuyOrderUrlV2() {
        return this.groupBuyOrderUrlV2;
    }

    public final String getHasReplay() {
        return this.hasReplay;
    }

    public final boolean getHasSecActivity() {
        return this.hasSecActivity;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getJoinMemberType() {
        return this.JoinMemberType;
    }

    public final String getJoinMemberUrl() {
        return this.joinMemberUrl;
    }

    public final String getJoinedCouponIdsStr() {
        return this.joinedCouponIdsStr;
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

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getOpenAppUrl() {
        return this.openAppUrl;
    }

    public final int getOrderStatus() {
        return this.orderStatus;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final String getOrderUrlV2() {
        return this.orderUrlV2;
    }

    public final String getPackageSale() {
        return this.packageSale;
    }

    public final String getPassThroughEventData() {
        return this.passThroughEventData;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getProductMinPrice() {
        return this.productMinPrice;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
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

    public final String getShopCover() {
        return this.shopCover;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getSubTitleTextColor() {
        return this.subTitleTextColor;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final boolean getThirdParty() {
        return this.thirdParty;
    }

    public final String getToast() {
        return this.toast;
    }

    public final String getTransmissibleJson() {
        return this.transmissibleJson;
    }

    public final boolean getUseNativeBuy() {
        return this.useNativeBuy;
    }

    public final boolean getUseNewOrderSchema() {
        return this.useNewOrderSchema;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final boolean isAuctionProduct() {
        return this.isAuctionProduct;
    }

    public final String isAuthenticInsure() {
        return this.isAuthenticInsure;
    }

    public final boolean isCrossBorderProduct() {
        return this.isCrossBorderProduct;
    }

    public final boolean isDepositPreSaleProduct() {
        return this.isDepositPreSaleProduct;
    }

    public final boolean isInsuranceProduct() {
        return this.isInsuranceProduct;
    }

    public final boolean isMemberSampleProduct() {
        return this.isMemberSampleProduct;
    }

    public final boolean isScarceBuyProduct() {
        return this.isScarceBuyProduct;
    }

    public final boolean isVirtual() {
        return this.isVirtual;
    }

    public BuyMeta(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j, String str12, int i, String str13, String str14, String str15, String str16, String str17, String str18, boolean z, boolean z2, String str19, String str20, String str21, int i2, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str22, String str23, String str24, String str25, Integer num, String str26, String str27, boolean z3, boolean z4, boolean z5, long j2, String str28, String str29, String str30, String str31, String str32, String str33, String str34, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, boolean z13, long j3, long j4, long j5, String str47, String str48, String str49, String str50, int i3, String str51, String str52, String str53, String str54) {
        this.transmissibleJson = str;
        this.v3EventsAdditions = str2;
        this.requestAdditions = str3;
        this.sourcePage = str4;
        this.enterMethod = str5;
        this.entranceInfo = str6;
        this.passThroughEventData = str7;
        this.eComEntranceFrom = str8;
        this.metaParam = str9;
        this.productId = str10;
        this.promotionId = str11;
        this.promotionSource = j;
        this.shopId = str12;
        this.applyCoupon = i;
        this.baseVerifiedCategory = str13;
        this.cardStatus = str14;
        this.brandVerified = str15;
        this.hasReplay = str16;
        this.goodsType = str17;
        this.liveRoomId = str18;
        this.fromLive = z;
        this.fromVideo = z2;
        this.authorId = str19;
        this.secAuthorId = str20;
        this.itemId = str21;
        this.followStatus = i2;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.labelNameLive = str22;
        this.labelName = str23;
        this.marketingChannel = str24;
        this.channelId = str25;
        this.channelType = num;
        this.logData = str26;
        this.isAuthenticInsure = str27;
        this.isCrossBorderProduct = z3;
        this.thirdParty = z4;
        this.isVirtual = z5;
        this.productMinPrice = j2;
        this.shopName = str28;
        this.shopCover = str29;
        this.goodTitle = str30;
        this.goodTitleTags = str31;
        this.subtitle = str32;
        this.icon = str33;
        this.subTitleTextColor = str34;
        this.isDepositPreSaleProduct = z6;
        this.useNewOrderSchema = z7;
        this.isInsuranceProduct = z8;
        this.isAuctionProduct = z9;
        this.isScarceBuyProduct = z10;
        this.isMemberSampleProduct = z11;
        this.useNativeBuy = z12;
        this.recommendInfo = str35;
        this.smallAppUrl = str36;
        this.openAppUrl = str37;
        this.lynxUrl = str38;
        this.toast = str39;
        this.orderUrl = str40;
        this.groupBuyOrderUrl = str41;
        this.customBuyOrderUrl = str42;
        this.orderUrlV2 = str43;
        this.groupBuyOrderUrlV2 = str44;
        this.customBuyOrderUrlV2 = str45;
        this.joinMemberUrl = str46;
        this.hasSecActivity = z13;
        this.secActivityBeginTime = j3;
        this.secActivityEndTime = j4;
        this.secActivityServerTime = j5;
        this.packageSale = str47;
        this.activityGroupId = str48;
        this.cashRebate = str49;
        this.campaignSubType = str50;
        this.orderStatus = i3;
        this.joinedCouponIdsStr = str51;
        this.findSameGoodsUrl = str52;
        this.JoinMemberType = str53;
        this.commonSchema = str54;
    }

    public final boolean secKillActivityOnGoing() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        long j = this.secActivityBeginTime + 1;
        if (jElapsedRealtime < this.secActivityEndTime && j <= jElapsedRealtime && this.hasSecActivity) {
            return true;
        }
        return false;
    }

    public BuyMeta() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0L, null, 0, null, null, null, null, null, null, false, false, null, null, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, 0L, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, 0L, 0L, 0L, null, null, null, null, 0, null, null, null, null);
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setApplyCoupon(int i) {
        this.applyCoupon = i;
    }

    public final void setAuthenticInsure(String str) {
        this.isAuthenticInsure = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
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

    public final void setCardStatus(String str) {
        this.cardStatus = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setCrossBorderProduct(boolean z) {
        this.isCrossBorderProduct = z;
    }

    public final void setEComEntranceFrom(String str) {
        this.eComEntranceFrom = str;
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

    public final void setGoodsType(String str) {
        this.goodsType = str;
    }

    public final void setHasReplay(String str) {
        this.hasReplay = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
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

    public final void setMarketingChannel(String str) {
        this.marketingChannel = str;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setPassThroughEventData(String str) {
        this.passThroughEventData = str;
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

    public final void setRequestAdditions(String str) {
        this.requestAdditions = str;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public final void setThirdParty(boolean z) {
        this.thirdParty = z;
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

    public final BuyMeta fillCommonMeta(CommonMeta commonMeta) {
        String v3EventsAdditions;
        String labelName;
        String brandVerified;
        String transmissibleJson;
        String requestAdditions;
        String sourcePage;
        String enterMethod;
        String entranceInfo;
        String eComEntranceForm;
        String transitionTrackerData;
        String metaParam;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String productId;
        String promotionId;
        Long lValueOf;
        String shopId;
        Integer numValueOf;
        String baseVerifiedCategory;
        String cardStatus;
        Boolean boolValueOf3;
        String strIsAuthenticInsure;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        String authorId;
        String secAuthorId;
        String itemId;
        Integer numValueOf2;
        ECAdLogExtra adLogExtra;
        ECBoltParam boltParam;
        String labelNameLive;
        String marketingChannel;
        String hasReplay;
        String channelId;
        Integer channelType;
        String liveRoomId;
        String logData = null;
        if (commonMeta != null) {
            v3EventsAdditions = commonMeta.getV3EventsAdditions();
        } else {
            v3EventsAdditions = null;
        }
        this.v3EventsAdditions = v3EventsAdditions;
        if (commonMeta != null) {
            labelName = commonMeta.getLabelName();
        } else {
            labelName = null;
        }
        this.labelName = labelName;
        if (commonMeta != null) {
            brandVerified = commonMeta.getBrandVerified();
        } else {
            brandVerified = null;
        }
        this.brandVerified = brandVerified;
        if (commonMeta != null) {
            transmissibleJson = commonMeta.getTransmissibleJson();
        } else {
            transmissibleJson = null;
        }
        this.transmissibleJson = transmissibleJson;
        if (commonMeta != null) {
            requestAdditions = commonMeta.getRequestAdditions();
        } else {
            requestAdditions = null;
        }
        this.requestAdditions = requestAdditions;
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
        if (commonMeta != null) {
            entranceInfo = commonMeta.getEntranceInfo();
        } else {
            entranceInfo = null;
        }
        this.entranceInfo = entranceInfo;
        if (commonMeta != null) {
            eComEntranceForm = commonMeta.getEComEntranceForm();
        } else {
            eComEntranceForm = null;
        }
        this.eComEntranceFrom = eComEntranceForm;
        if (commonMeta != null) {
            transitionTrackerData = commonMeta.getTransitionTrackerData();
        } else {
            transitionTrackerData = null;
        }
        this.passThroughEventData = transitionTrackerData;
        if (commonMeta != null) {
            metaParam = commonMeta.getMetaParam();
        } else {
            metaParam = null;
        }
        this.metaParam = metaParam;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.getThirdParty());
        } else {
            boolValueOf = null;
        }
        this.thirdParty = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta != null) {
            boolValueOf2 = Boolean.valueOf(commonMeta.isVirtual());
        } else {
            boolValueOf2 = null;
        }
        this.isVirtual = C337620D5h.LJIIIIZZ(boolValueOf2);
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
            numValueOf = Integer.valueOf(commonMeta.getApplyCoupon());
        } else {
            numValueOf = null;
        }
        this.applyCoupon = C337620D5h.LJI(numValueOf);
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
        String str = "";
        if (strIsAuthenticInsure == null) {
            strIsAuthenticInsure = "";
        }
        this.isAuthenticInsure = strIsAuthenticInsure;
        if (commonMeta != null && (liveRoomId = commonMeta.getLiveRoomId()) != null) {
            str = liveRoomId;
        }
        this.liveRoomId = str;
        if (commonMeta != null) {
            boolValueOf4 = Boolean.valueOf(commonMeta.getFromLive());
        } else {
            boolValueOf4 = null;
        }
        this.fromLive = C337620D5h.LJIIIIZZ(boolValueOf4);
        if (commonMeta != null) {
            boolValueOf5 = Boolean.valueOf(commonMeta.getFromVideo());
        } else {
            boolValueOf5 = null;
        }
        this.fromVideo = C337620D5h.LJIIIIZZ(boolValueOf5);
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
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        if (commonMeta != null) {
            numValueOf2 = Integer.valueOf(commonMeta.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        this.followStatus = C337620D5h.LJI(numValueOf2);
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
            labelNameLive = commonMeta.getLabelNameLive();
        } else {
            labelNameLive = null;
        }
        this.labelNameLive = labelNameLive;
        if (commonMeta != null) {
            marketingChannel = commonMeta.getMarketingChannel();
        } else {
            marketingChannel = null;
        }
        this.marketingChannel = marketingChannel;
        if (commonMeta != null) {
            hasReplay = commonMeta.getHasReplay();
        } else {
            hasReplay = null;
        }
        this.hasReplay = C337620D5h.LJIIIZ(hasReplay);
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
            logData = commonMeta.getLogData();
        }
        this.logData = logData;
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

    public final String chooseTheRightOrderUrlV2(boolean z, boolean z2) {
        if (z2) {
            return this.customBuyOrderUrlV2;
        }
        if (z) {
            return this.groupBuyOrderUrlV2;
        }
        return this.orderUrlV2;
    }
}
