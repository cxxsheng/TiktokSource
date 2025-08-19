package com.ss.android.ugc.aweme.ml.impl.task_page;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SmartTaskVolumeAdjustmentConfig extends SmartSceneConfig {

    @SerializedName("default_volume_coefficient")
    public float defaultVolumeCoefficient;

    @SerializedName("max_volume_coefficient")
    public float maxVolumeCoefficient;

    @SerializedName("min_volume_coefficient")
    public float minVolumeCoefficient;

    @SerializedName("module_config")
    public ModuleConfig moduleConfig;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("use_client_module")
    public boolean useClientModule;

    public static final class FeatureConfig {

        @SerializedName("feature_name")
        public String featureName;

        @SerializedName("strategy_bucket")
        public List<? extends Map<String, Float>> strategyBucket;

        @SerializedName("strategy_enum")
        public Map<String, Float> strategyEnum;

        @SerializedName("strategy_linear")
        public LinearConfig strategyLinear;

        @SerializedName("strategy_type")
        public String strategyType;

        @SerializedName("value_type")
        public String valueType;

        @SerializedName("weight")
        public float weight;

        public final String getFeatureName() {
            return this.featureName;
        }

        public final List<Map<String, Float>> getStrategyBucket() {
            return this.strategyBucket;
        }

        public final Map<String, Float> getStrategyEnum() {
            return this.strategyEnum;
        }

        public final LinearConfig getStrategyLinear() {
            return this.strategyLinear;
        }

        public final String getStrategyType() {
            return this.strategyType;
        }

        public final String getValueType() {
            return this.valueType;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final void setFeatureName(String str) {
            this.featureName = str;
        }

        public final void setStrategyBucket(List<? extends Map<String, Float>> list) {
            this.strategyBucket = list;
        }

        public final void setStrategyEnum(Map<String, Float> map) {
            this.strategyEnum = map;
        }

        public final void setStrategyLinear(LinearConfig linearConfig) {
            this.strategyLinear = linearConfig;
        }

        public final void setStrategyType(String str) {
            this.strategyType = str;
        }

        public final void setValueType(String str) {
            this.valueType = str;
        }

        public final void setWeight(float f) {
            this.weight = f;
        }
    }

    public static final class LinearConfig {

        @SerializedName("bias")
        public float bias;

        @SerializedName("scale")
        public float scale = 1.0f;

        public final float getBias() {
            return this.bias;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setBias(float f) {
            this.bias = f;
        }

        public final void setScale(float f) {
            this.scale = f;
        }
    }

    public static final class ModuleConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("strategy_config")
        public List<FeatureConfig> strategyConfig;

        @SerializedName("weight_normalize")
        public boolean weightNormalize;

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<FeatureConfig> getStrategyConfig() {
            return this.strategyConfig;
        }

        public final boolean getWeightNormalize() {
            return this.weightNormalize;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setStrategyConfig(List<FeatureConfig> list) {
            this.strategyConfig = list;
        }

        public final void setWeightNormalize(boolean z) {
            this.weightNormalize = z;
        }
    }

    public final float getDefaultVolumeCoefficient() {
        return this.defaultVolumeCoefficient;
    }

    public final float getMaxVolumeCoefficient() {
        return this.maxVolumeCoefficient;
    }

    public final float getMinVolumeCoefficient() {
        return this.minVolumeCoefficient;
    }

    public final ModuleConfig getModuleConfig() {
        return this.moduleConfig;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final boolean getUseClientModule() {
        return this.useClientModule;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartTaskVolumeAdjustmentConfig() {
        setScene("smart_task_volume_adjustment");
        this.outType = "classify";
        this.defaultVolumeCoefficient = 0.67f;
        this.maxVolumeCoefficient = 1.5f;
    }

    public final void setDefaultVolumeCoefficient(float f) {
        this.defaultVolumeCoefficient = f;
    }

    public final void setMaxVolumeCoefficient(float f) {
        this.maxVolumeCoefficient = f;
    }

    public final void setMinVolumeCoefficient(float f) {
        this.minVolumeCoefficient = f;
    }

    public final void setModuleConfig(ModuleConfig moduleConfig) {
        this.moduleConfig = moduleConfig;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setUseClientModule(boolean z) {
        this.useClientModule = z;
    }
}
