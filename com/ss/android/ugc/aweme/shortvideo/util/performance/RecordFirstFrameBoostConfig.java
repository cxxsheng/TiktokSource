package com.ss.android.ugc.aweme.shortvideo.util.performance;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes9.dex */
public final class RecordFirstFrameBoostConfig {

    @SerializedName("enable_block_gc")
    public boolean enableBlockGC;

    @SerializedName("enable_do_frame_opt")
    public boolean enableDoFrameOpt;

    @SerializedName("jit_block_dur_ms")
    public int jitBlockDurMs = -1;

    @SerializedName("cpu_boost_dur_ms")
    public int cpuBoostDurMs = -1;

    @SerializedName("gpu_boost_dur_ms")
    public int gpuBoostDurMs = -1;

    public final int getCpuBoostDurMs() {
        return this.cpuBoostDurMs;
    }

    public final boolean getEnableBlockGC() {
        return this.enableBlockGC;
    }

    public final boolean getEnableDoFrameOpt() {
        return this.enableDoFrameOpt;
    }

    public final int getGpuBoostDurMs() {
        return this.gpuBoostDurMs;
    }

    public final int getJitBlockDurMs() {
        return this.jitBlockDurMs;
    }

    public final void setCpuBoostDurMs(int i) {
        this.cpuBoostDurMs = i;
    }

    public final void setEnableBlockGC(boolean z) {
        this.enableBlockGC = z;
    }

    public final void setEnableDoFrameOpt(boolean z) {
        this.enableDoFrameOpt = z;
    }

    public final void setGpuBoostDurMs(int i) {
        this.gpuBoostDurMs = i;
    }

    public final void setJitBlockDurMs(int i) {
        this.jitBlockDurMs = i;
    }
}
