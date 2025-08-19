package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SpuInfoCell implements Serializable {

    @SerializedName("discount_info")
    public final String discountInfo;

    @SerializedName("origin_price")
    public final Long originPrice;

    @SerializedName("price")
    public final Long price;

    @SerializedName("spu_activity_struct")
    public final SpuActivityStruct spuActivityStruct;

    @SerializedName("spu_name")
    public final String spuName;

    public final SpuInfoCell copy(Long l, Long l2, String str, String str2, SpuActivityStruct spuActivityStruct) {
        return new SpuInfoCell(l, l2, str, str2, spuActivityStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuInfoCell)) {
            return false;
        }
        SpuInfoCell spuInfoCell = (SpuInfoCell) obj;
        return Intrinsics.areEqual(this.originPrice, spuInfoCell.originPrice) && Intrinsics.areEqual(this.price, spuInfoCell.price) && Intrinsics.areEqual(this.spuName, spuInfoCell.spuName) && Intrinsics.areEqual(this.discountInfo, spuInfoCell.discountInfo) && Intrinsics.areEqual(this.spuActivityStruct, spuInfoCell.spuActivityStruct);
    }

    public int hashCode() {
        Long l = this.originPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.price;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.spuName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.discountInfo;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SpuActivityStruct spuActivityStruct = this.spuActivityStruct;
        return iHashCode4 + (spuActivityStruct != null ? spuActivityStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuInfoCell(originPrice=");
        sb.append(this.originPrice);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", spuName=");
        sb.append(this.spuName);
        sb.append(", discountInfo=");
        sb.append(this.discountInfo);
        sb.append(", spuActivityStruct=");
        sb.append(this.spuActivityStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final Long getOriginPrice() {
        return this.originPrice;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final SpuActivityStruct getSpuActivityStruct() {
        return this.spuActivityStruct;
    }

    public final String getSpuName() {
        return this.spuName;
    }

    public SpuInfoCell() {
        this(null, null, null, null, null);
    }

    public SpuInfoCell(Long l, Long l2, String str, String str2, SpuActivityStruct spuActivityStruct) {
        this.originPrice = l;
        this.price = l2;
        this.spuName = str;
        this.discountInfo = str2;
        this.spuActivityStruct = spuActivityStruct;
    }
}
