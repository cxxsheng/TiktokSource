package com.bytedance.android.xr.xrsdk_api.base.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public class XRPerformanceMonitorConfig {

    @SerializedName("polling_interval")
    public long pollingInterval = 30000;

    @SerializedName("fps_measure_duration")
    public long fpsMeasureDuration = 1000;
}
