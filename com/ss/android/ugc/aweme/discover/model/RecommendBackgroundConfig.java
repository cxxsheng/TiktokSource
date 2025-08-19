package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RecommendBackgroundConfig implements Serializable {

    @SerializedName("bg_type")
    public final String backgroundType;

    @SerializedName("gradient_color")
    public final GradientConfig gradient;

    @SerializedName("pure_color")
    public final ColorConfig pureColor;

    public final RecommendBackgroundConfig copy(String str, GradientConfig gradientConfig, ColorConfig colorConfig) {
        return new RecommendBackgroundConfig(str, gradientConfig, colorConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendBackgroundConfig)) {
            return false;
        }
        RecommendBackgroundConfig recommendBackgroundConfig = (RecommendBackgroundConfig) obj;
        return Intrinsics.areEqual(this.backgroundType, recommendBackgroundConfig.backgroundType) && Intrinsics.areEqual(this.gradient, recommendBackgroundConfig.gradient) && Intrinsics.areEqual(this.pureColor, recommendBackgroundConfig.pureColor);
    }

    public int hashCode() {
        String str = this.backgroundType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GradientConfig gradientConfig = this.gradient;
        int iHashCode2 = (iHashCode + (gradientConfig == null ? 0 : gradientConfig.hashCode())) * 31;
        ColorConfig colorConfig = this.pureColor;
        return iHashCode2 + (colorConfig != null ? colorConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendBackgroundConfig(backgroundType=");
        sb.append(this.backgroundType);
        sb.append(", gradient=");
        sb.append(this.gradient);
        sb.append(", pureColor=");
        sb.append(this.pureColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundType() {
        return this.backgroundType;
    }

    public final GradientConfig getGradient() {
        return this.gradient;
    }

    public final ColorConfig getPureColor() {
        return this.pureColor;
    }

    public RecommendBackgroundConfig() {
        this(null, null, null);
    }

    public RecommendBackgroundConfig(String str, GradientConfig gradientConfig, ColorConfig colorConfig) {
        this.backgroundType = str;
        this.gradient = gradientConfig;
        this.pureColor = colorConfig;
    }
}
