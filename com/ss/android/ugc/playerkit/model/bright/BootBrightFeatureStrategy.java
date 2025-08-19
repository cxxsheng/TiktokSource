package com.ss.android.ugc.playerkit.model.bright;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public class BootBrightFeatureStrategy {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("feature")
    public String feature;

    @SerializedName("operator")
    public String operator;

    @SerializedName("strategy")
    public List<BootBrightFeatureCondition> strategy;

    public boolean getEnable() {
        return this.enable;
    }

    public String getFeature() {
        return this.feature;
    }

    public String getOperator() {
        return this.operator;
    }

    public List<BootBrightFeatureCondition> getStrategy() {
        return this.strategy;
    }
}
