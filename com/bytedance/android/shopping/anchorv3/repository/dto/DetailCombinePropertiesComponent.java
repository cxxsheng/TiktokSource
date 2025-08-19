package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DetailCombinePropertiesComponent implements Serializable {

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("product_formats")
    public final HashMap<String, ProductFormatGroup> products;

    @SerializedName("skus")
    public final List<DetailCombinePropertiesSkusStruct> skus;

    public final DetailCombinePropertiesComponent copy(String str, List<DetailCombinePropertiesSkusStruct> list, HashMap<String, ProductFormatGroup> map) {
        return new DetailCombinePropertiesComponent(str, list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailCombinePropertiesComponent)) {
            return false;
        }
        DetailCombinePropertiesComponent detailCombinePropertiesComponent = (DetailCombinePropertiesComponent) obj;
        return Intrinsics.areEqual(this.jumpUrl, detailCombinePropertiesComponent.jumpUrl) && Intrinsics.areEqual(this.skus, detailCombinePropertiesComponent.skus) && Intrinsics.areEqual(this.products, detailCombinePropertiesComponent.products);
    }

    public int hashCode() {
        String str = this.jumpUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DetailCombinePropertiesSkusStruct> list = this.skus;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        HashMap<String, ProductFormatGroup> map = this.products;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailCombinePropertiesComponent(jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", skus=");
        sb.append(this.skus);
        sb.append(", products=");
        sb.append(this.products);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final HashMap<String, ProductFormatGroup> getProducts() {
        return this.products;
    }

    public final List<DetailCombinePropertiesSkusStruct> getSkus() {
        return this.skus;
    }

    public DetailCombinePropertiesComponent() {
        this(null, null, null);
    }

    public DetailCombinePropertiesComponent(String str, List<DetailCombinePropertiesSkusStruct> list, HashMap<String, ProductFormatGroup> map) {
        this.jumpUrl = str;
        this.skus = list;
        this.products = map;
    }
}
