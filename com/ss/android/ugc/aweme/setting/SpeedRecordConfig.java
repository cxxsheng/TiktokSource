package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class SpeedRecordConfig {

    @SerializedName("speed_ratio")
    public float speedRatio = 1.0f;

    @SerializedName("min_fps")
    public int minFps = 8;

    @SerializedName("max_fps")
    public int maxFps = 30;

    public final int getMaxFps() {
        return this.maxFps;
    }

    public final int getMinFps() {
        return this.minFps;
    }

    public final float getSpeedRatio() {
        return this.speedRatio;
    }

    public final void setMaxFps(int i) {
        this.maxFps = i;
    }

    public final void setMinFps(int i) {
        this.minFps = i;
    }

    public final void setSpeedRatio(float f) {
        this.speedRatio = f;
    }
}
