package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuProductDetailParam implements Serializable {
    public final String productId;
    public final String promotionId;

    public final SkuProductDetailParam copy(String str, String str2) {
        return new SkuProductDetailParam(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuProductDetailParam)) {
            return false;
        }
        SkuProductDetailParam skuProductDetailParam = (SkuProductDetailParam) obj;
        return Intrinsics.areEqual(this.productId, skuProductDetailParam.productId) && Intrinsics.areEqual(this.promotionId, skuProductDetailParam.promotionId);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuProductDetailParam(productId=");
        sb.append(this.productId);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public SkuProductDetailParam() {
        this(null, null);
    }

    public SkuProductDetailParam(String str, String str2) {
        this.productId = str;
        this.promotionId = str2;
    }
}
