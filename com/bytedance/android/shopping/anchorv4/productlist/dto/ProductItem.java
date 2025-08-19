package com.bytedance.android.shopping.anchorv4.productlist.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductItem implements Serializable {

    @SerializedName("cover")
    public final String cover;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("is_pop_card")
    public boolean isPopCard;

    @SerializedName("log_extra")
    public final Object log_extra;

    @SerializedName("min_price")
    public Long minPrice;

    @SerializedName("pre_detail_img")
    public final String preDetailImg;

    @SerializedName("price_str")
    public String priceStr;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    public final ProductItem copy(String str, String str2, String str3, String str4, Long l, String str5, String str6, boolean z, Object obj) {
        return new ProductItem(str, str2, str3, str4, l, str5, str6, z, obj);
    }

    public int hashCode() {
        String str = this.promotionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cover;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.preDetailImg;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.minPrice;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.priceStr;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.detailUrl;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.isPopCard ? 1231 : 1237)) * 31;
        Object obj = this.log_extra;
        return iHashCode7 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductItem(promotionId=");
        sb.append(this.promotionId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", preDetailImg=");
        sb.append(this.preDetailImg);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(", priceStr=");
        sb.append(this.priceStr);
        sb.append(", detailUrl=");
        sb.append(this.detailUrl);
        sb.append(", isPopCard=");
        sb.append(this.isPopCard);
        sb.append(", log_extra=");
        sb.append(this.log_extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final Object getLog_extra() {
        return this.log_extra;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPreDetailImg() {
        return this.preDetailImg;
    }

    public final String getPriceStr() {
        return this.priceStr;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final boolean isPopCard() {
        return this.isPopCard;
    }

    public ProductItem() {
        this(null, null, null, null, null, null, null, false, null);
    }

    public final void setMinPrice(Long l) {
        this.minPrice = l;
    }

    public final void setPopCard(boolean z) {
        this.isPopCard = z;
    }

    public final void setPriceStr(String str) {
        this.priceStr = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ProductItem)) {
            return false;
        }
        return Intrinsics.areEqual(this.productId, ((ProductItem) obj).productId);
    }

    public ProductItem(String str, String str2, String str3, String str4, Long l, String str5, String str6, boolean z, Object obj) {
        this.promotionId = str;
        this.productId = str2;
        this.cover = str3;
        this.preDetailImg = str4;
        this.minPrice = l;
        this.priceStr = str5;
        this.detailUrl = str6;
        this.isPopCard = z;
        this.log_extra = obj;
    }
}
