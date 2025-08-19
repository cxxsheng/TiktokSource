package com.bytedance.android.shopping.anchorv4.voavhs.detailhead;

import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4SubProduct implements Serializable {
    public final int combineNum;
    public final ProductFormatGroup productFormatGroup;
    public final String subProductId;

    public final AnchorV4SubProduct copy(int i, String str, ProductFormatGroup productFormatGroup) {
        return new AnchorV4SubProduct(i, str, productFormatGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4SubProduct)) {
            return false;
        }
        AnchorV4SubProduct anchorV4SubProduct = (AnchorV4SubProduct) obj;
        return this.combineNum == anchorV4SubProduct.combineNum && Intrinsics.areEqual(this.subProductId, anchorV4SubProduct.subProductId) && Intrinsics.areEqual(this.productFormatGroup, anchorV4SubProduct.productFormatGroup);
    }

    public int hashCode() {
        int i = this.combineNum * 31;
        String str = this.subProductId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ProductFormatGroup productFormatGroup = this.productFormatGroup;
        return iHashCode + (productFormatGroup != null ? productFormatGroup.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4SubProduct(combineNum=");
        sb.append(this.combineNum);
        sb.append(", subProductId=");
        sb.append(this.subProductId);
        sb.append(", productFormatGroup=");
        sb.append(this.productFormatGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCombineNum() {
        return this.combineNum;
    }

    public final ProductFormatGroup getProductFormatGroup() {
        return this.productFormatGroup;
    }

    public final String getSubProductId() {
        return this.subProductId;
    }

    public AnchorV4SubProduct() {
        this(0, "", null);
    }

    public AnchorV4SubProduct(int i, String str, ProductFormatGroup productFormatGroup) {
        this.combineNum = i;
        this.subProductId = str;
        this.productFormatGroup = productFormatGroup;
    }
}
