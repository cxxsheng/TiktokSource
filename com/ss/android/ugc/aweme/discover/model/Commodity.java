package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class Commodity implements Serializable {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 42;
    public transient SearchUser a;

    @SerializedName("ad_label")
    public CommodityAdLabel adLabel;

    @SerializedName("attach_info")
    public CommodityAttachInfo attachInfo;

    @SerializedName("bcm_params")
    public Map<String, String> bcmParams;

    @SerializedName("bidding_information")
    public BiddingInformation biddingInformation;

    @SerializedName("card_border")
    public CardBorder cardBorder;

    @SerializedName("commodity_type")
    public int commodityType;

    @SerializedName("coupon")
    public List<Coupon> coupons;

    @SerializedName("single_card_product_covers")
    public List<? extends UrlModel> covers;

    @SerializedName("extra_info")
    public String extraInfo;

    @SerializedName("extra_info_map")
    public Map<String, ? extends Object> extraInfoMap;

    @SerializedName("first_category_id")
    public String firstCategoryId;

    @SerializedName("free_charge_info")
    public FreeChargeInfoStruct freeChargeInfo;

    @SerializedName("img")
    public String image;

    @SerializedName("information_background_color")
    public InformationBackgroundColor informationBackgroundColor;
    public boolean isReportShow;
    public LogPbBean logPb;

    @SerializedName("main_image_tag")
    public MainImageTag mainImageTag;

    @SerializedName("main_picture_region")
    public MainPictureRegion mainPictureRegion;

    @SerializedName("market_info")
    public MarketRecommendInfo marketInfo;

    @SerializedName("name_highlight_positions")
    public List<? extends Position> nameHighlightPositions;

    @SerializedName("show_price")
    public long price;

    @SerializedName("price_area_info")
    public PriceAreaInfo priceAreaInfo;

    @SerializedName("price_background")
    public PriceCouponBgInfo priceBackgroundImage;

    @SerializedName("price_discount_info")
    public PriceCouponInfo priceDiscountInfo;

    @SerializedName("price_strengthen_info")
    public PriceStrengthenInfo priceStrengthInfo;

    @SerializedName("price_style")
    public int priceStyle;

    @SerializedName("price_upper_area_info")
    public PriceUpperAreaInfo priceUpperAreaInfo;

    @SerializedName("product_state_text")
    public String productStateText;

    @SerializedName("recommend_info")
    public ProductRecommendInfo recommendInfo;

    @SerializedName("recommend_price_region")
    public Coupon recommendPrice;

    @SerializedName("rights")
    public List<Coupon> rights;

    @SerializedName("sales")
    public CommonText sales;

    @SerializedName("schema_type")
    public long schemaType;

    @SerializedName("search_word_region")
    public CommoditySearchWordRegion searchWordRegion;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shopping_cart")
    public ShoppingCart shoppingCart;

    @SerializedName("single_card_recommend_info")
    public ProductRecommendInfo singleCardRecommendInfo;

    @SerializedName("single_card_rights")
    public List<Coupon> singleCardRights;

    @SerializedName("single_card_tag_infos")
    public List<? extends SearchCommodityTagInfo> singleCardTagInfos;

    @SerializedName("single_price_area_type")
    public Integer singlePriceAreaType;

    @SerializedName("single_recommend_info")
    public ProductRecommendInfo singleRecommendInfo;

    @SerializedName("single_shop_info")
    public ShopInfo singleShopInfo;

    @SerializedName("single_title_lines")
    public Integer singleTitleLines;

    @SerializedName("sku_id")
    public String skuId;

    @SerializedName("strong_price")
    public CommonText strongPrice;

    @SerializedName("strong_price_prefix")
    public CommonText strongPricePrefix;

    @SerializedName("strong_price_suffix")
    public CommonText strongPriceSuffix;

    @SerializedName("tag_infos")
    public List<? extends SearchCommodityTagInfo> tagInfos;
    public String tagInfosJson;

    @SerializedName("text_price")
    public CommonText textPrice;

    @SerializedName("title_lines")
    public Integer titleLines;

    @SerializedName("video_info")
    public VideoPlayInfo videoPlayInfo;

    @SerializedName("weak_price")
    public CommonText weakPrice;

    @SerializedName("weak_price_suffix")
    public CommonText weakPriceSuffix;

    @SerializedName("gid")
    public String gid = "";

    @SerializedName("promotion_id")
    public String commodityId = "";

    @SerializedName("name")
    public String name = "";

    @SerializedName("need_config_unified_padding")
    public Boolean needConfigUnifiedPadding = Boolean.FALSE;

    @SerializedName("platform_name")
    public String platformName = "";

    @SerializedName("image_ratio")
    public float imageRatio = 1.0f;

    @SerializedName("schema")
    public String schema = "";

    public static final class Companion {
    }

    public final CommodityAdLabel getAdLabel() {
        return this.adLabel;
    }

    public final CommodityAttachInfo getAttachInfo() {
        return this.attachInfo;
    }

    public final Map<String, String> getBcmParams() {
        return this.bcmParams;
    }

    public final BiddingInformation getBiddingInformation() {
        return this.biddingInformation;
    }

    public final CardBorder getCardBorder() {
        return this.cardBorder;
    }

    public final String getCommodityId() {
        return this.commodityId;
    }

    public final int getCommodityType() {
        return this.commodityType;
    }

    public final List<Coupon> getCoupons() {
        return this.coupons;
    }

    public final List<UrlModel> getCovers() {
        return this.covers;
    }

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, Object> getExtraInfoMap() {
        return this.extraInfoMap;
    }

    public final String getFirstCategoryId() {
        return this.firstCategoryId;
    }

    public final FreeChargeInfoStruct getFreeChargeInfo() {
        return this.freeChargeInfo;
    }

    public final String getGid() {
        return this.gid;
    }

    public final String getImage() {
        return this.image;
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final InformationBackgroundColor getInformationBackgroundColor() {
        return this.informationBackgroundColor;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final MainImageTag getMainImageTag() {
        return this.mainImageTag;
    }

    public final MainPictureRegion getMainPictureRegion() {
        return this.mainPictureRegion;
    }

    public final MarketRecommendInfo getMarketInfo() {
        return this.marketInfo;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Position> getNameHighlightPositions() {
        return this.nameHighlightPositions;
    }

    public final Boolean getNeedConfigUnifiedPadding() {
        return this.needConfigUnifiedPadding;
    }

    public final String getPlatformName() {
        return this.platformName;
    }

    public final long getPrice() {
        return this.price;
    }

    public final PriceAreaInfo getPriceAreaInfo() {
        return this.priceAreaInfo;
    }

    public final PriceCouponBgInfo getPriceBackgroundImage() {
        return this.priceBackgroundImage;
    }

    public final PriceCouponInfo getPriceDiscountInfo() {
        return this.priceDiscountInfo;
    }

    public final PriceStrengthenInfo getPriceStrengthInfo() {
        return this.priceStrengthInfo;
    }

    public final int getPriceStyle() {
        return this.priceStyle;
    }

    public final PriceUpperAreaInfo getPriceUpperAreaInfo() {
        return this.priceUpperAreaInfo;
    }

    public final String getProductStateText() {
        return this.productStateText;
    }

    public final ProductRecommendInfo getRecommendInfo() {
        return this.recommendInfo;
    }

    public final Coupon getRecommendPrice() {
        return this.recommendPrice;
    }

    public final List<Coupon> getRights() {
        return this.rights;
    }

    public final CommonText getSales() {
        return this.sales;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final long getSchemaType() {
        return this.schemaType;
    }

    public final SearchUser getSearchUser() {
        return this.a;
    }

    public final CommoditySearchWordRegion getSearchWordRegion() {
        return this.searchWordRegion;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final ShoppingCart getShoppingCart() {
        return this.shoppingCart;
    }

    public final ProductRecommendInfo getSingleCardRecommendInfo() {
        return this.singleCardRecommendInfo;
    }

    public final List<Coupon> getSingleCardRights() {
        return this.singleCardRights;
    }

    public final List<SearchCommodityTagInfo> getSingleCardTagInfos() {
        return this.singleCardTagInfos;
    }

    public final Integer getSinglePriceAreaType() {
        return this.singlePriceAreaType;
    }

    public final ProductRecommendInfo getSingleRecommendInfo() {
        return this.singleRecommendInfo;
    }

    public final ShopInfo getSingleShopInfo() {
        return this.singleShopInfo;
    }

    public final Integer getSingleTitleLines() {
        return this.singleTitleLines;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final CommonText getStrongPrice() {
        return this.strongPrice;
    }

    public final CommonText getStrongPricePrefix() {
        return this.strongPricePrefix;
    }

    public final CommonText getStrongPriceSuffix() {
        return this.strongPriceSuffix;
    }

    public final List<SearchCommodityTagInfo> getTagInfos() {
        return this.tagInfos;
    }

    public final String getTagInfosJson() {
        return this.tagInfosJson;
    }

    public final CommonText getTextPrice() {
        return this.textPrice;
    }

    public final Integer getTitleLines() {
        return this.titleLines;
    }

    public final VideoPlayInfo getVideoPlayInfo() {
        return this.videoPlayInfo;
    }

    public final CommonText getWeakPrice() {
        return this.weakPrice;
    }

    public final CommonText getWeakPriceSuffix() {
        return this.weakPriceSuffix;
    }

    public final boolean isReportShow() {
        return this.isReportShow;
    }

    public int hashCode() {
        String str = this.gid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean isMiniApp() {
        if (this.schemaType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPreview() {
        if (this.schemaType == 2) {
            return true;
        }
        return false;
    }

    public final void setAdLabel(CommodityAdLabel commodityAdLabel) {
        this.adLabel = commodityAdLabel;
    }

    public final void setAttachInfo(CommodityAttachInfo commodityAttachInfo) {
        this.attachInfo = commodityAttachInfo;
    }

    public final void setBcmParams(Map<String, String> map) {
        this.bcmParams = map;
    }

    public final void setBiddingInformation(BiddingInformation biddingInformation) {
        this.biddingInformation = biddingInformation;
    }

    public final void setCardBorder(CardBorder cardBorder) {
        this.cardBorder = cardBorder;
    }

    public final void setCommodityId(String str) {
        this.commodityId = str;
    }

    public final void setCommodityType(int i) {
        this.commodityType = i;
    }

    public final void setCoupons(List<Coupon> list) {
        this.coupons = list;
    }

    public final void setCovers(List<? extends UrlModel> list) {
        this.covers = list;
    }

    public final void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public final void setExtraInfoMap(Map<String, ? extends Object> map) {
        this.extraInfoMap = map;
    }

    public final void setFirstCategoryId(String str) {
        this.firstCategoryId = str;
    }

    public final void setFreeChargeInfo(FreeChargeInfoStruct freeChargeInfoStruct) {
        this.freeChargeInfo = freeChargeInfoStruct;
    }

    public final void setGid(String str) {
        this.gid = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setImageRatio(float f) {
        this.imageRatio = f;
    }

    public final void setInformationBackgroundColor(InformationBackgroundColor informationBackgroundColor) {
        this.informationBackgroundColor = informationBackgroundColor;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMainImageTag(MainImageTag mainImageTag) {
        this.mainImageTag = mainImageTag;
    }

    public final void setMainPictureRegion(MainPictureRegion mainPictureRegion) {
        this.mainPictureRegion = mainPictureRegion;
    }

    public final void setMarketInfo(MarketRecommendInfo marketRecommendInfo) {
        this.marketInfo = marketRecommendInfo;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameHighlightPositions(List<? extends Position> list) {
        this.nameHighlightPositions = list;
    }

    public final void setNeedConfigUnifiedPadding(Boolean bool) {
        this.needConfigUnifiedPadding = bool;
    }

    public final void setPlatformName(String str) {
        this.platformName = str;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setPriceAreaInfo(PriceAreaInfo priceAreaInfo) {
        this.priceAreaInfo = priceAreaInfo;
    }

    public final void setPriceBackgroundImage(PriceCouponBgInfo priceCouponBgInfo) {
        this.priceBackgroundImage = priceCouponBgInfo;
    }

    public final void setPriceDiscountInfo(PriceCouponInfo priceCouponInfo) {
        this.priceDiscountInfo = priceCouponInfo;
    }

    public final void setPriceStrengthInfo(PriceStrengthenInfo priceStrengthenInfo) {
        this.priceStrengthInfo = priceStrengthenInfo;
    }

    public final void setPriceStyle(int i) {
        this.priceStyle = i;
    }

    public final void setPriceUpperAreaInfo(PriceUpperAreaInfo priceUpperAreaInfo) {
        this.priceUpperAreaInfo = priceUpperAreaInfo;
    }

    public final void setProductStateText(String str) {
        this.productStateText = str;
    }

    public final void setRecommendInfo(ProductRecommendInfo productRecommendInfo) {
        this.recommendInfo = productRecommendInfo;
    }

    public final void setRecommendPrice(Coupon coupon) {
        this.recommendPrice = coupon;
    }

    public final void setReportShow(boolean z) {
        this.isReportShow = z;
    }

    public final void setRights(List<Coupon> list) {
        this.rights = list;
    }

    public final void setSales(CommonText commonText) {
        this.sales = commonText;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSchemaType(long j) {
        this.schemaType = j;
    }

    public final void setSearchUser(SearchUser searchUser) {
        this.a = searchUser;
    }

    public final void setSearchWordRegion(CommoditySearchWordRegion commoditySearchWordRegion) {
        this.searchWordRegion = commoditySearchWordRegion;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShoppingCart(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public final void setSingleCardRecommendInfo(ProductRecommendInfo productRecommendInfo) {
        this.singleCardRecommendInfo = productRecommendInfo;
    }

    public final void setSingleCardRights(List<Coupon> list) {
        this.singleCardRights = list;
    }

    public final void setSingleCardTagInfos(List<? extends SearchCommodityTagInfo> list) {
        this.singleCardTagInfos = list;
    }

    public final void setSinglePriceAreaType(Integer num) {
        this.singlePriceAreaType = num;
    }

    public final void setSingleRecommendInfo(ProductRecommendInfo productRecommendInfo) {
        this.singleRecommendInfo = productRecommendInfo;
    }

    public final void setSingleShopInfo(ShopInfo shopInfo) {
        this.singleShopInfo = shopInfo;
    }

    public final void setSingleTitleLines(Integer num) {
        this.singleTitleLines = num;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public final void setStrongPrice(CommonText commonText) {
        this.strongPrice = commonText;
    }

    public final void setStrongPricePrefix(CommonText commonText) {
        this.strongPricePrefix = commonText;
    }

    public final void setStrongPriceSuffix(CommonText commonText) {
        this.strongPriceSuffix = commonText;
    }

    public final void setTagInfos(List<? extends SearchCommodityTagInfo> list) {
        this.tagInfos = list;
    }

    public final void setTagInfosJson(String str) {
        this.tagInfosJson = str;
    }

    public final void setTextPrice(CommonText commonText) {
        this.textPrice = commonText;
    }

    public final void setTitleLines(Integer num) {
        this.titleLines = num;
    }

    public final void setVideoPlayInfo(VideoPlayInfo videoPlayInfo) {
        this.videoPlayInfo = videoPlayInfo;
    }

    public final void setWeakPrice(CommonText commonText) {
        this.weakPrice = commonText;
    }

    public final void setWeakPriceSuffix(CommonText commonText) {
        this.weakPriceSuffix = commonText;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Commodity)) {
            return false;
        }
        return Intrinsics.areEqual(this.gid, ((Commodity) obj).gid);
    }
}
