package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class BdLBSResult {

    @SerializedName("BaseResp")
    public BaseResp baseResp;

    @SerializedName("DeviceIdLocation")
    public LocationResult deviceIdLocation;

    @SerializedName("GPSLocation")
    public LocationResult gpsLocation;

    @SerializedName("IPLocation")
    public LocationResult ipLocation;

    @SerializedName("Location")
    public LocationResult location;

    @SerializedName("UserSelectedLocation")
    public LocationResult userSelectedLocation;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdLBSResult{location=");
        sb.append(this.location);
        sb.append(", ipLocation=");
        sb.append(this.ipLocation);
        sb.append(", deviceIdLocation=");
        sb.append(this.deviceIdLocation);
        sb.append(", userSelectedLocation=");
        sb.append(this.userSelectedLocation);
        sb.append(", gpsLocation=");
        sb.append(this.gpsLocation);
        sb.append(", baseResp=");
        sb.append(this.baseResp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
