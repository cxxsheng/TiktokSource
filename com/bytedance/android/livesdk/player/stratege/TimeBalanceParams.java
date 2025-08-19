package com.bytedance.android.livesdk.player.stratege;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class TimeBalanceParams {

    @SerializedName("enableTimeBalance")
    public boolean enableTimeBalance;

    @SerializedName("minTimeBalancePercent")
    public float minTimeBalancePercent = -0.1f;

    @SerializedName("maxTimeBalancePercent")
    public float maxTimeBalancePercent = 0.1f;

    @SerializedName("timeBalanceToLuft")
    public boolean timeBalanceToLuft = true;

    @SerializedName("timeBalanceToRatio")
    public boolean timeBalanceToRatio = true;

    @SerializedName("timeBalanceToThreshold")
    public boolean timeBalanceToThreshold = true;

    @SerializedName("timeBalanceToPregain")
    public boolean timeBalanceToPregain = true;

    public final boolean getEnableTimeBalance() {
        return this.enableTimeBalance;
    }

    public final float getMaxTimeBalancePercent() {
        return this.maxTimeBalancePercent;
    }

    public final float getMinTimeBalancePercent() {
        return this.minTimeBalancePercent;
    }

    public final boolean getTimeBalanceToLuft() {
        return this.timeBalanceToLuft;
    }

    public final boolean getTimeBalanceToPregain() {
        return this.timeBalanceToPregain;
    }

    public final boolean getTimeBalanceToRatio() {
        return this.timeBalanceToRatio;
    }

    public final boolean getTimeBalanceToThreshold() {
        return this.timeBalanceToThreshold;
    }

    public final void setEnableTimeBalance(boolean z) {
        this.enableTimeBalance = z;
    }

    public final void setMaxTimeBalancePercent(float f) {
        this.maxTimeBalancePercent = f;
    }

    public final void setMinTimeBalancePercent(float f) {
        this.minTimeBalancePercent = f;
    }

    public final void setTimeBalanceToLuft(boolean z) {
        this.timeBalanceToLuft = z;
    }

    public final void setTimeBalanceToPregain(boolean z) {
        this.timeBalanceToPregain = z;
    }

    public final void setTimeBalanceToRatio(boolean z) {
        this.timeBalanceToRatio = z;
    }

    public final void setTimeBalanceToThreshold(boolean z) {
        this.timeBalanceToThreshold = z;
    }
}
