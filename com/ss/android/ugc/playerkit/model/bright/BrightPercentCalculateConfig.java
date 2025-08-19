package com.ss.android.ugc.playerkit.model.bright;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes36.dex */
public class BrightPercentCalculateConfig {

    @SerializedName("absolute_min")
    public float absoluteMin;

    @SerializedName("algorithm_type")
    public String algorithmType;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("function_params")
    public Map<String, Float> functionParams;

    @SerializedName("function_type")
    public int functionType = -1;

    @SerializedName("relative_change_min")
    public float relativeChangeMin = -0.1f;

    @SerializedName("relative_change_max")
    public float relativeChangeMax = 0.5f;

    @SerializedName("absolute_max")
    public float absoluteMax = 1.0f;

    public float getAbsoluteMax() {
        return this.absoluteMax;
    }

    public float getAbsoluteMin() {
        return this.absoluteMin;
    }

    public String getAlgorithmType() {
        return this.algorithmType;
    }

    public boolean getEnable() {
        return this.enable;
    }

    public Map<String, Float> getFunctionParams() {
        return this.functionParams;
    }

    public int getFunctionType() {
        return this.functionType;
    }

    public float getRelativeChangeMax() {
        return this.relativeChangeMax;
    }

    public float getRelativeChangeMin() {
        return this.relativeChangeMin;
    }
}
