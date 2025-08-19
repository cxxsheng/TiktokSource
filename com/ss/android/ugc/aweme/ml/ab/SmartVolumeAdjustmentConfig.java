package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartVolumeAdjustmentConfig extends SmartSceneConfig {
    public static final Parcelable.Creator<SmartVolumeAdjustmentConfig> CREATOR = new C445510HSg(SmartVolumeAdjustmentConfig.class);

    @SerializedName("audio_type_list")
    public List<String> audioTypeList;

    @SerializedName("ecommerce_audio_config")
    public EcommerceAudioConfig ecommerceAudioConfig;

    @SerializedName("judge_ad")
    public boolean judgeAd;

    @SerializedName("judge_audio")
    public boolean judgeAudio;

    @SerializedName("judge_default")
    public boolean judgeDefault;

    @SerializedName("judge_device")
    public boolean judgeDevice;

    @SerializedName("judge_outdoor")
    public boolean judgeOutdoor;

    @SerializedName("judge_volume_portrait")
    public boolean judgeVolumePortrait;

    @SerializedName("max_lufs")
    public float maxLufs;

    @SerializedName("min_lufs")
    public float minLufs;

    @SerializedName("morning_har_list")
    public List<String> morningHarList;

    @SerializedName("morning_list")
    public List<Integer> morningList;

    @SerializedName("night_har_list")
    public List<String> nightHarList;

    @SerializedName("night_list")
    public List<Integer> nightList;

    @SerializedName("source_loudness_config")
    public SourceLoudnessConfig sourceLoudnessConfig;

    @SerializedName("strategy_type")
    public int strategyType;

    @SerializedName("trigger_by_default")
    public boolean triggerByDefault;

    @SerializedName("use_smart_ad_audio")
    public boolean useSmartAdAudio;

    @SerializedName("use_tagv2")
    public boolean useTagV2;

    @SerializedName("video_tags_for_decrease")
    public List<Long> videoTagsForDecrease;

    @SerializedName("video_tags_for_increase")
    public List<Long> videoTagsForIncrease;

    @SerializedName("volume_boot_feeds_config")
    public VolumeBootFeedsConfig volumeBootFeedsConfig;

    @SerializedName("volume_change_config")
    public List<VolumeChangeConfig> volumeChangeConfig;

    @SerializedName("volume_portrait_config")
    public VolumePortraitConfig volumePortraitConfig;

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.triggerByDefault ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.strategyType);
        parcel.writeTypedList(this.volumeChangeConfig);
        parcel.writeList(this.videoTagsForIncrease);
        parcel.writeList(this.videoTagsForDecrease);
        parcel.writeList(this.nightList);
        parcel.writeList(this.morningList);
        parcel.writeStringList(this.nightHarList);
        parcel.writeStringList(this.morningHarList);
        parcel.writeFloat(this.maxLufs);
        parcel.writeFloat(this.minLufs);
        parcel.writeByte(this.useTagV2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.judgeAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.judgeDevice ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.judgeAudio ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.judgeOutdoor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.judgeDefault ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.audioTypeList);
        parcel.writeByte(this.judgeVolumePortrait ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.volumePortraitConfig, i);
        parcel.writeByte(this.useSmartAdAudio ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.sourceLoudnessConfig, i);
        parcel.writeParcelable(this.ecommerceAudioConfig, i);
        parcel.writeParcelable(this.volumeBootFeedsConfig, i);
    }

    /* loaded from: classes30.dex */
    public static final class EcommerceAudioConfig implements Parcelable {
        public static final Parcelable.Creator<EcommerceAudioConfig> CREATOR = new C445510HSg(EcommerceAudioConfig.class);

        @SerializedName("dynamic")
        public int dynamic;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("target_lufs")
        public float targetLufs;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.targetLufs);
            parcel.writeInt(this.dynamic);
        }

        public final int getDynamic() {
            return this.dynamic;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getTargetLufs() {
            return this.targetLufs;
        }

        public EcommerceAudioConfig() {
            this.targetLufs = -12.0f;
            this.dynamic = -1;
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

        public EcommerceAudioConfig(Parcel parcel) {
            boolean z;
            this.targetLufs = -12.0f;
            this.dynamic = -1;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enable = z;
            this.targetLufs = parcel.readFloat();
            this.dynamic = parcel.readInt();
        }
    }

    public static final class SourceLoudnessConfig implements Parcelable {
        public static final Parcelable.Creator<SourceLoudnessConfig> CREATOR = new C445510HSg(SourceLoudnessConfig.class);

        @SerializedName("coeff_a")
        public float coefficientA;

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

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.useVolumeInfo ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.coefficientA);
            parcel.writeFloat(this.coefficientB);
            parcel.writeFloat(this.coefficientC);
            parcel.writeFloat(this.offsetRangeLower);
            parcel.writeFloat(this.offsetRangeUpper);
        }

        public final float getCoefficientA() {
            return this.coefficientA;
        }

        public final float getCoefficientB() {
            return this.coefficientB;
        }

        public final float getCoefficientC() {
            return this.coefficientC;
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

        public SourceLoudnessConfig() {
            this.coefficientA = 1.0f;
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

        public SourceLoudnessConfig(Parcel parcel) {
            boolean z;
            this.coefficientA = 1.0f;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enable = z;
            this.useVolumeInfo = parcel.readByte() != 0;
            this.coefficientA = parcel.readFloat();
            this.coefficientB = parcel.readFloat();
            this.coefficientC = parcel.readFloat();
            this.offsetRangeLower = parcel.readFloat();
            this.offsetRangeUpper = parcel.readFloat();
        }
    }

    /* loaded from: classes30.dex */
    public static final class VolumeBootFeedsConfig implements Parcelable {
        public static final Parcelable.Creator<VolumeBootFeedsConfig> CREATOR = new C445510HSg(VolumeBootFeedsConfig.class);

        @SerializedName("count")
        public int count;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("loudness")
        public float loudness;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.count);
            parcel.writeFloat(this.loudness);
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final float getLoudness() {
            return this.loudness;
        }

        public VolumeBootFeedsConfig() {
            this.loudness = -12.0f;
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

        public VolumeBootFeedsConfig(Parcel parcel) {
            boolean z;
            this.loudness = -12.0f;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enable = z;
            this.count = parcel.readInt();
            this.loudness = parcel.readFloat();
        }
    }

    /* loaded from: classes30.dex */
    public static final class VolumeChangeConfig implements Parcelable {
        public static final Parcelable.Creator<VolumeChangeConfig> CREATOR = new C445510HSg(VolumeChangeConfig.class);

        @SerializedName("dynamic")
        public int dynamic;

        @SerializedName("lufs_change")
        public float lufsChange;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.lufsChange);
            parcel.writeInt(this.dynamic);
        }

        public final int getDynamic() {
            return this.dynamic;
        }

        public final float getLufsChange() {
            return this.lufsChange;
        }

        public VolumeChangeConfig() {
            this.dynamic = -1;
        }

        public final void setDynamic(int i) {
            this.dynamic = i;
        }

        public final void setLufsChange(float f) {
            this.lufsChange = f;
        }

        public VolumeChangeConfig(Parcel parcel) {
            this.dynamic = -1;
            this.lufsChange = parcel.readFloat();
            this.dynamic = parcel.readInt();
        }
    }

    /* loaded from: classes30.dex */
    public static final class VolumePortraitConfig implements Parcelable {
        public static final Parcelable.Creator<VolumePortraitConfig> CREATOR = new C445510HSg(VolumePortraitConfig.class);

        @SerializedName("confidence_key")
        public String confidenceKey;

        @SerializedName("confidence_threshold")
        public float confidenceThreshold;

        @SerializedName("decrease_ratio_threshold")
        public float decreaseRatioThreshold;

        @SerializedName("history_lufs_key")
        public String historyLufsKey;

        @SerializedName("increase_ratio_threshold")
        public float increaseRatioThreshold;

        @SerializedName("ratio_key")
        public String ratioKey;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.historyLufsKey);
            parcel.writeString(this.ratioKey);
            parcel.writeString(this.confidenceKey);
            parcel.writeFloat(this.increaseRatioThreshold);
            parcel.writeFloat(this.decreaseRatioThreshold);
            parcel.writeFloat(this.confidenceThreshold);
        }

        public final String getConfidenceKey() {
            return this.confidenceKey;
        }

        public final float getConfidenceThreshold() {
            return this.confidenceThreshold;
        }

        public final float getDecreaseRatioThreshold() {
            return this.decreaseRatioThreshold;
        }

        public final String getHistoryLufsKey() {
            return this.historyLufsKey;
        }

        public final float getIncreaseRatioThreshold() {
            return this.increaseRatioThreshold;
        }

        public final String getRatioKey() {
            return this.ratioKey;
        }

        public VolumePortraitConfig() {
            this.increaseRatioThreshold = 0.5f;
            this.decreaseRatioThreshold = 0.5f;
            this.confidenceThreshold = 50.0f;
        }

        public final void setConfidenceKey(String str) {
            this.confidenceKey = str;
        }

        public final void setConfidenceThreshold(float f) {
            this.confidenceThreshold = f;
        }

        public final void setDecreaseRatioThreshold(float f) {
            this.decreaseRatioThreshold = f;
        }

        public final void setHistoryLufsKey(String str) {
            this.historyLufsKey = str;
        }

        public final void setIncreaseRatioThreshold(float f) {
            this.increaseRatioThreshold = f;
        }

        public final void setRatioKey(String str) {
            this.ratioKey = str;
        }

        public VolumePortraitConfig(Parcel parcel) {
            this.increaseRatioThreshold = 0.5f;
            this.decreaseRatioThreshold = 0.5f;
            this.confidenceThreshold = 50.0f;
            this.historyLufsKey = parcel.readString();
            this.ratioKey = parcel.readString();
            this.confidenceKey = parcel.readString();
            this.increaseRatioThreshold = parcel.readFloat();
            this.decreaseRatioThreshold = parcel.readFloat();
            this.confidenceThreshold = parcel.readFloat();
        }
    }

    public final List<String> getAudioTypeList() {
        return this.audioTypeList;
    }

    public final EcommerceAudioConfig getEcommerceAudioConfig() {
        return this.ecommerceAudioConfig;
    }

    public final boolean getJudgeAd() {
        return this.judgeAd;
    }

    public final boolean getJudgeAudio() {
        return this.judgeAudio;
    }

    public final boolean getJudgeDefault() {
        return this.judgeDefault;
    }

    public final boolean getJudgeDevice() {
        return this.judgeDevice;
    }

    public final boolean getJudgeOutdoor() {
        return this.judgeOutdoor;
    }

    public final boolean getJudgeVolumePortrait() {
        return this.judgeVolumePortrait;
    }

    public final float getMaxLufs() {
        return this.maxLufs;
    }

    public final float getMinLufs() {
        return this.minLufs;
    }

    public final List<String> getMorningHarList() {
        return this.morningHarList;
    }

    public final List<Integer> getMorningList() {
        return this.morningList;
    }

    public final List<String> getNightHarList() {
        return this.nightHarList;
    }

    public final List<Integer> getNightList() {
        return this.nightList;
    }

    public final SourceLoudnessConfig getSourceLoudnessConfig() {
        return this.sourceLoudnessConfig;
    }

    public final int getStrategyType() {
        return this.strategyType;
    }

    public final boolean getTriggerByDefault() {
        return this.triggerByDefault;
    }

    public final boolean getUseSmartAdAudio() {
        return this.useSmartAdAudio;
    }

    public final boolean getUseTagV2() {
        return this.useTagV2;
    }

    public final List<Long> getVideoTagsForDecrease() {
        return this.videoTagsForDecrease;
    }

    public final List<Long> getVideoTagsForIncrease() {
        return this.videoTagsForIncrease;
    }

    public final VolumeBootFeedsConfig getVolumeBootFeedsConfig() {
        return this.volumeBootFeedsConfig;
    }

    public final List<VolumeChangeConfig> getVolumeChangeConfig() {
        return this.volumeChangeConfig;
    }

    public final VolumePortraitConfig getVolumePortraitConfig() {
        return this.volumePortraitConfig;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartVolumeAdjustmentConfig() {
        setScene("smart_volume_adjustment");
        this.outType = "classify";
        this.videoTagsForIncrease = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{2010L, 2023L});
        this.videoTagsForDecrease = CollectionsKt__CollectionsJVMKt.listOf(2019L);
        this.nightList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{22, 23, 0, 1, 2, 3, 4, 5, 6});
        this.morningList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 9, 10, 11, 12, 13, 14});
        this.nightHarList = CollectionsKt__CollectionsJVMKt.listOf("3");
        this.morningHarList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "2"});
        this.maxLufs = -7.0f;
        this.minLufs = -14.0f;
        this.audioTypeList = CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION);
    }

    public final void setAudioTypeList(List<String> list) {
        this.audioTypeList = list;
    }

    public final void setEcommerceAudioConfig(EcommerceAudioConfig ecommerceAudioConfig) {
        this.ecommerceAudioConfig = ecommerceAudioConfig;
    }

    public final void setJudgeAd(boolean z) {
        this.judgeAd = z;
    }

    public final void setJudgeAudio(boolean z) {
        this.judgeAudio = z;
    }

    public final void setJudgeDefault(boolean z) {
        this.judgeDefault = z;
    }

    public final void setJudgeDevice(boolean z) {
        this.judgeDevice = z;
    }

    public final void setJudgeOutdoor(boolean z) {
        this.judgeOutdoor = z;
    }

    public final void setJudgeVolumePortrait(boolean z) {
        this.judgeVolumePortrait = z;
    }

    public final void setMaxLufs(float f) {
        this.maxLufs = f;
    }

    public final void setMinLufs(float f) {
        this.minLufs = f;
    }

    public final void setSourceLoudnessConfig(SourceLoudnessConfig sourceLoudnessConfig) {
        this.sourceLoudnessConfig = sourceLoudnessConfig;
    }

    public final void setStrategyType(int i) {
        this.strategyType = i;
    }

    public final void setTriggerByDefault(boolean z) {
        this.triggerByDefault = z;
    }

    public final void setUseSmartAdAudio(boolean z) {
        this.useSmartAdAudio = z;
    }

    public final void setUseTagV2(boolean z) {
        this.useTagV2 = z;
    }

    public final void setVolumeBootFeedsConfig(VolumeBootFeedsConfig volumeBootFeedsConfig) {
        this.volumeBootFeedsConfig = volumeBootFeedsConfig;
    }

    public final void setVolumeChangeConfig(List<VolumeChangeConfig> list) {
        this.volumeChangeConfig = list;
    }

    public final void setVolumePortraitConfig(VolumePortraitConfig volumePortraitConfig) {
        this.volumePortraitConfig = volumePortraitConfig;
    }

    public final void setMorningHarList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.morningHarList = list;
    }

    public final void setMorningList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.morningList = list;
    }

    public final void setNightHarList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.nightHarList = list;
    }

    public final void setNightList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.nightList = list;
    }

    public final void setVideoTagsForDecrease(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videoTagsForDecrease = list;
    }

    public final void setVideoTagsForIncrease(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videoTagsForIncrease = list;
    }

    public SmartVolumeAdjustmentConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        super(parcel);
        setScene("smart_volume_adjustment");
        this.outType = "classify";
        this.videoTagsForIncrease = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{2010L, 2023L});
        this.videoTagsForDecrease = CollectionsKt__CollectionsJVMKt.listOf(2019L);
        this.nightList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{22, 23, 0, 1, 2, 3, 4, 5, 6});
        this.morningList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 9, 10, 11, 12, 13, 14});
        this.nightHarList = CollectionsKt__CollectionsJVMKt.listOf("3");
        this.morningHarList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "2"});
        this.maxLufs = -7.0f;
        this.minLufs = -14.0f;
        this.audioTypeList = CollectionsKt__CollectionsJVMKt.listOf(ProfileManager.VERSION);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.triggerByDefault = z;
        this.strategyType = parcel.readInt();
        this.volumeChangeConfig = parcel.createTypedArrayList(VolumeChangeConfig.CREATOR);
        this.videoTagsForIncrease = parcel.readArrayList(SmartVolumeAdjustmentConfig.class.getClassLoader());
        this.videoTagsForDecrease = parcel.readArrayList(SmartVolumeAdjustmentConfig.class.getClassLoader());
        this.nightList = parcel.readArrayList(SmartVolumeAdjustmentConfig.class.getClassLoader());
        this.morningList = parcel.readArrayList(SmartVolumeAdjustmentConfig.class.getClassLoader());
        this.nightHarList = parcel.createStringArrayList();
        this.morningHarList = parcel.createStringArrayList();
        this.maxLufs = parcel.readFloat();
        this.minLufs = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.useTagV2 = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.judgeAd = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.judgeDevice = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.judgeAudio = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.judgeOutdoor = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.judgeDefault = z7;
        this.audioTypeList = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.judgeVolumePortrait = z8;
        this.volumePortraitConfig = (VolumePortraitConfig) parcel.readParcelable(VolumePortraitConfig.class.getClassLoader());
        this.useSmartAdAudio = parcel.readByte() != 0;
        this.sourceLoudnessConfig = (SourceLoudnessConfig) parcel.readParcelable(SourceLoudnessConfig.class.getClassLoader());
        this.ecommerceAudioConfig = (EcommerceAudioConfig) parcel.readParcelable(EcommerceAudioConfig.class.getClassLoader());
        this.volumeBootFeedsConfig = (VolumeBootFeedsConfig) parcel.readParcelable(VolumeBootFeedsConfig.class.getClassLoader());
    }
}
