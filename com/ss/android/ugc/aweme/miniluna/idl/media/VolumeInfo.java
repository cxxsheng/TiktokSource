package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class VolumeInfo {

    @SerializedName("loudness")
    public float loudness;

    @SerializedName("peak")
    public float peak;

    public final float getLoudness() {
        return this.loudness;
    }

    public final float getPeak() {
        return this.peak;
    }

    public final boolean isValid() {
        if (this.loudness != 0.0f && this.peak != 0.0f) {
            return true;
        }
        return false;
    }

    public final void setLoudness(float f) {
        this.loudness = f;
    }

    public final void setPeak(float f) {
        this.peak = f;
    }
}
