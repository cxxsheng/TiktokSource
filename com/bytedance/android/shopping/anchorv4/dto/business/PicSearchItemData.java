package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PicSearchItemData implements Serializable {

    @SerializedName("product_info")
    public final ProductInfo productInfo;

    public final PicSearchItemData copy(ProductInfo productInfo) {
        return new PicSearchItemData(productInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PicSearchItemData) && Intrinsics.areEqual(this.productInfo, ((PicSearchItemData) obj).productInfo);
    }

    public int hashCode() {
        ProductInfo productInfo = this.productInfo;
        if (productInfo == null) {
            return 0;
        }
        return productInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicSearchItemData(productInfo=");
        sb.append(this.productInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ProductInfo getProductInfo() {
        return this.productInfo;
    }

    public PicSearchItemData() {
        this(null);
    }

    public PicSearchItemData(ProductInfo productInfo) {
        this.productInfo = productInfo;
    }
}
