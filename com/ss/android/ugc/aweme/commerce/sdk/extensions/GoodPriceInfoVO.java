package com.ss.android.ugc.aweme.commerce.sdk.extensions;

import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GoodPriceInfoVO implements Serializable {
    public final Long depositPrice;
    public final PromotionDiscountPrice discountPrice;
    public final Long marketPrice;
    public final Long maxPrice;
    public final Long minPrice;
    public final String pricePreText;

    public final GoodPriceInfoVO copy(Long l, Long l2, Long l3, PromotionDiscountPrice discountPrice, Long l4, String str) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        return new GoodPriceInfoVO(l, l2, l3, discountPrice, l4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodPriceInfoVO)) {
            return false;
        }
        GoodPriceInfoVO goodPriceInfoVO = (GoodPriceInfoVO) obj;
        return Intrinsics.areEqual(this.minPrice, goodPriceInfoVO.minPrice) && Intrinsics.areEqual(this.maxPrice, goodPriceInfoVO.maxPrice) && Intrinsics.areEqual(this.marketPrice, goodPriceInfoVO.marketPrice) && Intrinsics.areEqual(this.discountPrice, goodPriceInfoVO.discountPrice) && Intrinsics.areEqual(this.depositPrice, goodPriceInfoVO.depositPrice) && Intrinsics.areEqual(this.pricePreText, goodPriceInfoVO.pricePreText);
    }

    public int hashCode() {
        Long l = this.minPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.maxPrice;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.marketPrice;
        int iHashCode3 = (((iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.discountPrice.hashCode()) * 31;
        Long l4 = this.depositPrice;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.pricePreText;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodPriceInfoVO(minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", marketPrice=");
        sb.append(this.marketPrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(", depositPrice=");
        sb.append(this.depositPrice);
        sb.append(", pricePreText=");
        sb.append(this.pricePreText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDepositPrice() {
        return this.depositPrice;
    }

    public final PromotionDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPricePreText() {
        return this.pricePreText;
    }

    public GoodPriceInfoVO(Long l, Long l2, Long l3, PromotionDiscountPrice discountPrice, Long l4, String str) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        this.minPrice = l;
        this.maxPrice = l2;
        this.marketPrice = l3;
        this.discountPrice = discountPrice;
        this.depositPrice = l4;
        this.pricePreText = str;
    }
}
