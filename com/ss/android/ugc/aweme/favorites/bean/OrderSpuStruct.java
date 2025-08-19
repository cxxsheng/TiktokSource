package com.ss.android.ugc.aweme.favorites.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OrderSpuStruct {
    public final Integer bizline;

    @SerializedName("spu_info")
    public final PoiSpuStruct spuInfo;

    @SerializedName("spu_num")
    public final int spuNum;

    @SerializedName("unit_price")
    public final long unitPrice;

    public final OrderSpuStruct copy(PoiSpuStruct poiSpuStruct, long j, int i, Integer num) {
        return new OrderSpuStruct(poiSpuStruct, j, i, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSpuStruct)) {
            return false;
        }
        OrderSpuStruct orderSpuStruct = (OrderSpuStruct) obj;
        return Intrinsics.areEqual(this.spuInfo, orderSpuStruct.spuInfo) && this.unitPrice == orderSpuStruct.unitPrice && this.spuNum == orderSpuStruct.spuNum && Intrinsics.areEqual(this.bizline, orderSpuStruct.bizline);
    }

    public int hashCode() {
        PoiSpuStruct poiSpuStruct = this.spuInfo;
        int iHashCode = poiSpuStruct == null ? 0 : poiSpuStruct.hashCode();
        long j = this.unitPrice;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.spuNum) * 31;
        Integer num = this.bizline;
        return i + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSpuStruct(spuInfo=");
        sb.append(this.spuInfo);
        sb.append(", unitPrice=");
        sb.append(this.unitPrice);
        sb.append(", spuNum=");
        sb.append(this.spuNum);
        sb.append(", bizline=");
        sb.append(this.bizline);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBizline() {
        return this.bizline;
    }

    public final PoiSpuStruct getSpuInfo() {
        return this.spuInfo;
    }

    public final int getSpuNum() {
        return this.spuNum;
    }

    public final long getUnitPrice() {
        return this.unitPrice;
    }

    public OrderSpuStruct() {
        this(null, 0L, 0, null);
    }

    public OrderSpuStruct(PoiSpuStruct poiSpuStruct, long j, int i, Integer num) {
        this.spuInfo = poiSpuStruct;
        this.unitPrice = j;
        this.spuNum = i;
        this.bizline = num;
    }
}
