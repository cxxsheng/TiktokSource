package com.ss.android.ugc.aweme.enterprise.messagecard.model.product;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat.CoverUrl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ShopProduct implements Serializable {

    @SerializedName("activity_desc")
    public final List<String> activityDesc;

    @SerializedName("check_status")
    public final Integer checkStatus;

    @SerializedName("create_time")
    public final Integer createTime;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("discount_price")
    public final String discountPrice;

    @SerializedName("effective_min_price")
    public final String effectivePrice;

    @SerializedName("img")
    public final String img;

    @SerializedName("market_price")
    public final String marketPrice;

    @SerializedName("name")
    public final String name;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("recommend_remark")
    public final String recommendRemark;

    @SerializedName("schema")
    public final String scheme;

    @SerializedName("sell_num")
    public final Integer sellNum;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("stock_num")
    public final Integer stockNum;

    @SerializedName("update_time")
    public final Integer updateTime;

    public final ShopProduct copy(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, Integer num4, List<String> list, Integer num5, Integer num6, String str7, String str8, String str9) {
        return new ShopProduct(str, str2, str3, str4, str5, num, num2, num3, str6, num4, list, num5, num6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopProduct)) {
            return false;
        }
        ShopProduct shopProduct = (ShopProduct) obj;
        return Intrinsics.areEqual(this.productId, shopProduct.productId) && Intrinsics.areEqual(this.marketPrice, shopProduct.marketPrice) && Intrinsics.areEqual(this.discountPrice, shopProduct.discountPrice) && Intrinsics.areEqual(this.img, shopProduct.img) && Intrinsics.areEqual(this.name, shopProduct.name) && Intrinsics.areEqual(this.sellNum, shopProduct.sellNum) && Intrinsics.areEqual(this.createTime, shopProduct.createTime) && Intrinsics.areEqual(this.updateTime, shopProduct.updateTime) && Intrinsics.areEqual(this.description, shopProduct.description) && Intrinsics.areEqual(this.stockNum, shopProduct.stockNum) && Intrinsics.areEqual(this.activityDesc, shopProduct.activityDesc) && Intrinsics.areEqual(this.status, shopProduct.status) && Intrinsics.areEqual(this.checkStatus, shopProduct.checkStatus) && Intrinsics.areEqual(this.recommendRemark, shopProduct.recommendRemark) && Intrinsics.areEqual(this.effectivePrice, shopProduct.effectivePrice) && Intrinsics.areEqual(this.scheme, shopProduct.scheme);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.marketPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.discountPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.img;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.sellNum;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.createTime;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.updateTime;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.description;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.stockNum;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        List<String> list = this.activityDesc;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num5 = this.status;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.checkStatus;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str7 = this.recommendRemark;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.effectivePrice;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.scheme;
        return iHashCode15 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ShopProduct(productId=" + this.productId + ", marketPrice=" + this.marketPrice + ", discountPrice=" + this.discountPrice + ", img=" + this.img + ", name=" + this.name + ", sellNum=" + this.sellNum + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", description=" + this.description + ", stockNum=" + this.stockNum + ", activityDesc=" + this.activityDesc + ", status=" + this.status + ", checkStatus=" + this.checkStatus + ", recommendRemark=" + this.recommendRemark + ", effectivePrice=" + this.effectivePrice + ", scheme=" + this.scheme + ')';
    }

    public final List<String> getActivityDesc() {
        return this.activityDesc;
    }

    public final Integer getCheckStatus() {
        return this.checkStatus;
    }

    public final Integer getCreateTime() {
        return this.createTime;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getEffectivePrice() {
        return this.effectivePrice;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getMarketPrice() {
        return this.marketPrice;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRecommendRemark() {
        return this.recommendRemark;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final Integer getSellNum() {
        return this.sellNum;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getStockNum() {
        return this.stockNum;
    }

    public final Integer getUpdateTime() {
        return this.updateTime;
    }

    public ShopProduct() {
        this(null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null);
    }

    public final ProductContent toProductContent(String str) {
        String str2 = this.img;
        if (str2 == null) {
            return null;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
        String str3 = this.name;
        CoverUrl coverUrl = new CoverUrl(null, listListOf);
        String str4 = this.recommendRemark;
        String str5 = this.productId;
        return new ProductContent(str3, coverUrl, str4, str5, str5, this.effectivePrice, str);
    }

    public ShopProduct(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, String str6, Integer num4, List<String> list, Integer num5, Integer num6, String str7, String str8, String str9) {
        this.productId = str;
        this.marketPrice = str2;
        this.discountPrice = str3;
        this.img = str4;
        this.name = str5;
        this.sellNum = num;
        this.createTime = num2;
        this.updateTime = num3;
        this.description = str6;
        this.stockNum = num4;
        this.activityDesc = list;
        this.status = num5;
        this.checkStatus = num6;
        this.recommendRemark = str7;
        this.effectivePrice = str8;
        this.scheme = str9;
    }
}
