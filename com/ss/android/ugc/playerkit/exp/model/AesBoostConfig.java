package com.ss.android.ugc.playerkit.exp.model;

import X.C20066113Wm;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AesBoostConfig {

    @SerializedName("init_config_access_key")
    public String accessKey;

    @SerializedName("ad_effect_group_index")
    public final int adEffectGroupIndex;

    @SerializedName("adaptive_bright_config")
    public AdaptiveBrightConfig adaptiveBrightConfig;

    @SerializedName("video_brightness_adjust_type")
    public int adjustType;

    @SerializedName("aes_lite_config")
    public AesLiteConfig aesLiteConfig;

    @SerializedName("aes_lite_owner_ids")
    public final List<Integer> aesLiteOwnerIds;

    @SerializedName("alg_type")
    public int algType;

    @SerializedName("effect_boost_fade_in")
    public final int boostFadeIn;

    @SerializedName("dynamic_config_dark_group_index")
    public final int darkGroupIndex;

    @SerializedName("dynamic_config_dark_threshold")
    public final int darkThreshold;

    @SerializedName("pre_render_type_disable_async_work")
    public final int disableAsyncWorkPrerenderType;

    @SerializedName("disable_aweme_type_list")
    public List<Integer> disableAwemeType;

    @SerializedName("disable_my_aweme")
    public boolean disableMyAweme;

    @SerializedName("disable_video_brightness_type")
    public int disableVideoBrightType;

    @SerializedName("disable_video_sub_tag_list")
    public List<String> disableVideoSubTag;

    @SerializedName("disable_video_tag_list")
    public List<String> disableVideoTag;

    @SerializedName("frame_down_sample_config")
    public final FrameDownSampleConfig downSampleConfig;

    @SerializedName("dynamic_interval_config")
    public final DynamicIntervalConfig dynamicIntervalConfig;

    @SerializedName("effect_group_index")
    public final int effectGroupIndex;

    @SerializedName("effect_group_type")
    public final int effectGroupType;

    @SerializedName("enable")
    public final int enable;

    @SerializedName("enable_dynamic_config")
    public final int enableDynamicConfig;

    @SerializedName("enable_video_tag")
    public boolean enableVideoTag;

    @SerializedName("enable_video_tag_invalid")
    public boolean enableVideoTagInvalid;

    @SerializedName("enable_video_tag_list")
    public List<String> enableVideoTagList;

    @SerializedName("force_async_sr_init")
    public int forceAsyncSRInit;

    @SerializedName("init_config_group_ids")
    public List<Integer> groupIds;

    @SerializedName("init_config_host")
    public String host;

    @SerializedName("analyse_interval")
    public final int interval;

    @SerializedName("dynamic_config_light_group_index")
    public final int lightGroupIndex;

    @SerializedName("dynamic_config_light_threshold")
    public final int lightThreshold;

    @SerializedName("disable_video_max_brightness_ratio_mean")
    public double maxBrightRatioMean;

    @SerializedName("disable_video_max_brightness_mean")
    public int maxBrightnessMean;

    @SerializedName("max_height")
    public int maxHeight;

    @SerializedName("disable_video_max_height")
    public int maxVideoHeight;

    @SerializedName("disable_video_max_width")
    public int maxVideoWidth;

    @SerializedName("max_width")
    public int maxWidth;

    @SerializedName("init_config_model_name_prefix")
    public String modeNamePrefix;

    @SerializedName("dynamic_config_normal_group_index")
    public final int normalGroupIndex;

    @SerializedName("pool_size")
    public int poolSize;

    @SerializedName("simple_video_brightness_adjust_config")
    public SimpleBrightBalance simpleAdjustConfig;
    public static final C20066113Wm Companion = new Object() { // from class: X.13Wm
    };
    public static int CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_MEAN = 1;
    public static int CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_MEAN_AND_RATIO = 2;
    public static int CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_RATIO = 4;
    public static int CHECK_VIDEO_BRIGHT_INFO_FILTER_INVALID = 8;

    public final AesBoostConfig copy(int i, List<Integer> list, List<String> list2, boolean z, List<String> list3, int i2, int i3, int i4, int i5, double d, boolean z2, boolean z3, List<String> list4, int i6, SimpleBrightBalance simpleBrightBalance, AesLiteConfig aesLiteConfig, List<Integer> list5, AdaptiveBrightConfig adaptiveBrightConfig, String str, String str2, String str3, List<Integer> list6, int i7, int i8, int i9, int i10, int i11, DynamicIntervalConfig dynamicIntervalConfig, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, FrameDownSampleConfig frameDownSampleConfig, int i20, int i21, int i22, int i23) {
        return new AesBoostConfig(i, list, list2, z, list3, i2, i3, i4, i5, d, z2, z3, list4, i6, simpleBrightBalance, aesLiteConfig, list5, adaptiveBrightConfig, str, str2, str3, list6, i7, i8, i9, i10, i11, dynamicIntervalConfig, i12, i13, i14, i15, i16, i17, i18, i19, frameDownSampleConfig, i20, i21, i22, i23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AesBoostConfig)) {
            return false;
        }
        AesBoostConfig aesBoostConfig = (AesBoostConfig) obj;
        return this.enable == aesBoostConfig.enable && Intrinsics.areEqual(this.disableAwemeType, aesBoostConfig.disableAwemeType) && Intrinsics.areEqual(this.disableVideoTag, aesBoostConfig.disableVideoTag) && this.disableMyAweme == aesBoostConfig.disableMyAweme && Intrinsics.areEqual(this.disableVideoSubTag, aesBoostConfig.disableVideoSubTag) && this.maxVideoHeight == aesBoostConfig.maxVideoHeight && this.maxVideoWidth == aesBoostConfig.maxVideoWidth && this.disableVideoBrightType == aesBoostConfig.disableVideoBrightType && this.maxBrightnessMean == aesBoostConfig.maxBrightnessMean && Double.compare(this.maxBrightRatioMean, aesBoostConfig.maxBrightRatioMean) == 0 && this.enableVideoTag == aesBoostConfig.enableVideoTag && this.enableVideoTagInvalid == aesBoostConfig.enableVideoTagInvalid && Intrinsics.areEqual(this.enableVideoTagList, aesBoostConfig.enableVideoTagList) && this.adjustType == aesBoostConfig.adjustType && Intrinsics.areEqual(this.simpleAdjustConfig, aesBoostConfig.simpleAdjustConfig) && Intrinsics.areEqual(this.aesLiteConfig, aesBoostConfig.aesLiteConfig) && Intrinsics.areEqual(this.aesLiteOwnerIds, aesBoostConfig.aesLiteOwnerIds) && Intrinsics.areEqual(this.adaptiveBrightConfig, aesBoostConfig.adaptiveBrightConfig) && Intrinsics.areEqual(this.host, aesBoostConfig.host) && Intrinsics.areEqual(this.accessKey, aesBoostConfig.accessKey) && Intrinsics.areEqual(this.modeNamePrefix, aesBoostConfig.modeNamePrefix) && Intrinsics.areEqual(this.groupIds, aesBoostConfig.groupIds) && this.algType == aesBoostConfig.algType && this.maxHeight == aesBoostConfig.maxHeight && this.maxWidth == aesBoostConfig.maxWidth && this.poolSize == aesBoostConfig.poolSize && this.forceAsyncSRInit == aesBoostConfig.forceAsyncSRInit && Intrinsics.areEqual(this.dynamicIntervalConfig, aesBoostConfig.dynamicIntervalConfig) && this.enableDynamicConfig == aesBoostConfig.enableDynamicConfig && this.lightThreshold == aesBoostConfig.lightThreshold && this.lightGroupIndex == aesBoostConfig.lightGroupIndex && this.darkThreshold == aesBoostConfig.darkThreshold && this.darkGroupIndex == aesBoostConfig.darkGroupIndex && this.normalGroupIndex == aesBoostConfig.normalGroupIndex && this.disableAsyncWorkPrerenderType == aesBoostConfig.disableAsyncWorkPrerenderType && this.interval == aesBoostConfig.interval && Intrinsics.areEqual(this.downSampleConfig, aesBoostConfig.downSampleConfig) && this.effectGroupType == aesBoostConfig.effectGroupType && this.effectGroupIndex == aesBoostConfig.effectGroupIndex && this.adEffectGroupIndex == aesBoostConfig.adEffectGroupIndex && this.boostFadeIn == aesBoostConfig.boostFadeIn;
    }

    public int hashCode() {
        int i = this.enable * 31;
        List<Integer> list = this.disableAwemeType;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.disableVideoTag;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.disableMyAweme ? 1231 : 1237)) * 31;
        List<String> list3 = this.disableVideoSubTag;
        int iHashCode3 = (((((((((iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.maxVideoHeight) * 31) + this.maxVideoWidth) * 31) + this.disableVideoBrightType) * 31) + this.maxBrightnessMean) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.maxBrightRatioMean);
        int i2 = (((((iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.enableVideoTag ? 1231 : 1237)) * 31) + (this.enableVideoTagInvalid ? 1231 : 1237)) * 31;
        List<String> list4 = this.enableVideoTagList;
        int iHashCode4 = (((i2 + (list4 == null ? 0 : list4.hashCode())) * 31) + this.adjustType) * 31;
        SimpleBrightBalance simpleBrightBalance = this.simpleAdjustConfig;
        int iHashCode5 = (iHashCode4 + (simpleBrightBalance == null ? 0 : simpleBrightBalance.hashCode())) * 31;
        AesLiteConfig aesLiteConfig = this.aesLiteConfig;
        int iHashCode6 = (iHashCode5 + (aesLiteConfig == null ? 0 : aesLiteConfig.hashCode())) * 31;
        List<Integer> list5 = this.aesLiteOwnerIds;
        int iHashCode7 = (iHashCode6 + (list5 == null ? 0 : list5.hashCode())) * 31;
        AdaptiveBrightConfig adaptiveBrightConfig = this.adaptiveBrightConfig;
        int iHashCode8 = (iHashCode7 + (adaptiveBrightConfig == null ? 0 : adaptiveBrightConfig.hashCode())) * 31;
        String str = this.host;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessKey;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.modeNamePrefix;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list6 = this.groupIds;
        int iHashCode12 = (((((((((((iHashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31) + this.algType) * 31) + this.maxHeight) * 31) + this.maxWidth) * 31) + this.poolSize) * 31) + this.forceAsyncSRInit) * 31;
        DynamicIntervalConfig dynamicIntervalConfig = this.dynamicIntervalConfig;
        int iHashCode13 = (((((((((((((((((iHashCode12 + (dynamicIntervalConfig == null ? 0 : dynamicIntervalConfig.hashCode())) * 31) + this.enableDynamicConfig) * 31) + this.lightThreshold) * 31) + this.lightGroupIndex) * 31) + this.darkThreshold) * 31) + this.darkGroupIndex) * 31) + this.normalGroupIndex) * 31) + this.disableAsyncWorkPrerenderType) * 31) + this.interval) * 31;
        FrameDownSampleConfig frameDownSampleConfig = this.downSampleConfig;
        return ((((((((iHashCode13 + (frameDownSampleConfig != null ? frameDownSampleConfig.hashCode() : 0)) * 31) + this.effectGroupType) * 31) + this.effectGroupIndex) * 31) + this.adEffectGroupIndex) * 31) + this.boostFadeIn;
    }

    public String toString() {
        return "AesBoostConfig(enable=" + this.enable + ", disableAwemeType=" + this.disableAwemeType + ", disableVideoTag=" + this.disableVideoTag + ", disableMyAweme=" + this.disableMyAweme + ", disableVideoSubTag=" + this.disableVideoSubTag + ", maxVideoHeight=" + this.maxVideoHeight + ", maxVideoWidth=" + this.maxVideoWidth + ", disableVideoBrightType=" + this.disableVideoBrightType + ", maxBrightnessMean=" + this.maxBrightnessMean + ", maxBrightRatioMean=" + this.maxBrightRatioMean + ", enableVideoTag=" + this.enableVideoTag + ", enableVideoTagInvalid=" + this.enableVideoTagInvalid + ", enableVideoTagList=" + this.enableVideoTagList + ", adjustType=" + this.adjustType + ", simpleAdjustConfig=" + this.simpleAdjustConfig + ", aesLiteConfig=" + this.aesLiteConfig + ", aesLiteOwnerIds=" + this.aesLiteOwnerIds + ", adaptiveBrightConfig=" + this.adaptiveBrightConfig + ", host=" + this.host + ", accessKey=" + this.accessKey + ", modeNamePrefix=" + this.modeNamePrefix + ", groupIds=" + this.groupIds + ", algType=" + this.algType + ", maxHeight=" + this.maxHeight + ", maxWidth=" + this.maxWidth + ", poolSize=" + this.poolSize + ", forceAsyncSRInit=" + this.forceAsyncSRInit + ", dynamicIntervalConfig=" + this.dynamicIntervalConfig + ", enableDynamicConfig=" + this.enableDynamicConfig + ", lightThreshold=" + this.lightThreshold + ", lightGroupIndex=" + this.lightGroupIndex + ", darkThreshold=" + this.darkThreshold + ", darkGroupIndex=" + this.darkGroupIndex + ", normalGroupIndex=" + this.normalGroupIndex + ", disableAsyncWorkPrerenderType=" + this.disableAsyncWorkPrerenderType + ", interval=" + this.interval + ", downSampleConfig=" + this.downSampleConfig + ", effectGroupType=" + this.effectGroupType + ", effectGroupIndex=" + this.effectGroupIndex + ", adEffectGroupIndex=" + this.adEffectGroupIndex + ", boostFadeIn=" + this.boostFadeIn + ')';
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final int getAdEffectGroupIndex() {
        return this.adEffectGroupIndex;
    }

    public final AdaptiveBrightConfig getAdaptiveBrightConfig() {
        return this.adaptiveBrightConfig;
    }

    public final int getAdjustType() {
        return this.adjustType;
    }

    public final AesLiteConfig getAesLiteConfig() {
        return this.aesLiteConfig;
    }

    public final List<Integer> getAesLiteOwnerIds() {
        return this.aesLiteOwnerIds;
    }

    public final int getAlgType() {
        return this.algType;
    }

    public final int getBoostFadeIn() {
        return this.boostFadeIn;
    }

    public final int getDarkGroupIndex() {
        return this.darkGroupIndex;
    }

    public final int getDarkThreshold() {
        return this.darkThreshold;
    }

    public final int getDisableAsyncWorkPrerenderType() {
        return this.disableAsyncWorkPrerenderType;
    }

    public final List<Integer> getDisableAwemeType() {
        return this.disableAwemeType;
    }

    public final boolean getDisableMyAweme() {
        return this.disableMyAweme;
    }

    public final int getDisableVideoBrightType() {
        return this.disableVideoBrightType;
    }

    public final List<String> getDisableVideoSubTag() {
        return this.disableVideoSubTag;
    }

    public final List<String> getDisableVideoTag() {
        return this.disableVideoTag;
    }

    public final FrameDownSampleConfig getDownSampleConfig() {
        return this.downSampleConfig;
    }

    public final DynamicIntervalConfig getDynamicIntervalConfig() {
        return this.dynamicIntervalConfig;
    }

    public final int getEffectGroupIndex() {
        return this.effectGroupIndex;
    }

    public final int getEffectGroupType() {
        return this.effectGroupType;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final int getEnableDynamicConfig() {
        return this.enableDynamicConfig;
    }

    public final boolean getEnableVideoTag() {
        return this.enableVideoTag;
    }

    public final boolean getEnableVideoTagInvalid() {
        return this.enableVideoTagInvalid;
    }

    public final List<String> getEnableVideoTagList() {
        return this.enableVideoTagList;
    }

    public final int getForceAsyncSRInit() {
        return this.forceAsyncSRInit;
    }

    public final List<Integer> getGroupIds() {
        return this.groupIds;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getLightGroupIndex() {
        return this.lightGroupIndex;
    }

    public final int getLightThreshold() {
        return this.lightThreshold;
    }

    public final double getMaxBrightRatioMean() {
        return this.maxBrightRatioMean;
    }

    public final int getMaxBrightnessMean() {
        return this.maxBrightnessMean;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final int getMaxVideoHeight() {
        return this.maxVideoHeight;
    }

    public final int getMaxVideoWidth() {
        return this.maxVideoWidth;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final String getModeNamePrefix() {
        return this.modeNamePrefix;
    }

    public final int getNormalGroupIndex() {
        return this.normalGroupIndex;
    }

    public final int getPoolSize() {
        return this.poolSize;
    }

    public final SimpleBrightBalance getSimpleAdjustConfig() {
        return this.simpleAdjustConfig;
    }

    public final boolean checkVideoBrightInfo() {
        if (this.disableVideoBrightType > 0) {
            return true;
        }
        return false;
    }

    public final boolean isDynamicEnable() {
        if (this.enableDynamicConfig == 1) {
            return true;
        }
        return false;
    }

    public final boolean isEnable() {
        if (this.enable >= 1) {
            return true;
        }
        return false;
    }

    public final boolean checkInvalidBrightInfo() {
        int i = this.disableVideoBrightType;
        int i2 = CHECK_VIDEO_BRIGHT_INFO_FILTER_INVALID;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public final boolean checkMaxBrightMean() {
        int i = this.disableVideoBrightType;
        int i2 = CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_MEAN;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public final boolean checkMaxBrightMeanAndRatio() {
        int i = this.disableVideoBrightType;
        int i2 = CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_MEAN_AND_RATIO;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public final boolean checkMaxBrightRatio() {
        int i = this.disableVideoBrightType;
        int i2 = CHECK_VIDEO_BRIGHT_INFO_FILTER_MAX_RATIO;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public final boolean isEnableOnlyOpenTR() {
        if (this.enable == 2) {
            return true;
        }
        return false;
    }

    public AesBoostConfig() {
        this(0, CollectionsKt__CollectionsJVMKt.listOf(135), CollectionsKt__CollectionsKt.emptyList(), true, CollectionsKt__CollectionsKt.emptyList(), 1920, 1920, 0, 255, 1.0d, false, false, CollectionsKt__CollectionsKt.emptyList(), 1, new SimpleBrightBalance(1.0f, 1.0f), new AesLiteConfig(new AesLiteParam(0.0f, 0.0f, 0.5f), 0, new AesLiteParam(0.0f, 0.0f, 0.5f)), CollectionsKt__CollectionsKt.emptyList(), new AdaptiveBrightConfig(new AdaptiveBrightParam(0, 0, 0, 128.0f, 500.0f, 0.5f, 0.5f, 0.0f, 2.0f, 0.0f, 2.0f, 0.0f, 2.0f, 1.0f, 0.0f, 0.0f), new AdaptiveBrightParam(0, 0, 0, 128.0f, 500.0f, 0.5f, 0.5f, 0.0f, 2.0f, 0.0f, 2.0f, 0.0f, 2.0f, 1.0f, 0.0f, 0.0f)), "", "", "", CollectionsKt__CollectionsKt.emptyList(), 0, 1920, 1920, 2, 0, null, 0, 180, 0, 50, 0, 0, 64, 1, new FrameDownSampleConfig(1, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()), 3, 0, 0, 0);
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setAdaptiveBrightConfig(AdaptiveBrightConfig adaptiveBrightConfig) {
        this.adaptiveBrightConfig = adaptiveBrightConfig;
    }

    public final void setAdjustType(int i) {
        this.adjustType = i;
    }

    public final void setAesLiteConfig(AesLiteConfig aesLiteConfig) {
        this.aesLiteConfig = aesLiteConfig;
    }

    public final void setAlgType(int i) {
        this.algType = i;
    }

    public final void setDisableAwemeType(List<Integer> list) {
        this.disableAwemeType = list;
    }

    public final void setDisableMyAweme(boolean z) {
        this.disableMyAweme = z;
    }

    public final void setDisableVideoBrightType(int i) {
        this.disableVideoBrightType = i;
    }

    public final void setDisableVideoSubTag(List<String> list) {
        this.disableVideoSubTag = list;
    }

    public final void setDisableVideoTag(List<String> list) {
        this.disableVideoTag = list;
    }

    public final void setEnableVideoTag(boolean z) {
        this.enableVideoTag = z;
    }

    public final void setEnableVideoTagInvalid(boolean z) {
        this.enableVideoTagInvalid = z;
    }

    public final void setEnableVideoTagList(List<String> list) {
        this.enableVideoTagList = list;
    }

    public final void setForceAsyncSRInit(int i) {
        this.forceAsyncSRInit = i;
    }

    public final void setGroupIds(List<Integer> list) {
        this.groupIds = list;
    }

    public final void setHost(String str) {
        this.host = str;
    }

    public final void setMaxBrightRatioMean(double d) {
        this.maxBrightRatioMean = d;
    }

    public final void setMaxBrightnessMean(int i) {
        this.maxBrightnessMean = i;
    }

    public final void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    public final void setMaxVideoHeight(int i) {
        this.maxVideoHeight = i;
    }

    public final void setMaxVideoWidth(int i) {
        this.maxVideoWidth = i;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setModeNamePrefix(String str) {
        this.modeNamePrefix = str;
    }

    public final void setPoolSize(int i) {
        this.poolSize = i;
    }

    public final void setSimpleAdjustConfig(SimpleBrightBalance simpleBrightBalance) {
        this.simpleAdjustConfig = simpleBrightBalance;
    }

    public AesBoostConfig(int i, List<Integer> list, List<String> list2, boolean z, List<String> list3, int i2, int i3, int i4, int i5, double d, boolean z2, boolean z3, List<String> list4, int i6, SimpleBrightBalance simpleBrightBalance, AesLiteConfig aesLiteConfig, List<Integer> list5, AdaptiveBrightConfig adaptiveBrightConfig, String str, String str2, String str3, List<Integer> list6, int i7, int i8, int i9, int i10, int i11, DynamicIntervalConfig dynamicIntervalConfig, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, FrameDownSampleConfig frameDownSampleConfig, int i20, int i21, int i22, int i23) {
        this.enable = i;
        this.disableAwemeType = list;
        this.disableVideoTag = list2;
        this.disableMyAweme = z;
        this.disableVideoSubTag = list3;
        this.maxVideoHeight = i2;
        this.maxVideoWidth = i3;
        this.disableVideoBrightType = i4;
        this.maxBrightnessMean = i5;
        this.maxBrightRatioMean = d;
        this.enableVideoTag = z2;
        this.enableVideoTagInvalid = z3;
        this.enableVideoTagList = list4;
        this.adjustType = i6;
        this.simpleAdjustConfig = simpleBrightBalance;
        this.aesLiteConfig = aesLiteConfig;
        this.aesLiteOwnerIds = list5;
        this.adaptiveBrightConfig = adaptiveBrightConfig;
        this.host = str;
        this.accessKey = str2;
        this.modeNamePrefix = str3;
        this.groupIds = list6;
        this.algType = i7;
        this.maxHeight = i8;
        this.maxWidth = i9;
        this.poolSize = i10;
        this.forceAsyncSRInit = i11;
        this.dynamicIntervalConfig = dynamicIntervalConfig;
        this.enableDynamicConfig = i12;
        this.lightThreshold = i13;
        this.lightGroupIndex = i14;
        this.darkThreshold = i15;
        this.darkGroupIndex = i16;
        this.normalGroupIndex = i17;
        this.disableAsyncWorkPrerenderType = i18;
        this.interval = i19;
        this.downSampleConfig = frameDownSampleConfig;
        this.effectGroupType = i20;
        this.effectGroupIndex = i21;
        this.adEffectGroupIndex = i22;
        this.boostFadeIn = i23;
    }
}
