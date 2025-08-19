package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DetailCombinePropertiesSkusStruct implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("name")
    public final String name;

    @SerializedName("pic")
    public final ECUrlModel pic;

    @SerializedName("sub_products")
    public final List<SkuSubProductsStruct> subProducts;

    public final DetailCombinePropertiesSkusStruct copy(String str, String str2, ECUrlModel eCUrlModel, List<SkuSubProductsStruct> list) {
        return new DetailCombinePropertiesSkusStruct(str, str2, eCUrlModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailCombinePropertiesSkusStruct)) {
            return false;
        }
        DetailCombinePropertiesSkusStruct detailCombinePropertiesSkusStruct = (DetailCombinePropertiesSkusStruct) obj;
        return Intrinsics.areEqual(this.id, detailCombinePropertiesSkusStruct.id) && Intrinsics.areEqual(this.name, detailCombinePropertiesSkusStruct.name) && Intrinsics.areEqual(this.pic, detailCombinePropertiesSkusStruct.pic) && Intrinsics.areEqual(this.subProducts, detailCombinePropertiesSkusStruct.subProducts);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.pic;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        List<SkuSubProductsStruct> list = this.subProducts;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailCombinePropertiesSkusStruct(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", pic=");
        sb.append(this.pic);
        sb.append(", subProducts=");
        sb.append(this.subProducts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ECUrlModel getPic() {
        return this.pic;
    }

    public final List<SkuSubProductsStruct> getSubProducts() {
        return this.subProducts;
    }

    public DetailCombinePropertiesSkusStruct() {
        this(null, null, null, null);
    }

    public DetailCombinePropertiesSkusStruct(String str, String str2, ECUrlModel eCUrlModel, List<SkuSubProductsStruct> list) {
        this.id = str;
        this.name = str2;
        this.pic = eCUrlModel;
        this.subProducts = list;
    }
}
