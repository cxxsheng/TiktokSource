package com.minigame.merge.miniapp.mix.loading.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CustomLoadingConfig {
    public final BarConfig barConfig;
    public final int designHeight;
    public final int designWidth;
    public final IconConfig iconConfig;
    public final MaterialConfig materialConfig;
    public final String scaleMode;
    public final TextConfig textConfig;
    public final int totalLaunchTime;

    public final CustomLoadingConfig copy(BarConfig barConfig, int i, int i2, IconConfig iconConfig, MaterialConfig materialConfig, String str, TextConfig textConfig, int i3) {
        return new CustomLoadingConfig(barConfig, i, i2, iconConfig, materialConfig, str, textConfig, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomLoadingConfig)) {
            return false;
        }
        CustomLoadingConfig customLoadingConfig = (CustomLoadingConfig) obj;
        return Intrinsics.areEqual(this.barConfig, customLoadingConfig.barConfig) && this.designHeight == customLoadingConfig.designHeight && this.designWidth == customLoadingConfig.designWidth && Intrinsics.areEqual(this.iconConfig, customLoadingConfig.iconConfig) && Intrinsics.areEqual(this.materialConfig, customLoadingConfig.materialConfig) && Intrinsics.areEqual(this.scaleMode, customLoadingConfig.scaleMode) && Intrinsics.areEqual(this.textConfig, customLoadingConfig.textConfig) && this.totalLaunchTime == customLoadingConfig.totalLaunchTime;
    }

    public int hashCode() {
        BarConfig barConfig = this.barConfig;
        int iHashCode = (((((barConfig == null ? 0 : barConfig.hashCode()) * 31) + this.designHeight) * 31) + this.designWidth) * 31;
        IconConfig iconConfig = this.iconConfig;
        int iHashCode2 = (iHashCode + (iconConfig == null ? 0 : iconConfig.hashCode())) * 31;
        MaterialConfig materialConfig = this.materialConfig;
        int iHashCode3 = (iHashCode2 + (materialConfig == null ? 0 : materialConfig.hashCode())) * 31;
        String str = this.scaleMode;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        TextConfig textConfig = this.textConfig;
        return ((iHashCode4 + (textConfig != null ? textConfig.hashCode() : 0)) * 31) + this.totalLaunchTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomLoadingConfig(barConfig=");
        sb.append(this.barConfig);
        sb.append(", designHeight=");
        sb.append(this.designHeight);
        sb.append(", designWidth=");
        sb.append(this.designWidth);
        sb.append(", iconConfig=");
        sb.append(this.iconConfig);
        sb.append(", materialConfig=");
        sb.append(this.materialConfig);
        sb.append(", scaleMode=");
        sb.append(this.scaleMode);
        sb.append(", textConfig=");
        sb.append(this.textConfig);
        sb.append(", totalLaunchTime=");
        sb.append(this.totalLaunchTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BarConfig getBarConfig() {
        return this.barConfig;
    }

    public final int getDesignHeight() {
        return this.designHeight;
    }

    public final int getDesignWidth() {
        return this.designWidth;
    }

    public final IconConfig getIconConfig() {
        return this.iconConfig;
    }

    public final MaterialConfig getMaterialConfig() {
        return this.materialConfig;
    }

    public final String getScaleMode() {
        return this.scaleMode;
    }

    public final TextConfig getTextConfig() {
        return this.textConfig;
    }

    public final int getTotalLaunchTime() {
        return this.totalLaunchTime;
    }

    public CustomLoadingConfig(BarConfig barConfig, int i, int i2, IconConfig iconConfig, MaterialConfig materialConfig, String str, TextConfig textConfig, int i3) {
        this.barConfig = barConfig;
        this.designHeight = i;
        this.designWidth = i2;
        this.iconConfig = iconConfig;
        this.materialConfig = materialConfig;
        this.scaleMode = str;
        this.textConfig = textConfig;
        this.totalLaunchTime = i3;
    }
}
