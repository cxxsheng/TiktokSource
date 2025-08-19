package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public class SmartOHRExperiment$SmartOhrModel extends SmartSceneConfig {

    @SerializedName("enabled")
    public boolean enabled;

    @SerializedName("report_sample_rate")
    public float reportSampleRate;

    @SerializedName("task_mode")
    public int taskMode;

    @SerializedName("model")
    public String model = "ohr_android";

    @SerializedName("engine")
    public int engine = 2;

    @SerializedName("sample_count")
    public int sampleCount = 9;

    @SerializedName("min_interval")
    public int minInterval = 5000;

    @SerializedName("horizontal_threshold")
    public int horizontalThreshold = 80;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartOHRExperiment$SmartOhrModel() {
        this.outType = "classify";
    }
}
