package com.bytedance.android.livesdk.player.stratege;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VolumeBalanceParams {

    @SerializedName("enbaleVolumeBalance")
    public Boolean enbaleVolumeBalance;

    @SerializedName("predelay")
    public Float predelay;

    @SerializedName("pregain")
    public Float pregain;

    @SerializedName("ratio")
    public Float ratio;

    @SerializedName("targetLufs")
    public Float targetLufs;

    @SerializedName("threshold")
    public Float threshold;

    public final Boolean getEnbaleVolumeBalance() {
        return this.enbaleVolumeBalance;
    }

    public final Float getPredelay() {
        return this.predelay;
    }

    public final Float getPregain() {
        return this.pregain;
    }

    public final Float getRatio() {
        return this.ratio;
    }

    public final Float getTargetLufs() {
        return this.targetLufs;
    }

    public final Float getThreshold() {
        return this.threshold;
    }

    public final void setEnbaleVolumeBalance(Boolean bool) {
        this.enbaleVolumeBalance = bool;
    }

    public final void setPredelay(Float f) {
        this.predelay = f;
    }

    public final void setPregain(Float f) {
        this.pregain = f;
    }

    public final void setRatio(Float f) {
        this.ratio = f;
    }

    public final void setTargetLufs(Float f) {
        this.targetLufs = f;
    }

    public final void setThreshold(Float f) {
        this.threshold = f;
    }
}
