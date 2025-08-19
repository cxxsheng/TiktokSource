package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class SpecialBitrateCondition extends BitrateCondition {

    @SerializedName("common_check")
    public final CommonCondition commonCondition;

    @SerializedName("video_check")
    public final VideoCondition videoCondition;

    public final CommonCondition getCommonCondition() {
        return this.commonCondition;
    }

    public final VideoCondition getVideoCondition() {
        return this.videoCondition;
    }

    public SpecialBitrateCondition() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.playerkit.exp.model.BitrateCondition
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialBitrateCondition(commonCondition=");
        sb.append(this.commonCondition);
        sb.append(", videoCondition=");
        sb.append(this.videoCondition);
        sb.append(',');
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SpecialBitrateCondition(CommonCondition commonCondition, VideoCondition videoCondition) {
        this.commonCondition = commonCondition;
        this.videoCondition = videoCondition;
    }
}
