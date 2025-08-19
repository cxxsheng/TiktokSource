package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes48.dex */
public final class AnrReasonConfig {

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("cpuHighThreshold")
    public int cpuHighThreshold = 20;

    @SerializedName("javaMemHighThreshold")
    public int javaMemHighThreshold = 50;

    @SerializedName("ioHighThreshold")
    public int ioHighThreshold = 100;

    @SerializedName("majFltHighThreshold")
    public int majFltHighThreshold = 100;

    @SerializedName("totalPssThreshold")
    public int totalPssThreshold = 2048;

    @SerializedName("blockGCCountFor10Second")
    public int blockGCCountFor10Second = 100;

    @SerializedName("blockGCTimeForSecond")
    public int blockGCTimeForSecond = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("freedMBForSecond")
    public int freedMBForSecond = 20;

    public final int getBlockGCCountFor10Second() {
        return this.blockGCCountFor10Second;
    }

    public final int getBlockGCTimeForSecond() {
        return this.blockGCTimeForSecond;
    }

    public final int getCpuHighThreshold() {
        return this.cpuHighThreshold;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getFreedMBForSecond() {
        return this.freedMBForSecond;
    }

    public final int getIoHighThreshold() {
        return this.ioHighThreshold;
    }

    public final int getJavaMemHighThreshold() {
        return this.javaMemHighThreshold;
    }

    public final int getMajFltHighThreshold() {
        return this.majFltHighThreshold;
    }

    public final int getTotalPssThreshold() {
        return this.totalPssThreshold;
    }

    public final void setBlockGCCountFor10Second(int i) {
        this.blockGCCountFor10Second = i;
    }

    public final void setBlockGCTimeForSecond(int i) {
        this.blockGCTimeForSecond = i;
    }

    public final void setCpuHighThreshold(int i) {
        this.cpuHighThreshold = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setFreedMBForSecond(int i) {
        this.freedMBForSecond = i;
    }

    public final void setIoHighThreshold(int i) {
        this.ioHighThreshold = i;
    }

    public final void setJavaMemHighThreshold(int i) {
        this.javaMemHighThreshold = i;
    }

    public final void setMajFltHighThreshold(int i) {
        this.majFltHighThreshold = i;
    }

    public final void setTotalPssThreshold(int i) {
        this.totalPssThreshold = i;
    }
}
