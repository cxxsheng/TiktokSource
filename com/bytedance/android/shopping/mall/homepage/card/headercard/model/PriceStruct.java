package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class PriceStruct {

    @SerializedName("market_price")
    public final Double marketPrice;

    @SerializedName("max_price")
    public final Double maxPrice;

    @SerializedName("min_price")
    public final Double minPrice;

    @SerializedName("original_price")
    public final Double originalPrice;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("type_text")
    public final String typeText;

    public final PriceStruct copy(Integer num, Double d, Double d2, Double d3, String str, Double d4) {
        return new PriceStruct(num, d, d2, d3, str, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceStruct)) {
            return false;
        }
        PriceStruct priceStruct = (PriceStruct) obj;
        return Intrinsics.areEqual(this.type, priceStruct.type) && Intrinsics.areEqual((Object) this.minPrice, (Object) priceStruct.minPrice) && Intrinsics.areEqual((Object) this.maxPrice, (Object) priceStruct.maxPrice) && Intrinsics.areEqual((Object) this.marketPrice, (Object) priceStruct.marketPrice) && Intrinsics.areEqual(this.typeText, priceStruct.typeText) && Intrinsics.areEqual((Object) this.originalPrice, (Object) priceStruct.originalPrice);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.minPrice;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.maxPrice;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.marketPrice;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.typeText;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Double d4 = this.originalPrice;
        return iHashCode5 + (d4 != null ? d4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceStruct(type=");
        sb.append(this.type);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", marketPrice=");
        sb.append(this.marketPrice);
        sb.append(", typeText=");
        sb.append(this.typeText);
        sb.append(", originalPrice=");
        sb.append(this.originalPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double getMarketPrice() {
        return this.marketPrice;
    }

    public final Double getMaxPrice() {
        return this.maxPrice;
    }

    public final Double getMinPrice() {
        return this.minPrice;
    }

    public final Double getOriginalPrice() {
        return this.originalPrice;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getTypeText() {
        return this.typeText;
    }

    private final Double getPrice() {
        Double d = this.minPrice;
        if (d == null) {
            return this.marketPrice;
        }
        return d;
    }

    public PriceStruct() {
        this(null, null, null, null, null, null);
    }

    private final int getRealFormat(int i, double d, int i2) {
        if (((int) (d / 1000000)) > Math.pow(10.0d, i + 1)) {
            return 0;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPromoPrice(boolean z, int i, int i2) {
        T tRelease;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "0.0";
        Double price = getPrice();
        if (price != null) {
            double dDoubleValue = price.doubleValue();
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setGroupingUsed(false);
            numberInstance.setRoundingMode(RoundingMode.DOWN);
            double d = dDoubleValue / 100;
            if (d < 0.1d) {
                numberInstance.setMaximumFractionDigits(2);
                tRelease = numberInstance.format(dDoubleValue);
            } else if (dDoubleValue >= 1000000.0d && z) {
                double d2 = dDoubleValue / 1000000;
                numberInstance.setMaximumFractionDigits(getRealFormat(i, d2, i2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numberInstance.format(d2));
                sb.append((char) 19975);
                tRelease = StringBuilderCache.release(sb);
            } else {
                numberInstance.setMaximumFractionDigits(getRealFormat(i, d, i2));
                tRelease = numberInstance.format(d);
            }
            Intrinsics.checkNotNullExpressionValue(tRelease, "let(...)");
            objectRef.element = tRelease;
        }
        return (String) objectRef.element;
    }

    public PriceStruct(Integer num, Double d, Double d2, Double d3, String str, Double d4) {
        this.type = num;
        this.minPrice = d;
        this.maxPrice = d2;
        this.marketPrice = d3;
        this.typeText = str;
        this.originalPrice = d4;
    }
}
