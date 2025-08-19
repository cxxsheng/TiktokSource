package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class BackgroundConfig implements Serializable {

    @SerializedName("bg_type")
    public final String backgroundType;

    @SerializedName("gradient")
    public final GradientConfig gradient;

    @SerializedName("pure_color")
    public final ColorConfig pureColor;

    public final BackgroundConfig copy(String str, GradientConfig gradientConfig, ColorConfig colorConfig) {
        return new BackgroundConfig(str, gradientConfig, colorConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundConfig)) {
            return false;
        }
        BackgroundConfig backgroundConfig = (BackgroundConfig) obj;
        return Intrinsics.areEqual(this.backgroundType, backgroundConfig.backgroundType) && Intrinsics.areEqual(this.gradient, backgroundConfig.gradient) && Intrinsics.areEqual(this.pureColor, backgroundConfig.pureColor);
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
        sb.append("BackgroundConfig(backgroundType=");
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

    public BackgroundConfig() {
        this(null, null, null);
    }

    public BackgroundConfig(String str, GradientConfig gradientConfig, ColorConfig colorConfig) {
        this.backgroundType = str;
        this.gradient = gradientConfig;
        this.pureColor = colorConfig;
    }
}
