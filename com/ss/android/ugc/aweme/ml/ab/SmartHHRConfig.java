package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartHHRConfig extends SmartSceneConfig {

    @SerializedName("predict_mode")
    public int predictMode;

    @SerializedName("sensor_and_track_time_gap")
    public long sensorAndTrackTimeGap;

    @SerializedName("sensor_dim")
    public int sensorDim;

    @SerializedName("sensor_item_threshold")
    public int sensorItemThreshold;

    @SerializedName("track_channel")
    public int trackChannel;

    @SerializedName("use_device_size")
    public boolean useDeviceSize;

    public final int getPredictMode() {
        return this.predictMode;
    }

    public final long getSensorAndTrackTimeGap() {
        return this.sensorAndTrackTimeGap;
    }

    public final int getSensorDim() {
        return this.sensorDim;
    }

    public final int getSensorItemThreshold() {
        return this.sensorItemThreshold;
    }

    public final int getTrackChannel() {
        return this.trackChannel;
    }

    public final boolean getUseDeviceSize() {
        return this.useDeviceSize;
    }

    public SmartHHRConfig() {
        this.runTimeGap = 5000L;
        this.sensorAndTrackTimeGap = 5000L;
        this.sensorItemThreshold = 900;
        this.sensorDim = 50;
        this.trackChannel = 3;
        this.useDeviceSize = true;
    }

    public final void setPredictMode(int i) {
        this.predictMode = i;
    }

    public final void setSensorAndTrackTimeGap(long j) {
        this.sensorAndTrackTimeGap = j;
    }

    public final void setSensorDim(int i) {
        this.sensorDim = i;
    }

    public final void setSensorItemThreshold(int i) {
        this.sensorItemThreshold = i;
    }

    public final void setTrackChannel(int i) {
        this.trackChannel = i;
    }

    public final void setUseDeviceSize(boolean z) {
        this.useDeviceSize = z;
    }
}
