package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductInfo implements Serializable {

    @SerializedName("gid")
    public final String gid;

    @SerializedName("img")
    public final String img;

    @SerializedName("name")
    public final String name;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("show_price")
    public final Long showPrice;

    public final ProductInfo copy(String str, String str2, String str3, String str4, Long l) {
        return new ProductInfo(str, str2, str3, str4, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        return Intrinsics.areEqual(this.gid, productInfo.gid) && Intrinsics.areEqual(this.name, productInfo.name) && Intrinsics.areEqual(this.img, productInfo.img) && Intrinsics.areEqual(this.schema, productInfo.schema) && Intrinsics.areEqual(this.showPrice, productInfo.showPrice);
    }

    public int hashCode() {
        String str = this.gid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.img;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.showPrice;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductInfo(gid=");
        sb.append(this.gid);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", img=");
        sb.append(this.img);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", showPrice=");
        sb.append(this.showPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGid() {
        return this.gid;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Long getShowPrice() {
        return this.showPrice;
    }

    public ProductInfo() {
        this(null, null, null, null, 0L);
    }

    public ProductInfo(String str, String str2, String str3, String str4, Long l) {
        this.gid = str;
        this.name = str2;
        this.img = str3;
        this.schema = str4;
        this.showPrice = l;
    }
}
