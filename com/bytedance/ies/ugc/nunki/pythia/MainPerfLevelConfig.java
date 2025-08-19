package com.bytedance.ies.ugc.nunki.pythia;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class MainPerfLevelConfig {

    @SerializedName("instant_value")
    public float instantValue;

    @SerializedName("judge_type")
    public int judgeType = 3;

    @SerializedName("recent_value")
    public float recentValue;

    @SerializedName("stable_value")
    public float stableValue;

    public final float getInstantValue() {
        return this.instantValue;
    }

    public final int getJudgeType() {
        return this.judgeType;
    }

    public final float getRecentValue() {
        return this.recentValue;
    }

    public final float getStableValue() {
        return this.stableValue;
    }

    public final void setInstantValue(float f) {
        this.instantValue = f;
    }

    public final void setJudgeType(int i) {
        this.judgeType = i;
    }

    public final void setRecentValue(float f) {
        this.recentValue = f;
    }

    public final void setStableValue(float f) {
        this.stableValue = f;
    }
}
