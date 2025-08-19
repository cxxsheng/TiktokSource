package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.shopping.anchorv4.dto.elements.PriceElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBaseInfoDataModel implements Serializable {

    @SerializedName("discount_price")
    public final PriceElement discountPrice;

    @SerializedName("effective_price")
    public final PriceElement effectivePrice;

    @SerializedName("market_price")
    public final PriceElement marketPrice;

    @SerializedName("spec_id")
    public final String specId;

    public final SkuBaseInfoDataModel copy(String str, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3) {
        return new SkuBaseInfoDataModel(str, priceElement, priceElement2, priceElement3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuBaseInfoDataModel)) {
            return false;
        }
        SkuBaseInfoDataModel skuBaseInfoDataModel = (SkuBaseInfoDataModel) obj;
        return Intrinsics.areEqual(this.specId, skuBaseInfoDataModel.specId) && Intrinsics.areEqual(this.effectivePrice, skuBaseInfoDataModel.effectivePrice) && Intrinsics.areEqual(this.discountPrice, skuBaseInfoDataModel.discountPrice) && Intrinsics.areEqual(this.marketPrice, skuBaseInfoDataModel.marketPrice);
    }

    public int hashCode() {
        String str = this.specId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PriceElement priceElement = this.effectivePrice;
        int iHashCode2 = (iHashCode + (priceElement == null ? 0 : priceElement.hashCode())) * 31;
        PriceElement priceElement2 = this.discountPrice;
        int iHashCode3 = (iHashCode2 + (priceElement2 == null ? 0 : priceElement2.hashCode())) * 31;
        PriceElement priceElement3 = this.marketPrice;
        return iHashCode3 + (priceElement3 != null ? priceElement3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuBaseInfoDataModel(specId=");
        sb.append(this.specId);
        sb.append(", effectivePrice=");
        sb.append(this.effectivePrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(", marketPrice=");
        sb.append(this.marketPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PriceElement getDiscountPrice() {
        return this.discountPrice;
    }

    public final PriceElement getEffectivePrice() {
        return this.effectivePrice;
    }

    public final PriceElement getMarketPrice() {
        return this.marketPrice;
    }

    public final String getSpecId() {
        return this.specId;
    }

    public SkuBaseInfoDataModel() {
        this(null, null, null, null);
    }

    public SkuBaseInfoDataModel(String str, PriceElement priceElement, PriceElement priceElement2, PriceElement priceElement3) {
        this.specId = str;
        this.effectivePrice = priceElement;
        this.discountPrice = priceElement2;
        this.marketPrice = priceElement3;
    }
}
