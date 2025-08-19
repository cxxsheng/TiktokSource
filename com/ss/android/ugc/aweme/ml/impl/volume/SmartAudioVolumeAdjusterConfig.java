package com.ss.android.ugc.aweme.ml.impl.volume;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes36.dex */
public final class SmartAudioVolumeAdjusterConfig extends SmartSceneConfig {

    @SerializedName("ad_feed_loudness_config")
    public FeedLoudnessConfig adFeedLoudnessConfig;

    @SerializedName("ad_max_loudness")
    public float adMaxLoudness;

    @SerializedName("ad_min_loudness")
    public float adMinLoudness;

    @SerializedName("common_feed_loudness_config")
    public FeedLoudnessConfig commonFeedLoudnessConfig;

    @SerializedName("default_dynamic")
    public int defaultDynamic;

    @SerializedName("default_loudness")
    public float defaultLoudness;

    @SerializedName("ecommerce_audio_config")
    public EcommerceAudioConfig ecommerceAudioConfig;

    @SerializedName("fix_first_feed")
    public boolean fixFirstFeed;

    @SerializedName("loudness_task_name")
    public String loudnessTaskName;

    @SerializedName("max_loudness")
    public float maxLoudness;

    @SerializedName("min_loudness")
    public float minLoudness;

    @SerializedName("model_output_weight")
    public float modelOutputWeight;

    @SerializedName("outer_layer_config")
    public OuterLayerConfig outerLayerConfig;

    @SerializedName("random_loudness_max_diff")
    public float randomLoudnessMaxDiff;

    @SerializedName("random_loudness_min_diff")
    public float randomLoudnessMinDiff;

    @SerializedName("special_card_loudness_config")
    public Map<String, FeedLoudnessConfig> specialCardLoudnessConfig;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("use_ad_medium_skip_base")
    public boolean useAdMediumSkipBase;

    @SerializedName("use_ad_min_max_loudness")
    public boolean useAdMinMaxLoudness;

    @SerializedName("use_ad_uniform_loudness")
    public boolean useAdUniformLoudness;

    @SerializedName("use_baseline_loudness")
    public boolean useBaselineLoudness;

    @SerializedName("use_from_cache")
    public boolean useFromCache;

    @SerializedName("use_model_output")
    public boolean useModelOutput;

    @SerializedName("use_pitaya_package")
    public boolean usePitayaPackage;

    @SerializedName("use_random_loudness")
    public boolean useRandomLoudness;

    @SerializedName("use_smart_ad_audio")
    public boolean useSmartAdAudio;

    public static final class BaseLayerConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("environment_module_config")
        public ModuleConfig environmentModuleConfig;

        @SerializedName("user_module_config")
        public ModuleConfig userModuleConfig;

        @SerializedName("video_module_config")
        public ModuleConfig videoModuleConfig;

        public final boolean getEnable() {
            return this.enable;
        }

        public final ModuleConfig getEnvironmentModuleConfig() {
            return this.environmentModuleConfig;
        }

        public final ModuleConfig getUserModuleConfig() {
            return this.userModuleConfig;
        }

        public final ModuleConfig getVideoModuleConfig() {
            return this.videoModuleConfig;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setEnvironmentModuleConfig(ModuleConfig moduleConfig) {
            this.environmentModuleConfig = moduleConfig;
        }

        public final void setUserModuleConfig(ModuleConfig moduleConfig) {
            this.userModuleConfig = moduleConfig;
        }

        public final void setVideoModuleConfig(ModuleConfig moduleConfig) {
            this.videoModuleConfig = moduleConfig;
        }
    }

    /* loaded from: classes30.dex */
    public static final class EcommerceAudioConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("target_lufs")
        public float targetLufs = -12.0f;

        @SerializedName("dynamic")
        public int dynamic = -1;

        public final int getDynamic() {
            return this.dynamic;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getTargetLufs() {
            return this.targetLufs;
        }

        public final void setDynamic(int i) {
            this.dynamic = i;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setTargetLufs(float f) {
            this.targetLufs = f;
        }
    }

    public static final class FeatureConfig {

        @SerializedName("feature_list")
        public List<String> featureList;

        @SerializedName("feature_name")
        public String featureName;

        @SerializedName("feature_strategy_name")
        public String featureStrategyName;

        @SerializedName("group")
        public String group;

        @SerializedName("strategy_and")
        public Map<String, Float> strategyAnd;

        @SerializedName("strategy_bucket")
        public List<? extends Map<String, Float>> strategyBucket;

        @SerializedName("strategy_enum")
        public Map<String, Float> strategyEnum;

        @SerializedName("strategy_linear")
        public LinearConfig strategyLinear;

        @SerializedName("strategy_or")
        public Map<String, Float> strategyOr;

        @SerializedName("strategy_type")
        public String strategyType;

        @SerializedName("value_type")
        public String valueType;

        @SerializedName("weight")
        public float weight;

        public final List<String> getFeatureList() {
            return this.featureList;
        }

        public final String getFeatureName() {
            return this.featureName;
        }

        public final String getFeatureStrategyName() {
            return this.featureStrategyName;
        }

        public final String getGroup() {
            return this.group;
        }

        public final Map<String, Float> getStrategyAnd() {
            return this.strategyAnd;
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

        public final Map<String, Float> getStrategyOr() {
            return this.strategyOr;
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

        public final void setFeatureList(List<String> list) {
            this.featureList = list;
        }

        public final void setFeatureName(String str) {
            this.featureName = str;
        }

        public final void setFeatureStrategyName(String str) {
            this.featureStrategyName = str;
        }

        public final void setGroup(String str) {
            this.group = str;
        }

        public final void setStrategyAnd(Map<String, Float> map) {
            this.strategyAnd = map;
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

        public final void setStrategyOr(Map<String, Float> map) {
            this.strategyOr = map;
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

    public static final class FeedLoudnessConfig {

        @SerializedName("base_layer_config")
        public BaseLayerConfig baseLayerConfig;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("medium_layer_config")
        public MediumLayerConfig mediumLayerConfig;

        @SerializedName("uniform_loudness")
        public float uniformLoudness = -12.0f;

        public final BaseLayerConfig getBaseLayerConfig() {
            return this.baseLayerConfig;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final MediumLayerConfig getMediumLayerConfig() {
            return this.mediumLayerConfig;
        }

        public final float getUniformLoudness() {
            return this.uniformLoudness;
        }

        public final void setBaseLayerConfig(BaseLayerConfig baseLayerConfig) {
            this.baseLayerConfig = baseLayerConfig;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setMediumLayerConfig(MediumLayerConfig mediumLayerConfig) {
            this.mediumLayerConfig = mediumLayerConfig;
        }

        public final void setUniformLoudness(float f) {
            this.uniformLoudness = f;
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

    public static final class MediumLayerConfig {

        @SerializedName("volume_gain_config")
        public VolumeGainConfig volumeGainConfig;

        public final VolumeGainConfig getVolumeGainConfig() {
            return this.volumeGainConfig;
        }

        public final void setVolumeGainConfig(VolumeGainConfig volumeGainConfig) {
            this.volumeGainConfig = volumeGainConfig;
        }
    }

    public static final class ModuleConfig {

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("strategy_config")
        public List<FeatureConfig> strategyConfig;

        @SerializedName("weight")
        public float weight;

        @SerializedName("weight_normalize")
        public boolean weightNormalize;

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<FeatureConfig> getStrategyConfig() {
            return this.strategyConfig;
        }

        public final float getWeight() {
            return this.weight;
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

        public final void setWeight(float f) {
            this.weight = f;
        }

        public final void setWeightNormalize(boolean z) {
            this.weightNormalize = z;
        }
    }

    public static final class OuterLayerConfig {

        @SerializedName("volume_boot_feeds_config")
        public VolumeBootFeedsConfig volumeBootFeedsConfig;

        @SerializedName("volume_smooth_config")
        public VolumeSmoothConfig volumeSmoothConfig;

        public final VolumeBootFeedsConfig getVolumeBootFeedsConfig() {
            return this.volumeBootFeedsConfig;
        }

        public final VolumeSmoothConfig getVolumeSmoothConfig() {
            return this.volumeSmoothConfig;
        }

        public final void setVolumeBootFeedsConfig(VolumeBootFeedsConfig volumeBootFeedsConfig) {
            this.volumeBootFeedsConfig = volumeBootFeedsConfig;
        }

        public final void setVolumeSmoothConfig(VolumeSmoothConfig volumeSmoothConfig) {
            this.volumeSmoothConfig = volumeSmoothConfig;
        }
    }

    public static final class VolumeBootFeedsConfig {

        @SerializedName("count")
        public int count;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("loudness")
        public float loudness = -12.0f;

        @SerializedName("skip_ad")
        public boolean skipAd;

        public final int getCount() {
            return this.count;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getLoudness() {
            return this.loudness;
        }

        public final boolean getSkipAd() {
            return this.skipAd;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setLoudness(float f) {
            this.loudness = f;
        }

        public final void setSkipAd(boolean z) {
            this.skipAd = z;
        }
    }

    public static final class VolumeGainConfig {

        @SerializedName("coeff_b")
        public float coefficientB;

        @SerializedName("coeff_c")
        public float coefficientC;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("offset_range_lower")
        public float offsetRangeLower;

        @SerializedName("offset_range_upper")
        public float offsetRangeUpper;

        @SerializedName("use_volume_info")
        public boolean useVolumeInfo;

        @SerializedName("default_src_loudness")
        public float defaultSrcLoudness = -12.0f;

        @SerializedName("coeff_a")
        public float coefficientA = 1.0f;

        public final float getCoefficientA() {
            return this.coefficientA;
        }

        public final float getCoefficientB() {
            return this.coefficientB;
        }

        public final float getCoefficientC() {
            return this.coefficientC;
        }

        public final float getDefaultSrcLoudness() {
            return this.defaultSrcLoudness;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getOffsetRangeLower() {
            return this.offsetRangeLower;
        }

        public final float getOffsetRangeUpper() {
            return this.offsetRangeUpper;
        }

        public final boolean getUseVolumeInfo() {
            return this.useVolumeInfo;
        }

        public final void setCoefficientA(float f) {
            this.coefficientA = f;
        }

        public final void setCoefficientB(float f) {
            this.coefficientB = f;
        }

        public final void setCoefficientC(float f) {
            this.coefficientC = f;
        }

        public final void setDefaultSrcLoudness(float f) {
            this.defaultSrcLoudness = f;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setOffsetRangeLower(float f) {
            this.offsetRangeLower = f;
        }

        public final void setOffsetRangeUpper(float f) {
            this.offsetRangeUpper = f;
        }

        public final void setUseVolumeInfo(boolean z) {
            this.useVolumeInfo = z;
        }
    }

    public static final class VolumeSmoothConfig {

        @SerializedName("ad_alpha")
        public float adAlpha;

        @SerializedName("ad_smooth_enable_v2")
        public boolean adSmoothEnableV2;

        @SerializedName("ad_weight")
        public float adWeight;

        @SerializedName("alpha")
        public float alpha;

        @SerializedName("by_last")
        public boolean byLast;

        @SerializedName("by_next")
        public boolean byNext;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("live_weight")
        public float liveWeight;

        @SerializedName("skip_ad")
        public boolean skipAd;

        @SerializedName("ad_default_value")
        public float adDefaultValue = -12.0f;

        @SerializedName("live_default_value")
        public float liveDefaultValue = -12.0f;

        @SerializedName("offset_adjustment_parameter_ad")
        public float offsetAdjustmentParameterAd = 1.5f;

        public final float getAdAlpha() {
            return this.adAlpha;
        }

        public final float getAdDefaultValue() {
            return this.adDefaultValue;
        }

        public final boolean getAdSmoothEnableV2() {
            return this.adSmoothEnableV2;
        }

        public final float getAdWeight() {
            return this.adWeight;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final boolean getByLast() {
            return this.byLast;
        }

        public final boolean getByNext() {
            return this.byNext;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getLiveDefaultValue() {
            return this.liveDefaultValue;
        }

        public final float getLiveWeight() {
            return this.liveWeight;
        }

        public final float getOffsetAdjustmentParameterAd() {
            return this.offsetAdjustmentParameterAd;
        }

        public final boolean getSkipAd() {
            return this.skipAd;
        }

        public final void setAdAlpha(float f) {
            this.adAlpha = f;
        }

        public final void setAdDefaultValue(float f) {
            this.adDefaultValue = f;
        }

        public final void setAdSmoothEnableV2(boolean z) {
            this.adSmoothEnableV2 = z;
        }

        public final void setAdWeight(float f) {
            this.adWeight = f;
        }

        public final void setAlpha(float f) {
            this.alpha = f;
        }

        public final void setByLast(boolean z) {
            this.byLast = z;
        }

        public final void setByNext(boolean z) {
            this.byNext = z;
        }

        public final void setEnable(boolean z) {
            this.enable = z;
        }

        public final void setLiveDefaultValue(float f) {
            this.liveDefaultValue = f;
        }

        public final void setLiveWeight(float f) {
            this.liveWeight = f;
        }

        public final void setOffsetAdjustmentParameterAd(float f) {
            this.offsetAdjustmentParameterAd = f;
        }

        public final void setSkipAd(boolean z) {
            this.skipAd = z;
        }
    }

    public final FeedLoudnessConfig getAdFeedLoudnessConfig() {
        return this.adFeedLoudnessConfig;
    }

    public final float getAdMaxLoudness() {
        return this.adMaxLoudness;
    }

    public final float getAdMinLoudness() {
        return this.adMinLoudness;
    }

    public final FeedLoudnessConfig getCommonFeedLoudnessConfig() {
        return this.commonFeedLoudnessConfig;
    }

    public final int getDefaultDynamic() {
        return this.defaultDynamic;
    }

    public final float getDefaultLoudness() {
        return this.defaultLoudness;
    }

    public final EcommerceAudioConfig getEcommerceAudioConfig() {
        return this.ecommerceAudioConfig;
    }

    public final boolean getFixFirstFeed() {
        return this.fixFirstFeed;
    }

    public final String getLoudnessTaskName() {
        return this.loudnessTaskName;
    }

    public final float getMaxLoudness() {
        return this.maxLoudness;
    }

    public final float getMinLoudness() {
        return this.minLoudness;
    }

    public final float getModelOutputWeight() {
        return this.modelOutputWeight;
    }

    public final OuterLayerConfig getOuterLayerConfig() {
        return this.outerLayerConfig;
    }

    public final float getRandomLoudnessMaxDiff() {
        return this.randomLoudnessMaxDiff;
    }

    public final float getRandomLoudnessMinDiff() {
        return this.randomLoudnessMinDiff;
    }

    public final Map<String, FeedLoudnessConfig> getSpecialCardLoudnessConfig() {
        return this.specialCardLoudnessConfig;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final boolean getUseAdMediumSkipBase() {
        return this.useAdMediumSkipBase;
    }

    public final boolean getUseAdMinMaxLoudness() {
        return this.useAdMinMaxLoudness;
    }

    public final boolean getUseAdUniformLoudness() {
        return this.useAdUniformLoudness;
    }

    public final boolean getUseBaselineLoudness() {
        return this.useBaselineLoudness;
    }

    public final boolean getUseFromCache() {
        return this.useFromCache;
    }

    public final boolean getUseModelOutput() {
        return this.useModelOutput;
    }

    public final boolean getUsePitayaPackage() {
        return this.usePitayaPackage;
    }

    public final boolean getUseRandomLoudness() {
        return this.useRandomLoudness;
    }

    public final boolean getUseSmartAdAudio() {
        return this.useSmartAdAudio;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartAudioVolumeAdjusterConfig() {
        setScene("smart_audio_volume_adjuster");
        this.outType = "classify";
        this.defaultLoudness = -12.0f;
        this.defaultDynamic = -1;
        this.minLoudness = -14.0f;
        this.maxLoudness = -7.0f;
        this.adMinLoudness = -14.0f;
        this.adMaxLoudness = -7.0f;
    }

    public final void setAdFeedLoudnessConfig(FeedLoudnessConfig feedLoudnessConfig) {
        this.adFeedLoudnessConfig = feedLoudnessConfig;
    }

    public final void setAdMaxLoudness(float f) {
        this.adMaxLoudness = f;
    }

    public final void setAdMinLoudness(float f) {
        this.adMinLoudness = f;
    }

    public final void setCommonFeedLoudnessConfig(FeedLoudnessConfig feedLoudnessConfig) {
        this.commonFeedLoudnessConfig = feedLoudnessConfig;
    }

    public final void setDefaultDynamic(int i) {
        this.defaultDynamic = i;
    }

    public final void setDefaultLoudness(float f) {
        this.defaultLoudness = f;
    }

    public final void setEcommerceAudioConfig(EcommerceAudioConfig ecommerceAudioConfig) {
        this.ecommerceAudioConfig = ecommerceAudioConfig;
    }

    public final void setFixFirstFeed(boolean z) {
        this.fixFirstFeed = z;
    }

    public final void setLoudnessTaskName(String str) {
        this.loudnessTaskName = str;
    }

    public final void setMaxLoudness(float f) {
        this.maxLoudness = f;
    }

    public final void setMinLoudness(float f) {
        this.minLoudness = f;
    }

    public final void setModelOutputWeight(float f) {
        this.modelOutputWeight = f;
    }

    public final void setOuterLayerConfig(OuterLayerConfig outerLayerConfig) {
        this.outerLayerConfig = outerLayerConfig;
    }

    public final void setRandomLoudnessMaxDiff(float f) {
        this.randomLoudnessMaxDiff = f;
    }

    public final void setRandomLoudnessMinDiff(float f) {
        this.randomLoudnessMinDiff = f;
    }

    public final void setSpecialCardLoudnessConfig(Map<String, FeedLoudnessConfig> map) {
        this.specialCardLoudnessConfig = map;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setUseAdMediumSkipBase(boolean z) {
        this.useAdMediumSkipBase = z;
    }

    public final void setUseAdMinMaxLoudness(boolean z) {
        this.useAdMinMaxLoudness = z;
    }

    public final void setUseAdUniformLoudness(boolean z) {
        this.useAdUniformLoudness = z;
    }

    public final void setUseBaselineLoudness(boolean z) {
        this.useBaselineLoudness = z;
    }

    public final void setUseFromCache(boolean z) {
        this.useFromCache = z;
    }

    public final void setUseModelOutput(boolean z) {
        this.useModelOutput = z;
    }

    public final void setUsePitayaPackage(boolean z) {
        this.usePitayaPackage = z;
    }

    public final void setUseRandomLoudness(boolean z) {
        this.useRandomLoudness = z;
    }

    public final void setUseSmartAdAudio(boolean z) {
        this.useSmartAdAudio = z;
    }
}
