package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceInfo implements Serializable {

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_price")
    public final Long minPrice;

    @SerializedName("price_in_string")
    public final String priceInString;

    public final PriceInfo copy(Long l, Long l2, String str) {
        return new PriceInfo(l, l2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) obj;
        return Intrinsics.areEqual(this.minPrice, priceInfo.minPrice) && Intrinsics.areEqual(this.maxPrice, priceInfo.maxPrice) && Intrinsics.areEqual(this.priceInString, priceInfo.priceInString);
    }

    public int hashCode() {
        Long l = this.minPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.maxPrice;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.priceInString;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceInfo(minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", priceInString=");
        sb.append(this.priceInString);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPriceInString() {
        return this.priceInString;
    }

    public PriceInfo() {
        this(null, null, "");
    }

    public PriceInfo(Long l, Long l2, String str) {
        this.minPrice = l;
        this.maxPrice = l2;
        this.priceInString = str;
    }
}
