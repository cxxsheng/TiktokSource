package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SkuSubProductsStruct implements Serializable {

    @SerializedName("combining_num")
    public final int combiningNum;

    @SerializedName("product_id")
    public final String productId;

    public final SkuSubProductsStruct copy(String str, int i) {
        return new SkuSubProductsStruct(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuSubProductsStruct)) {
            return false;
        }
        SkuSubProductsStruct skuSubProductsStruct = (SkuSubProductsStruct) obj;
        return Intrinsics.areEqual(this.productId, skuSubProductsStruct.productId) && this.combiningNum == skuSubProductsStruct.combiningNum;
    }

    public int hashCode() {
        String str = this.productId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.combiningNum;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuSubProductsStruct(productId=");
        sb.append(this.productId);
        sb.append(", combiningNum=");
        sb.append(this.combiningNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCombiningNum() {
        return this.combiningNum;
    }

    public final String getProductId() {
        return this.productId;
    }

    public SkuSubProductsStruct() {
        this(null, 1);
    }

    public SkuSubProductsStruct(String str, int i) {
        this.productId = str;
        this.combiningNum = i;
    }
}
