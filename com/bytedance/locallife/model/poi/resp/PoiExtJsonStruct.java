package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiExtJsonStruct implements Serializable {

    @SerializedName("distance_meters_bury")
    public final String distanceMeter;

    @SerializedName("item_ext")
    public final PoiItemExtStruct poiItemExtStruct;

    @SerializedName("product_bizline_bury")
    public final String productBizline;

    @SerializedName("product_type_bury")
    public final String productType;

    @SerializedName("service_type_bury")
    public final String serviceType;

    public final PoiExtJsonStruct copy(PoiItemExtStruct poiItemExtStruct, String str, String str2, String str3, String str4) {
        return new PoiExtJsonStruct(poiItemExtStruct, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiExtJsonStruct)) {
            return false;
        }
        PoiExtJsonStruct poiExtJsonStruct = (PoiExtJsonStruct) obj;
        return Intrinsics.areEqual(this.poiItemExtStruct, poiExtJsonStruct.poiItemExtStruct) && Intrinsics.areEqual(this.serviceType, poiExtJsonStruct.serviceType) && Intrinsics.areEqual(this.productType, poiExtJsonStruct.productType) && Intrinsics.areEqual(this.productBizline, poiExtJsonStruct.productBizline) && Intrinsics.areEqual(this.distanceMeter, poiExtJsonStruct.distanceMeter);
    }

    public int hashCode() {
        PoiItemExtStruct poiItemExtStruct = this.poiItemExtStruct;
        int iHashCode = (poiItemExtStruct == null ? 0 : poiItemExtStruct.hashCode()) * 31;
        String str = this.serviceType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productBizline;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.distanceMeter;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiExtJsonStruct(poiItemExtStruct=");
        sb.append(this.poiItemExtStruct);
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(", productType=");
        sb.append(this.productType);
        sb.append(", productBizline=");
        sb.append(this.productBizline);
        sb.append(", distanceMeter=");
        sb.append(this.distanceMeter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDistanceMeter() {
        return this.distanceMeter;
    }

    public final PoiItemExtStruct getPoiItemExtStruct() {
        return this.poiItemExtStruct;
    }

    public final String getProductBizline() {
        return this.productBizline;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public PoiExtJsonStruct() {
        this(null, null, null, null, null);
    }

    public PoiExtJsonStruct(PoiItemExtStruct poiItemExtStruct, String str, String str2, String str3, String str4) {
        this.poiItemExtStruct = poiItemExtStruct;
        this.serviceType = str;
        this.productType = str2;
        this.productBizline = str3;
        this.distanceMeter = str4;
    }
}
