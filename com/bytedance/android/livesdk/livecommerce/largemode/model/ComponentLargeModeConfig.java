package com.bytedance.android.livesdk.livecommerce.largemode.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ComponentLargeModeConfig implements Serializable {

    @SerializedName("component_name")
    public final String componentName;

    @SerializedName("layout")
    public final LayoutLargeModeConfig layoutConfig;

    @SerializedName("text")
    public final TextLargeModeConfig textConfig;

    public final ComponentLargeModeConfig copy(String str, LayoutLargeModeConfig layoutLargeModeConfig, TextLargeModeConfig textLargeModeConfig) {
        return new ComponentLargeModeConfig(str, layoutLargeModeConfig, textLargeModeConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentLargeModeConfig)) {
            return false;
        }
        ComponentLargeModeConfig componentLargeModeConfig = (ComponentLargeModeConfig) obj;
        return Intrinsics.areEqual(this.componentName, componentLargeModeConfig.componentName) && Intrinsics.areEqual(this.layoutConfig, componentLargeModeConfig.layoutConfig) && Intrinsics.areEqual(this.textConfig, componentLargeModeConfig.textConfig);
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LayoutLargeModeConfig layoutLargeModeConfig = this.layoutConfig;
        int iHashCode2 = (iHashCode + (layoutLargeModeConfig == null ? 0 : layoutLargeModeConfig.hashCode())) * 31;
        TextLargeModeConfig textLargeModeConfig = this.textConfig;
        return iHashCode2 + (textLargeModeConfig != null ? textLargeModeConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentLargeModeConfig(componentName=");
        sb.append(this.componentName);
        sb.append(", layoutConfig=");
        sb.append(this.layoutConfig);
        sb.append(", textConfig=");
        sb.append(this.textConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final LayoutLargeModeConfig getLayoutConfig() {
        return this.layoutConfig;
    }

    public final TextLargeModeConfig getTextConfig() {
        return this.textConfig;
    }

    public ComponentLargeModeConfig(String str, LayoutLargeModeConfig layoutLargeModeConfig, TextLargeModeConfig textLargeModeConfig) {
        this.componentName = str;
        this.layoutConfig = layoutLargeModeConfig;
        this.textConfig = textLargeModeConfig;
    }
}
