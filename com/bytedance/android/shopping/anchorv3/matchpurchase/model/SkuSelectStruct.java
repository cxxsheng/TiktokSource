package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuSelectStruct implements Serializable {

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("sku_id")
    public final String skuId;

    public final SkuSelectStruct copy(String str, String str2, String str3) {
        return new SkuSelectStruct(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuSelectStruct)) {
            return false;
        }
        SkuSelectStruct skuSelectStruct = (SkuSelectStruct) obj;
        return Intrinsics.areEqual(this.productId, skuSelectStruct.productId) && Intrinsics.areEqual(this.promotionId, skuSelectStruct.promotionId) && Intrinsics.areEqual(this.skuId, skuSelectStruct.skuId);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.skuId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuSelectStruct(productId=");
        sb.append(this.productId);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public SkuSelectStruct() {
        this(null, null, null);
    }

    public SkuSelectStruct(String str, String str2, String str3) {
        this.productId = str;
        this.promotionId = str2;
        this.skuId = str3;
    }
}
