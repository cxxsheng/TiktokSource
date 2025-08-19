package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImExtraTrackParams implements Serializable {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("poi_device_samecity")
    public String isSameCity;

    @SerializedName("order_id")
    public final String orderId;

    @SerializedName("poi_backend_type")
    public String poiBackendType;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("service_type")
    public String serviceType;

    @SerializedName("supplier_id")
    public String supplierId;

    public final ImExtraTrackParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new ImExtraTrackParams(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImExtraTrackParams)) {
            return false;
        }
        ImExtraTrackParams imExtraTrackParams = (ImExtraTrackParams) obj;
        return Intrinsics.areEqual(this.poiId, imExtraTrackParams.poiId) && Intrinsics.areEqual(this.poiBackendType, imExtraTrackParams.poiBackendType) && Intrinsics.areEqual(this.isSameCity, imExtraTrackParams.isSameCity) && Intrinsics.areEqual(this.productId, imExtraTrackParams.productId) && Intrinsics.areEqual(this.supplierId, imExtraTrackParams.supplierId) && Intrinsics.areEqual(this.serviceType, imExtraTrackParams.serviceType) && Intrinsics.areEqual(this.enterFrom, imExtraTrackParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, imExtraTrackParams.enterMethod) && Intrinsics.areEqual(this.orderId, imExtraTrackParams.orderId);
    }

    public int hashCode() {
        String str = this.poiId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiBackendType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isSameCity;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.supplierId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serviceType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.enterFrom;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.enterMethod;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.orderId;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImExtraTrackParams(poiId=");
        sb.append(this.poiId);
        sb.append(", poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(", isSameCity=");
        sb.append(this.isSameCity);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", supplierId=");
        sb.append(this.supplierId);
        sb.append(", serviceType=");
        sb.append(this.serviceType);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final String getSupplierId() {
        return this.supplierId;
    }

    public final String isSameCity() {
        return this.isSameCity;
    }

    public ImExtraTrackParams() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setPoiBackendType(String str) {
        this.poiBackendType = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setSameCity(String str) {
        this.isSameCity = str;
    }

    public final void setServiceType(String str) {
        this.serviceType = str;
    }

    public final void setSupplierId(String str) {
        this.supplierId = str;
    }

    public ImExtraTrackParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.poiId = str;
        this.poiBackendType = str2;
        this.isSameCity = str3;
        this.productId = str4;
        this.supplierId = str5;
        this.serviceType = str6;
        this.enterFrom = str7;
        this.enterMethod = str8;
        this.orderId = str9;
    }
}
