package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class Product {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final ProductExtra productExtra;

    @SerializedName("product_id")
    public final String productId;

    public final Product copy(String str, ProductExtra productExtra) {
        return new Product(str, productExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Product)) {
            return false;
        }
        Product product = (Product) obj;
        return Intrinsics.areEqual(this.productId, product.productId) && Intrinsics.areEqual(this.productExtra, product.productExtra);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ProductExtra productExtra = this.productExtra;
        return iHashCode + (productExtra != null ? productExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Product(productId=");
        sb.append(this.productId);
        sb.append(", productExtra=");
        sb.append(this.productExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ProductExtra getProductExtra() {
        return this.productExtra;
    }

    public final String getProductId() {
        return this.productId;
    }

    public Product() {
        this(null, null);
    }

    public Product(String str, ProductExtra productExtra) {
        this.productId = str;
        this.productExtra = productExtra;
    }
}
