package com.ss.android.ugc.aweme.legoImp.task;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;

/* loaded from: classes21.dex */
public final class SmartJemallocOptimizerConfig extends SmartSceneConfig {

    @SerializedName("arenas_decay_time_enable")
    public boolean arenasDecayTimeEnable;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("jemalloc_set_interval")
    public int jemallocSetInterval;

    public final boolean getArenasDecayTimeEnable() {
        return this.arenasDecayTimeEnable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getJemallocSetInterval() {
        return this.jemallocSetInterval;
    }

    public SmartJemallocOptimizerConfig() {
        setScene("smart_jemalloc_optimizer");
        this.outType = "classify";
        this.jemallocSetInterval = 3600;
    }

    public final void setArenasDecayTimeEnable(boolean z) {
        this.arenasDecayTimeEnable = z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setJemallocSetInterval(int i) {
        this.jemallocSetInterval = i;
    }
}
