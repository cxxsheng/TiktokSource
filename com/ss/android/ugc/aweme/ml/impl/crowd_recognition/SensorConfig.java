package com.ss.android.ugc.aweme.ml.impl.crowd_recognition;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class SensorConfig {

    @SerializedName("range")
    public int range = 100;

    @SerializedName("sample_step")
    public int sampleStep = 2;

    public final int getRange() {
        return this.range;
    }

    public final int getSampleStep() {
        return this.sampleStep;
    }

    public final void setRange(int i) {
        this.range = i;
    }

    public final void setSampleStep(int i) {
        this.sampleStep = i;
    }
}
