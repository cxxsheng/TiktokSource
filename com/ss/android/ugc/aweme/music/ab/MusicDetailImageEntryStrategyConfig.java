package com.ss.android.ugc.aweme.music.ab;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class MusicDetailImageEntryStrategyConfig {

    @SerializedName("first_step_count")
    public int firstStepCount = 3;

    @SerializedName("second_step_count")
    public int secondStepCount = 15;

    @SerializedName("first_step_interval")
    public float firstStepInterval = 1.0f;

    @SerializedName("second_step_interval")
    public float secondStepInterval = 30.0f;

    public final int getFirstStepCount() {
        return this.firstStepCount;
    }

    public final float getFirstStepInterval() {
        return this.firstStepInterval;
    }

    public final int getSecondStepCount() {
        return this.secondStepCount;
    }

    public final float getSecondStepInterval() {
        return this.secondStepInterval;
    }

    public final void setFirstStepCount(int i) {
        this.firstStepCount = i;
    }

    public final void setFirstStepInterval(float f) {
        this.firstStepInterval = f;
    }

    public final void setSecondStepCount(int i) {
        this.secondStepCount = i;
    }

    public final void setSecondStepInterval(float f) {
        this.secondStepInterval = f;
    }
}
