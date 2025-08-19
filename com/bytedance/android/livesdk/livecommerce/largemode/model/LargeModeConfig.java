package com.bytedance.android.livesdk.livecommerce.largemode.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LargeModeConfig implements Serializable {

    @SerializedName("big_font_level")
    public final String bigFontLevel;

    @SerializedName("big_font_scale")
    public final String bigFontScale;

    @SerializedName("component_name")
    public final String componentName;

    @SerializedName("config_name")
    public final String configName;

    @SerializedName("data")
    public final List<ComponentLargeModeConfig> data;

    public final LargeModeConfig copy(String str, String str2, String str3, String str4, List<ComponentLargeModeConfig> list) {
        return new LargeModeConfig(str, str2, str3, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LargeModeConfig)) {
            return false;
        }
        LargeModeConfig largeModeConfig = (LargeModeConfig) obj;
        return Intrinsics.areEqual(this.configName, largeModeConfig.configName) && Intrinsics.areEqual(this.componentName, largeModeConfig.componentName) && Intrinsics.areEqual(this.bigFontLevel, largeModeConfig.bigFontLevel) && Intrinsics.areEqual(this.bigFontScale, largeModeConfig.bigFontScale) && Intrinsics.areEqual(this.data, largeModeConfig.data);
    }

    public int hashCode() {
        String str = this.configName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bigFontLevel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bigFontScale;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<ComponentLargeModeConfig> list = this.data;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LargeModeConfig(configName=");
        sb.append(this.configName);
        sb.append(", componentName=");
        sb.append(this.componentName);
        sb.append(", bigFontLevel=");
        sb.append(this.bigFontLevel);
        sb.append(", bigFontScale=");
        sb.append(this.bigFontScale);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBigFontLevel() {
        return this.bigFontLevel;
    }

    public final String getBigFontScale() {
        return this.bigFontScale;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getConfigName() {
        return this.configName;
    }

    public final List<ComponentLargeModeConfig> getData() {
        return this.data;
    }

    public LargeModeConfig(String str, String str2, String str3, String str4, List<ComponentLargeModeConfig> list) {
        this.configName = str;
        this.componentName = str2;
        this.bigFontLevel = str3;
        this.bigFontScale = str4;
        this.data = list;
    }
}
