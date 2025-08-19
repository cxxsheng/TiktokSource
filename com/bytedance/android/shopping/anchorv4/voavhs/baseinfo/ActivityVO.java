package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import X.C317770CQy;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSubsidizedActivity;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.components.SkuBaseInfoComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActivityVO implements Serializable {
    public static final C317770CQy Companion = new Object() { // from class: X.0CQy
    };

    @SerializedName("activity_bg_url")
    public final ImageModel activityBgUrl;

    @SerializedName("activity_hint_text")
    public final TextElement activityHintText;

    @SerializedName("activity_icon_image")
    public final ImageModel activityIconImage;

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("activity_time")
    public final ActivityTime activityTime;

    @SerializedName("activity_type")
    public final int activityType;

    @SerializedName("auction_id")
    public final String auctionId;

    @SerializedName("auction_status")
    public final long auctionStatus;

    @SerializedName("deposit_price")
    public final PriceElement depositPrice;

    @SerializedName("discount_price")
    public final PriceElement discountPrice;

    @SerializedName("group_id")
    public final long groupId;

    @SerializedName("group_size")
    public final int groupSize;

    @SerializedName("is_group_buying")
    public final boolean isGroupBuying;

    @SerializedName("joined")
    public final int joined;

    @SerializedName("market_price")
    public final PriceElement marketPrice;

    @SerializedName("percent")
    public final int percent;

    @SerializedName("price")
    public final PriceElement price;

    @SerializedName("price_desc")
    public final TextElement priceDesc;

    @SerializedName("rule_page_url")
    public final String rulePageUrl;

    @SerializedName("sales")
    public final TextElement sales;

    @SerializedName("sku_info")
    public final SkuBaseInfoComponent skuInfo;

    @SerializedName("sku_max_price")
    public final long skuMaxPrice;

    @SerializedName("sku_min_price")
    public final long skuMinPrice;

    @SerializedName("subsidy")
    public final PromotionSubsidizedActivity subsidy;

    public final ActivityVO copy(String str, int i, TextElement textElement, ActivityTime activityTime, ImageModel imageModel, ImageModel imageModel2, TextElement textElement2, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3, TextElement textElement3, long j, int i2, int i3, int i4, long j2, long j3, String str2, PriceElement priceElement4, String str3, long j4, PromotionSubsidizedActivity promotionSubsidizedActivity, SkuBaseInfoComponent skuBaseInfoComponent, boolean z) {
        return new ActivityVO(str, i, textElement, activityTime, imageModel, imageModel2, textElement2, priceElement, priceElement2, priceElement3, textElement3, j, i2, i3, i4, j2, j3, str2, priceElement4, str3, j4, promotionSubsidizedActivity, skuBaseInfoComponent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityVO)) {
            return false;
        }
        ActivityVO activityVO = (ActivityVO) obj;
        return Intrinsics.areEqual(this.activityId, activityVO.activityId) && this.activityType == activityVO.activityType && Intrinsics.areEqual(this.priceDesc, activityVO.priceDesc) && Intrinsics.areEqual(this.activityTime, activityVO.activityTime) && Intrinsics.areEqual(this.activityBgUrl, activityVO.activityBgUrl) && Intrinsics.areEqual(this.activityIconImage, activityVO.activityIconImage) && Intrinsics.areEqual(this.activityHintText, activityVO.activityHintText) && Intrinsics.areEqual(this.price, activityVO.price) && Intrinsics.areEqual(this.marketPrice, activityVO.marketPrice) && Intrinsics.areEqual(this.discountPrice, activityVO.discountPrice) && Intrinsics.areEqual(this.sales, activityVO.sales) && this.groupId == activityVO.groupId && this.joined == activityVO.joined && this.groupSize == activityVO.groupSize && this.percent == activityVO.percent && this.skuMinPrice == activityVO.skuMinPrice && this.skuMaxPrice == activityVO.skuMaxPrice && Intrinsics.areEqual(this.rulePageUrl, activityVO.rulePageUrl) && Intrinsics.areEqual(this.depositPrice, activityVO.depositPrice) && Intrinsics.areEqual(this.auctionId, activityVO.auctionId) && this.auctionStatus == activityVO.auctionStatus && Intrinsics.areEqual(this.subsidy, activityVO.subsidy) && Intrinsics.areEqual(this.skuInfo, activityVO.skuInfo) && this.isGroupBuying == activityVO.isGroupBuying;
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.activityType) * 31;
        TextElement textElement = this.priceDesc;
        int iHashCode2 = (iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31;
        ActivityTime activityTime = this.activityTime;
        int iHashCode3 = (iHashCode2 + (activityTime == null ? 0 : activityTime.hashCode())) * 31;
        ImageModel imageModel = this.activityBgUrl;
        int iHashCode4 = (iHashCode3 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        ImageModel imageModel2 = this.activityIconImage;
        int iHashCode5 = (iHashCode4 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        TextElement textElement2 = this.activityHintText;
        int iHashCode6 = (iHashCode5 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31;
        PriceElement priceElement = this.price;
        int iHashCode7 = (iHashCode6 + (priceElement == null ? 0 : priceElement.hashCode())) * 31;
        PriceElement priceElement2 = this.marketPrice;
        int iHashCode8 = (iHashCode7 + (priceElement2 == null ? 0 : priceElement2.hashCode())) * 31;
        PriceElement priceElement3 = this.discountPrice;
        int iHashCode9 = (iHashCode8 + (priceElement3 == null ? 0 : priceElement3.hashCode())) * 31;
        TextElement textElement3 = this.sales;
        int iHashCode10 = textElement3 == null ? 0 : textElement3.hashCode();
        long j = this.groupId;
        int i = (((((((((iHashCode9 + iHashCode10) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.joined) * 31) + this.groupSize) * 31) + this.percent) * 31;
        long j2 = this.skuMinPrice;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.skuMaxPrice;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str2 = this.rulePageUrl;
        int iHashCode11 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PriceElement priceElement4 = this.depositPrice;
        int iHashCode12 = (iHashCode11 + (priceElement4 == null ? 0 : priceElement4.hashCode())) * 31;
        String str3 = this.auctionId;
        int iHashCode13 = str3 == null ? 0 : str3.hashCode();
        long j4 = this.auctionStatus;
        int i4 = (((iHashCode12 + iHashCode13) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        PromotionSubsidizedActivity promotionSubsidizedActivity = this.subsidy;
        int iHashCode14 = (i4 + (promotionSubsidizedActivity == null ? 0 : promotionSubsidizedActivity.hashCode())) * 31;
        SkuBaseInfoComponent skuBaseInfoComponent = this.skuInfo;
        return ((iHashCode14 + (skuBaseInfoComponent != null ? skuBaseInfoComponent.hashCode() : 0)) * 31) + (this.isGroupBuying ? 1231 : 1237);
    }

    public String toString() {
        return "ActivityVO(activityId=" + this.activityId + ", activityType=" + this.activityType + ", priceDesc=" + this.priceDesc + ", activityTime=" + this.activityTime + ", activityBgUrl=" + this.activityBgUrl + ", activityIconImage=" + this.activityIconImage + ", activityHintText=" + this.activityHintText + ", price=" + this.price + ", marketPrice=" + this.marketPrice + ", discountPrice=" + this.discountPrice + ", sales=" + this.sales + ", groupId=" + this.groupId + ", joined=" + this.joined + ", groupSize=" + this.groupSize + ", percent=" + this.percent + ", skuMinPrice=" + this.skuMinPrice + ", skuMaxPrice=" + this.skuMaxPrice + ", rulePageUrl=" + this.rulePageUrl + ", depositPrice=" + this.depositPrice + ", auctionId=" + this.auctionId + ", auctionStatus=" + this.auctionStatus + ", subsidy=" + this.subsidy + ", skuInfo=" + this.skuInfo + ", isGroupBuying=" + this.isGroupBuying + ')';
    }

    public final ImageModel getActivityBgUrl() {
        return this.activityBgUrl;
    }

    public final TextElement getActivityHintText() {
        return this.activityHintText;
    }

    public final ImageModel getActivityIconImage() {
        return this.activityIconImage;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final ActivityTime getActivityTime() {
        return this.activityTime;
    }

    public final int getActivityType() {
        return this.activityType;
    }

    public final String getAuctionId() {
        return this.auctionId;
    }

    public final long getAuctionStatus() {
        return this.auctionStatus;
    }

    public final PriceElement getDepositPrice() {
        return this.depositPrice;
    }

    public final PriceElement getDiscountPrice() {
        return this.discountPrice;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final int getGroupSize() {
        return this.groupSize;
    }

    public final int getJoined() {
        return this.joined;
    }

    public final PriceElement getMarketPrice() {
        return this.marketPrice;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final PriceElement getPrice() {
        return this.price;
    }

    public final TextElement getPriceDesc() {
        return this.priceDesc;
    }

    public final String getRulePageUrl() {
        return this.rulePageUrl;
    }

    public final TextElement getSales() {
        return this.sales;
    }

    public final SkuBaseInfoComponent getSkuInfo() {
        return this.skuInfo;
    }

    public final long getSkuMaxPrice() {
        return this.skuMaxPrice;
    }

    public final long getSkuMinPrice() {
        return this.skuMinPrice;
    }

    public final PromotionSubsidizedActivity getSubsidy() {
        return this.subsidy;
    }

    public final boolean isGroupBuying() {
        return this.isGroupBuying;
    }

    public ActivityVO() {
        this(null, 0, null, null, null, null, null, null, null, null, null, 0L, 0, 0, 0, 0L, 0L, null, null, null, 0L, null, null, false);
    }

    public ActivityVO(String str, int i, TextElement textElement, ActivityTime activityTime, ImageModel imageModel, ImageModel imageModel2, TextElement textElement2, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3, TextElement textElement3, long j, int i2, int i3, int i4, long j2, long j3, String str2, PriceElement priceElement4, String str3, long j4, PromotionSubsidizedActivity promotionSubsidizedActivity, SkuBaseInfoComponent skuBaseInfoComponent, boolean z) {
        this.activityId = str;
        this.activityType = i;
        this.priceDesc = textElement;
        this.activityTime = activityTime;
        this.activityBgUrl = imageModel;
        this.activityIconImage = imageModel2;
        this.activityHintText = textElement2;
        this.price = priceElement;
        this.marketPrice = priceElement2;
        this.discountPrice = priceElement3;
        this.sales = textElement3;
        this.groupId = j;
        this.joined = i2;
        this.groupSize = i3;
        this.percent = i4;
        this.skuMinPrice = j2;
        this.skuMaxPrice = j3;
        this.rulePageUrl = str2;
        this.depositPrice = priceElement4;
        this.auctionId = str3;
        this.auctionStatus = j4;
        this.subsidy = promotionSubsidizedActivity;
        this.skuInfo = skuBaseInfoComponent;
        this.isGroupBuying = z;
    }
}
