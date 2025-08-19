package com.bytedance.bdlocation.scan.gps;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes41.dex */
public class BDGnssInfo {

    @SerializedName("callback_clock")
    public long callbackClock;

    @SerializedName("satellite_num")
    public int satelliteNum;

    @SerializedName("snr")
    public List<Float> snr;

    @SerializedName("timestamp")
    public long timestamp;
}
