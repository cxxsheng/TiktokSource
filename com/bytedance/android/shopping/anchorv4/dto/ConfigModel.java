package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ConfigModel implements Serializable {

    @SerializedName("anchor_container")
    public final String anchorContainer;

    @SerializedName("client_scale")
    public final boolean clientScale;

    @SerializedName("font_scale")
    public final boolean fontScale;

    @SerializedName("font_scale_max_ratio")
    public final Float fontScaleMaxRatio;

    @SerializedName("show_depends_on")
    public final String showDependsOn;

    public final ConfigModel copy(boolean z, boolean z2, Float f, String str, String str2) {
        return new ConfigModel(z, z2, f, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigModel)) {
            return false;
        }
        ConfigModel configModel = (ConfigModel) obj;
        return this.clientScale == configModel.clientScale && this.fontScale == configModel.fontScale && Intrinsics.areEqual((Object) this.fontScaleMaxRatio, (Object) configModel.fontScaleMaxRatio) && Intrinsics.areEqual(this.anchorContainer, configModel.anchorContainer) && Intrinsics.areEqual(this.showDependsOn, configModel.showDependsOn);
    }

    public int hashCode() {
        int i = (((this.clientScale ? 1231 : 1237) * 31) + (this.fontScale ? 1231 : 1237)) * 31;
        Float f = this.fontScaleMaxRatio;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.anchorContainer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.showDependsOn;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigModel(clientScale=");
        sb.append(this.clientScale);
        sb.append(", fontScale=");
        sb.append(this.fontScale);
        sb.append(", fontScaleMaxRatio=");
        sb.append(this.fontScaleMaxRatio);
        sb.append(", anchorContainer=");
        sb.append(this.anchorContainer);
        sb.append(", showDependsOn=");
        sb.append(this.showDependsOn);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorContainer() {
        return this.anchorContainer;
    }

    public final boolean getClientScale() {
        return this.clientScale;
    }

    public final boolean getFontScale() {
        return this.fontScale;
    }

    public final Float getFontScaleMaxRatio() {
        return this.fontScaleMaxRatio;
    }

    public final String getShowDependsOn() {
        return this.showDependsOn;
    }

    public ConfigModel() {
        this(false, false, null, null, null);
    }

    public ConfigModel(boolean z, boolean z2, Float f, String str, String str2) {
        this.clientScale = z;
        this.fontScale = z2;
        this.fontScaleMaxRatio = f;
        this.anchorContainer = str;
        this.showDependsOn = str2;
    }
}
