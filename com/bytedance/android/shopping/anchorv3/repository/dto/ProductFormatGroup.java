package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFormatGroup implements Serializable {

    @SerializedName("group_name")
    public final String groupName;

    @SerializedName("format")
    public final List<ProductFormat> productFormat;

    public final ProductFormatGroup copy(String str, List<ProductFormat> list) {
        return new ProductFormatGroup(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFormatGroup)) {
            return false;
        }
        ProductFormatGroup productFormatGroup = (ProductFormatGroup) obj;
        return Intrinsics.areEqual(this.groupName, productFormatGroup.groupName) && Intrinsics.areEqual(this.productFormat, productFormatGroup.productFormat);
    }

    public int hashCode() {
        String str = this.groupName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ProductFormat> list = this.productFormat;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductFormatGroup(groupName=");
        sb.append(this.groupName);
        sb.append(", productFormat=");
        sb.append(this.productFormat);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final List<ProductFormat> getProductFormat() {
        return this.productFormat;
    }

    public ProductFormatGroup() {
        this(null, null);
    }

    public ProductFormatGroup(String str, List<ProductFormat> list) {
        this.groupName = str;
        this.productFormat = list;
    }
}
