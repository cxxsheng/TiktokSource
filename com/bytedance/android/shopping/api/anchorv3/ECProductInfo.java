package com.bytedance.android.shopping.api.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECProductInfo implements Serializable {
    public final String bizCampaignType;
    public final String channelId;
    public final Integer channelType;
    public final long commodityType;
    public String currentPromotionId;
    public final Long firstCategoryId;
    public final String firstCategoryName;
    public final String frameCovImage;
    public final Long frontCategoryId;
    public final String frontCategoryName;
    public final ECUrlModel headImg;
    public final Boolean isDirectSubmitOrder;
    public final Boolean isOptCode;
    public final String nGroupBuyToken;
    public final Long price;
    public final String productId;
    public List<String> promotionIds;
    public final long promotionSource;
    public final String rankId;
    public final Integer salesNum;
    public final String shopId;
    public final int status;
    public final String title;

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final long getCommodityType() {
        return this.commodityType;
    }

    public final String getCurrentPromotionId() {
        return this.currentPromotionId;
    }

    public final Long getFirstCategoryId() {
        return this.firstCategoryId;
    }

    public final String getFirstCategoryName() {
        return this.firstCategoryName;
    }

    public final String getFrameCovImage() {
        return this.frameCovImage;
    }

    public final Long getFrontCategoryId() {
        return this.frontCategoryId;
    }

    public final String getFrontCategoryName() {
        return this.frontCategoryName;
    }

    public final ECUrlModel getHeadImg() {
        return this.headImg;
    }

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<String> getPromotionIds() {
        return this.promotionIds;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final Integer getSalesNum() {
        return this.salesNum;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean isDirectSubmitOrder() {
        return this.isDirectSubmitOrder;
    }

    public final Boolean isOptCode() {
        return this.isOptCode;
    }

    public ECProductInfo() {
        this("", null, null, null, 0L, null, null, null, SourceType.UNKNOWN.getType(), 1, null, 0, 0L, null, null, null, null, null, 0, Boolean.FALSE, null, null, Boolean.FALSE);
    }

    public final void setPromotionIds(List<String> list) {
        this.promotionIds = list;
    }

    public final void setCurrentPromotionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentPromotionId = str;
    }

    public ECProductInfo(String currentPromotionId, String str, String str2, List<String> list, long j, ECUrlModel eCUrlModel, String str3, String str4, long j2, int i, String str5, Integer num, Long l, Long l2, String str6, Long l3, String str7, String str8, Integer num2, Boolean bool, String str9, String str10, Boolean bool2) {
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        this.currentPromotionId = currentPromotionId;
        this.productId = str;
        this.rankId = str2;
        this.promotionIds = list;
        this.commodityType = j;
        this.headImg = eCUrlModel;
        this.frameCovImage = str3;
        this.shopId = str4;
        this.promotionSource = j2;
        this.status = i;
        this.title = str5;
        this.salesNum = num;
        this.price = l;
        this.frontCategoryId = l2;
        this.frontCategoryName = str6;
        this.firstCategoryId = l3;
        this.firstCategoryName = str7;
        this.channelId = str8;
        this.channelType = num2;
        this.isDirectSubmitOrder = bool;
        this.bizCampaignType = str9;
        this.nGroupBuyToken = str10;
        this.isOptCode = bool2;
    }
}
