package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartHARExperiment$SmartHarModel extends SmartSceneConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("is_multi_task")
    public boolean isMultiTask;

    @SerializedName("ml_sdk_url")
    public String mlSdkPackageUrl;

    @SerializedName("opt_sensor_data_thread")
    public boolean optSensorDataThread;

    @SerializedName("opt_sensor_register")
    public boolean optSensorRegister;

    @SerializedName("use_smooth")
    public boolean useSmooth;

    @SerializedName("pitaya_business_name")
    public String pitayaBusinessName = "har_android";

    @SerializedName("run_feed_gap")
    public int runFeedGap = 1;

    @SerializedName("run_continues_gap")
    public int runContinuesGapMs = -1;

    @SerializedName("run_mode")
    public int runMode = 1;

    @SerializedName("report_track_rate")
    public float reportTrackRate = 1.0f;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartHARExperiment$SmartHarModel() {
        this.outType = "classify";
        setScene("har_android");
        this.runDelay = 500L;
        this.runTimeGap = 5000L;
    }
}
