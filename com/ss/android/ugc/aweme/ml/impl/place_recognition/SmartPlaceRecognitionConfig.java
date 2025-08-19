package com.ss.android.ugc.aweme.ml.impl.place_recognition;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes36.dex */
public final class SmartPlaceRecognitionConfig extends SmartSceneConfig {

    @SerializedName("har_array_size")
    public int harArraySize;

    @SerializedName("har_axis")
    public int harAxis;

    @SerializedName("har_sensor_dim")
    public int harSensorDim;

    @SerializedName("magnetic_array_size")
    public int magneticArraySize;

    @SerializedName("magnetic_sensor_dim")
    public int magneticSensorDim;

    @SerializedName("sensor_time_gap")
    public long sensorTimeGap;

    public final int getHarArraySize() {
        return this.harArraySize;
    }

    public final int getHarAxis() {
        return this.harAxis;
    }

    public final int getHarSensorDim() {
        return this.harSensorDim;
    }

    public final int getMagneticArraySize() {
        return this.magneticArraySize;
    }

    public final int getMagneticSensorDim() {
        return this.magneticSensorDim;
    }

    public final long getSensorTimeGap() {
        return this.sensorTimeGap;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartPlaceRecognitionConfig() {
        setScene("smart_place_recognition_service");
        this.outType = "multi_task";
        this.sensorTimeGap = 5000L;
        this.harSensorDim = 50;
        this.harArraySize = 150;
        this.magneticSensorDim = 50;
        this.magneticArraySize = 150;
    }

    public final void setHarArraySize(int i) {
        this.harArraySize = i;
    }

    public final void setHarAxis(int i) {
        this.harAxis = i;
    }

    public final void setHarSensorDim(int i) {
        this.harSensorDim = i;
    }

    public final void setMagneticArraySize(int i) {
        this.magneticArraySize = i;
    }

    public final void setMagneticSensorDim(int i) {
        this.magneticSensorDim = i;
    }

    public final void setSensorTimeGap(long j) {
        this.sensorTimeGap = j;
    }
}
