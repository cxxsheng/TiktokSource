package com.ss.android.ugc.aweme.poi.rate.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiTagRateOrderStruct implements Serializable {

    @SerializedName("order_id")
    public final String orderId;

    @SerializedName("spu_name")
    public final String spuName;

    public final PoiTagRateOrderStruct copy(String str, String str2) {
        return new PoiTagRateOrderStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateOrderStruct)) {
            return false;
        }
        PoiTagRateOrderStruct poiTagRateOrderStruct = (PoiTagRateOrderStruct) obj;
        return Intrinsics.areEqual(this.orderId, poiTagRateOrderStruct.orderId) && Intrinsics.areEqual(this.spuName, poiTagRateOrderStruct.spuName);
    }

    public int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.spuName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateOrderStruct(orderId=");
        sb.append(this.orderId);
        sb.append(", spuName=");
        sb.append(this.spuName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getSpuName() {
        return this.spuName;
    }

    public PoiTagRateOrderStruct() {
        this(null, null);
    }

    public PoiTagRateOrderStruct(String str, String str2) {
        this.orderId = str;
        this.spuName = str2;
    }
}
