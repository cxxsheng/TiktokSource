package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes25.dex */
public final class VolumeDetectConfig {

    @SerializedName("count_threshold")
    public final int countThreshold;

    @SerializedName("detect_interval_seconds")
    public final int detectIntervalSeconds;

    @SerializedName("first_count_down_duration_minutes")
    public final int firstCountDownDurationMinutes;

    @SerializedName("pause_prompt_duration_minutes")
    public final int pausePromptDurationMinutes;

    @SerializedName("volume_threshold")
    public final int volumeThreshold;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.firstCountDownDurationMinutes), Integer.valueOf(this.detectIntervalSeconds), Integer.valueOf(this.volumeThreshold), Integer.valueOf(this.countThreshold), Integer.valueOf(this.pausePromptDurationMinutes)};
    }

    public final VolumeDetectConfig copy(int i, int i2, int i3, int i4, int i5) {
        return new VolumeDetectConfig(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VolumeDetectConfig) {
            return CheckNpe.checkEqual(((VolumeDetectConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VolumeDetectConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCountThreshold() {
        return this.countThreshold;
    }

    public final int getDetectIntervalSeconds() {
        return this.detectIntervalSeconds;
    }

    public final int getFirstCountDownDurationMinutes() {
        return this.firstCountDownDurationMinutes;
    }

    public final int getPausePromptDurationMinutes() {
        return this.pausePromptDurationMinutes;
    }

    public final int getVolumeThreshold() {
        return this.volumeThreshold;
    }

    public VolumeDetectConfig() {
        this(3, 3, 3, 3, 3);
    }

    public VolumeDetectConfig(int i, int i2, int i3, int i4, int i5) {
        this.firstCountDownDurationMinutes = i;
        this.detectIntervalSeconds = i2;
        this.volumeThreshold = i3;
        this.countThreshold = i4;
        this.pausePromptDurationMinutes = i5;
    }
}
