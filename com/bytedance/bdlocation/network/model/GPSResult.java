package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class GPSResult {

    @SerializedName("Accuracy")
    public String accuracy;

    @SerializedName("Altitude")
    public String altitude;

    @SerializedName("AltitudeAccurary")
    public String altitudeAccurary;

    @SerializedName("CoordinateSystem")
    public String coordinateSystem;

    @SerializedName("Latitude")
    public double latitude;

    @SerializedName("Source")
    public int locateType;

    @SerializedName("Longitude")
    public double longitude;

    @SerializedName("Timestamp")
    public String timestamp;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GPSResult{accuracy='");
        sb.append(this.accuracy);
        sb.append('\'');
        sb.append(", altitude='");
        sb.append(this.altitude);
        sb.append('\'');
        sb.append(", altitudeAccurary='");
        sb.append(this.altitudeAccurary);
        sb.append('\'');
        sb.append(", timestamp='");
        sb.append(this.timestamp);
        sb.append('\'');
        sb.append(", coordinateSystem='");
        sb.append(this.coordinateSystem);
        sb.append('\'');
        sb.append(", locateType='");
        sb.append(this.locateType);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
