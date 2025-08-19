package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CloseAnimationConfig implements Serializable {
    public Pair<Boolean, FrequencyInfo> animControlInfo;

    @SerializedName("animation_config")
    public final AnimationConfig animationConfig;

    @SerializedName("module_id")
    public final String module;

    @SerializedName("target_id")
    public final String targetId;

    public final CloseAnimationConfig copy(AnimationConfig animationConfig, String str, String str2) {
        return new CloseAnimationConfig(animationConfig, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseAnimationConfig)) {
            return false;
        }
        CloseAnimationConfig closeAnimationConfig = (CloseAnimationConfig) obj;
        return Intrinsics.areEqual(this.animationConfig, closeAnimationConfig.animationConfig) && Intrinsics.areEqual(this.module, closeAnimationConfig.module) && Intrinsics.areEqual(this.targetId, closeAnimationConfig.targetId);
    }

    public int hashCode() {
        AnimationConfig animationConfig = this.animationConfig;
        int iHashCode = (animationConfig == null ? 0 : animationConfig.hashCode()) * 31;
        String str = this.module;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.targetId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseAnimationConfig(animationConfig=");
        sb.append(this.animationConfig);
        sb.append(", module=");
        sb.append(this.module);
        sb.append(", targetId=");
        sb.append(this.targetId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Pair<Boolean, FrequencyInfo> getAnimControlInfo() {
        return this.animControlInfo;
    }

    public final AnimationConfig getAnimationConfig() {
        return this.animationConfig;
    }

    public final String getModule() {
        return this.module;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public CloseAnimationConfig() {
        this(null, null, null);
    }

    public final void setAnimControlInfo(Pair<Boolean, FrequencyInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.animControlInfo.getFirst().booleanValue()) {
            this.animControlInfo = value;
        }
    }

    public CloseAnimationConfig(AnimationConfig animationConfig, String str, String str2) {
        this.animationConfig = animationConfig;
        this.module = str;
        this.targetId = str2;
        this.animControlInfo = new Pair<>(Boolean.FALSE, null);
    }
}
