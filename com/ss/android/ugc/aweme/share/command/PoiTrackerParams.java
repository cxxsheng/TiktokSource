package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiTrackerParams implements Serializable {

    @SerializedName("poi_city")
    public final String cityCode;

    @SerializedName("poi_backend_type")
    public final String poiBackendType;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("poi_device_samecity")
    public final String poiSameCity;

    @SerializedName("product_id")
    public final String productId;

    public final PoiTrackerParams copy(String str, String str2, String str3, String str4, String str5) {
        return new PoiTrackerParams(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTrackerParams)) {
            return false;
        }
        PoiTrackerParams poiTrackerParams = (PoiTrackerParams) obj;
        return Intrinsics.areEqual(this.poiBackendType, poiTrackerParams.poiBackendType) && Intrinsics.areEqual(this.poiId, poiTrackerParams.poiId) && Intrinsics.areEqual(this.poiSameCity, poiTrackerParams.poiSameCity) && Intrinsics.areEqual(this.cityCode, poiTrackerParams.cityCode) && Intrinsics.areEqual(this.productId, poiTrackerParams.productId);
    }

    public int hashCode() {
        String str = this.poiBackendType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiSameCity;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cityCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.productId;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTrackerParams(poiBackendType=");
        sb.append(this.poiBackendType);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(", poiSameCity=");
        sb.append(this.poiSameCity);
        sb.append(", cityCode=");
        sb.append(this.cityCode);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiSameCity() {
        return this.poiSameCity;
    }

    public final String getProductId() {
        return this.productId;
    }

    public PoiTrackerParams() {
        this("", "", "", "", "");
    }

    public PoiTrackerParams(String str, String str2, String str3, String str4, String str5) {
        this.poiBackendType = str;
        this.poiId = str2;
        this.poiSameCity = str3;
        this.cityCode = str4;
        this.productId = str5;
    }
}
