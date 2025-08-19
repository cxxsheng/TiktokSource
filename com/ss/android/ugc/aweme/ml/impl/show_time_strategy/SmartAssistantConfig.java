package com.ss.android.ugc.aweme.ml.impl.show_time_strategy;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public final class SmartAssistantConfig extends SmartShowTimeStrategyConfig {

    @SerializedName("strategy_opt")
    public boolean strategyOpt;

    @SerializedName("score_threshold")
    public double scoreThreshold = 0.5d;

    @SerializedName("assistant_trigger_interval")
    public long assistantTriggerInterval = 180000;

    @SerializedName("assistant_trigger_interval_for_cold")
    public long assistantTriggerIntervalForCold = 120000;

    @SerializedName("cold_start_gap")
    public long coldStartGap = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("assistant_show_factor")
    public int assistantShowFactor = 2;

    public final int getAssistantShowFactor() {
        return this.assistantShowFactor;
    }

    public final long getAssistantTriggerInterval() {
        return this.assistantTriggerInterval;
    }

    public final long getAssistantTriggerIntervalForCold() {
        return this.assistantTriggerIntervalForCold;
    }

    public final long getColdStartGap() {
        return this.coldStartGap;
    }

    public final double getScoreThreshold() {
        return this.scoreThreshold;
    }

    public final boolean getStrategyOpt() {
        return this.strategyOpt;
    }

    public final void setAssistantShowFactor(int i) {
        this.assistantShowFactor = i;
    }

    public final void setAssistantTriggerInterval(long j) {
        this.assistantTriggerInterval = j;
    }

    public final void setAssistantTriggerIntervalForCold(long j) {
        this.assistantTriggerIntervalForCold = j;
    }

    public final void setColdStartGap(long j) {
        this.coldStartGap = j;
    }

    public final void setScoreThreshold(double d) {
        this.scoreThreshold = d;
    }

    public final void setStrategyOpt(boolean z) {
        this.strategyOpt = z;
    }
}
