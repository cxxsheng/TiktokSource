package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RefreshData {

    @SerializedName("landing_key")
    public String landingKey;

    @SerializedName("landing_status")
    public Integer landingStatus;

    @SerializedName("order_id")
    public String orderId;

    @SerializedName("poi_id")
    public String poiId;

    public final RefreshData copy(String str, Integer num, String str2, String str3) {
        return new RefreshData(str, num, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefreshData)) {
            return false;
        }
        RefreshData refreshData = (RefreshData) obj;
        return Intrinsics.areEqual(this.landingKey, refreshData.landingKey) && Intrinsics.areEqual(this.landingStatus, refreshData.landingStatus) && Intrinsics.areEqual(this.orderId, refreshData.orderId) && Intrinsics.areEqual(this.poiId, refreshData.poiId);
    }

    public int hashCode() {
        String str = this.landingKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.landingStatus;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.orderId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.poiId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshData(landingKey=");
        sb.append(this.landingKey);
        sb.append(", landingStatus=");
        sb.append(this.landingStatus);
        sb.append(", orderId=");
        sb.append(this.orderId);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLandingKey() {
        return this.landingKey;
    }

    public final Integer getLandingStatus() {
        return this.landingStatus;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public RefreshData() {
        this(null, 0, null, null);
    }

    public final void setLandingKey(String str) {
        this.landingKey = str;
    }

    public final void setLandingStatus(Integer num) {
        this.landingStatus = num;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public RefreshData(String str, Integer num, String str2, String str3) {
        this.landingKey = str;
        this.landingStatus = num;
        this.orderId = str2;
        this.poiId = str3;
    }
}
