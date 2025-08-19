package com.bytedance.bdlocation.scan.gps;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes41.dex */
public class BDGpsInfo {

    @SerializedName("accuracy")
    public float accuracy;

    @SerializedName("altitude")
    public double altitude;

    @SerializedName("bearing_accuracy")
    public float bearingAccuracyDegrees;

    @SerializedName("callback_clock")
    public long callbackClock;

    @SerializedName("coordinate_system")
    public String coordinateSystem;

    @SerializedName("elapsed_realtime")
    public long elapsedRealtimeNanos;

    @SerializedName("elapsed_realtime_uncertainty")
    public double elapsedRealtimeUncertaintyNanos;

    @SerializedName("latitude")
    public double latitude;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("longitude")
    public double longitude;

    @SerializedName("orientation")
    public float orientation;

    @SerializedName("provider")
    public String provider;

    @SerializedName("real_timestamp")
    public long realTimestamp;

    @SerializedName("satellite_num")
    public Integer satelliteNum;

    @SerializedName("snr")
    public List<Float> snr;

    @SerializedName("speed")
    public float speed;

    @SerializedName("speed_accuracy")
    public float speedAccuracyMetersPerSecond;

    @SerializedName("sys_extra")
    public String sysExtras;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("altitude_accuracy")
    public float verticalAccuracyMeters;

    public BDGpsInfo() {
    }

    public BDGpsInfo(BDGpsInfo bDGpsInfo, BDGnssInfo bDGnssInfo) {
        this.logId = bDGpsInfo.logId;
        this.longitude = bDGpsInfo.longitude;
        this.latitude = bDGpsInfo.latitude;
        this.accuracy = bDGpsInfo.accuracy;
        this.coordinateSystem = bDGpsInfo.coordinateSystem;
        this.provider = bDGpsInfo.provider;
        this.speed = bDGpsInfo.speed;
        this.orientation = bDGpsInfo.orientation;
        this.altitude = bDGpsInfo.altitude;
        this.timestamp = bDGpsInfo.timestamp;
        this.realTimestamp = bDGpsInfo.realTimestamp;
        this.elapsedRealtimeNanos = bDGpsInfo.elapsedRealtimeNanos;
        this.elapsedRealtimeUncertaintyNanos = bDGpsInfo.elapsedRealtimeUncertaintyNanos;
        this.verticalAccuracyMeters = bDGpsInfo.verticalAccuracyMeters;
        this.bearingAccuracyDegrees = bDGpsInfo.bearingAccuracyDegrees;
        this.speedAccuracyMetersPerSecond = bDGpsInfo.speedAccuracyMetersPerSecond;
        this.sysExtras = bDGpsInfo.sysExtras;
        this.callbackClock = bDGpsInfo.callbackClock;
        this.satelliteNum = Integer.valueOf(bDGnssInfo.satelliteNum);
        this.snr = bDGnssInfo.snr;
    }
}
