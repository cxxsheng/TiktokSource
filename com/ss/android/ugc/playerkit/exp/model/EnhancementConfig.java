package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class EnhancementConfig {

    @SerializedName("bitrate_check")
    public final BitrateCondition bitrateCondition;

    @SerializedName("common_check")
    public final CommonCondition commonCondition;

    @SerializedName("smart_check")
    public final SmartEnhancement smartEnhancement;

    @SerializedName("bitrate_1080_check")
    public final SpecialBitrateCondition specialBitrateCondition;

    @SerializedName("video_check")
    public final VideoCondition videoCondition;

    public final EnhancementConfig copy(SmartEnhancement smartEnhancement, CommonCondition commonCondition, VideoCondition videoCondition, BitrateCondition bitrateCondition, SpecialBitrateCondition specialBitrateCondition) {
        return new EnhancementConfig(smartEnhancement, commonCondition, videoCondition, bitrateCondition, specialBitrateCondition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnhancementConfig)) {
            return false;
        }
        EnhancementConfig enhancementConfig = (EnhancementConfig) obj;
        return Intrinsics.areEqual(this.smartEnhancement, enhancementConfig.smartEnhancement) && Intrinsics.areEqual(this.commonCondition, enhancementConfig.commonCondition) && Intrinsics.areEqual(this.videoCondition, enhancementConfig.videoCondition) && Intrinsics.areEqual(this.bitrateCondition, enhancementConfig.bitrateCondition) && Intrinsics.areEqual(this.specialBitrateCondition, enhancementConfig.specialBitrateCondition);
    }

    public int hashCode() {
        SmartEnhancement smartEnhancement = this.smartEnhancement;
        int iHashCode = (smartEnhancement == null ? 0 : smartEnhancement.hashCode()) * 31;
        CommonCondition commonCondition = this.commonCondition;
        int iHashCode2 = (iHashCode + (commonCondition == null ? 0 : commonCondition.hashCode())) * 31;
        VideoCondition videoCondition = this.videoCondition;
        int iHashCode3 = (iHashCode2 + (videoCondition == null ? 0 : videoCondition.hashCode())) * 31;
        BitrateCondition bitrateCondition = this.bitrateCondition;
        int iHashCode4 = (iHashCode3 + (bitrateCondition == null ? 0 : bitrateCondition.hashCode())) * 31;
        SpecialBitrateCondition specialBitrateCondition = this.specialBitrateCondition;
        return iHashCode4 + (specialBitrateCondition != null ? specialBitrateCondition.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhancementConfig(smartEnhancement=");
        sb.append(this.smartEnhancement);
        sb.append(", commonCondition=");
        sb.append(this.commonCondition);
        sb.append(", videoCondition=");
        sb.append(this.videoCondition);
        sb.append(", bitrateCondition=");
        sb.append(this.bitrateCondition);
        sb.append(", specialBitrateCondition=");
        sb.append(this.specialBitrateCondition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BitrateCondition getBitrateCondition() {
        return this.bitrateCondition;
    }

    public final CommonCondition getCommonCondition() {
        return this.commonCondition;
    }

    public final SmartEnhancement getSmartEnhancement() {
        return this.smartEnhancement;
    }

    public final SpecialBitrateCondition getSpecialBitrateCondition() {
        return this.specialBitrateCondition;
    }

    public final VideoCondition getVideoCondition() {
        return this.videoCondition;
    }

    public EnhancementConfig() {
        this(null, null, null, null, null);
    }

    public EnhancementConfig(SmartEnhancement smartEnhancement, CommonCondition commonCondition, VideoCondition videoCondition, BitrateCondition bitrateCondition, SpecialBitrateCondition specialBitrateCondition) {
        this.smartEnhancement = smartEnhancement;
        this.commonCondition = commonCondition;
        this.videoCondition = videoCondition;
        this.bitrateCondition = bitrateCondition;
        this.specialBitrateCondition = specialBitrateCondition;
    }
}
