package com.ss.android.ugc.aweme.ml.impl.crowd_recognition;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartCrowdRecognitionConfig extends SmartSceneConfig {

    @SerializedName("duration_threshold")
    public long durationThreshold;

    @SerializedName("sample_interval")
    public long sampleInterval;

    @SerializedName("sensor_config")
    public SensorConfig sensorConfig;

    @SerializedName("trigger_event_type")
    public List<String> triggerEventType;

    @SerializedName("trigger_mode")
    public int triggerMode;

    public final long getDurationThreshold() {
        return this.durationThreshold;
    }

    public final long getSampleInterval() {
        return this.sampleInterval;
    }

    public final SensorConfig getSensorConfig() {
        return this.sensorConfig;
    }

    public final List<String> getTriggerEventType() {
        return this.triggerEventType;
    }

    public final int getTriggerMode() {
        return this.triggerMode;
    }

    public SmartCrowdRecognitionConfig() {
        setScene("smart_crowd_recognition_service");
        this.outType = "classify";
        this.sampleInterval = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.durationThreshold = 5000L;
    }

    public final void setDurationThreshold(long j) {
        this.durationThreshold = j;
    }

    public final void setSampleInterval(long j) {
        this.sampleInterval = j;
    }

    public final void setSensorConfig(SensorConfig sensorConfig) {
        this.sensorConfig = sensorConfig;
    }

    public final void setTriggerEventType(List<String> list) {
        this.triggerEventType = list;
    }

    public final void setTriggerMode(int i) {
        this.triggerMode = i;
    }
}
