package com.ss.android.ugc.playerkit.model.meta;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class VolumeInfo implements Serializable {
    public float loudness;
    public float loudnessRange;
    public float loudnessRangeEnd;
    public float loudnessRangeStart;
    public float maximumMomentaryLoudness;
    public float maximumShortTermLoudness;
    public float peak;
    public int version;
    public String volumeInfoJson;

    public float getLoudness() {
        return this.loudness;
    }

    public float getLoudnessRange() {
        return this.loudnessRange;
    }

    public float getLoudnessRangeEnd() {
        return this.loudnessRangeEnd;
    }

    public float getLoudnessRangeStart() {
        return this.loudnessRangeStart;
    }

    public float getMaximumMomentaryLoudness() {
        return this.maximumMomentaryLoudness;
    }

    public float getMaximumShortTermLoudness() {
        return this.maximumShortTermLoudness;
    }

    public float getPeak() {
        return this.peak;
    }

    public int getVersion() {
        return this.version;
    }

    public String getVolumeInfoJson() {
        return this.volumeInfoJson;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("volumeInfoJson=");
        sb.append(this.volumeInfoJson);
        return StringBuilderCache.release(sb);
    }

    public void setLoudness(float f) {
        this.loudness = f;
    }

    public void setLoudnessRange(float f) {
        this.loudnessRange = f;
    }

    public void setLoudnessRangeEnd(float f) {
        this.loudnessRangeEnd = f;
    }

    public void setLoudnessRangeStart(float f) {
        this.loudnessRangeStart = f;
    }

    public void setMaximumMomentaryLoudness(float f) {
        this.maximumMomentaryLoudness = f;
    }

    public void setMaximumShortTermLoudness(float f) {
        this.maximumShortTermLoudness = f;
    }

    public void setPeak(float f) {
        this.peak = f;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public void setVolumeInfoJson(String str) {
        this.volumeInfoJson = str;
    }
}
