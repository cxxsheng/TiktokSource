package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ConfigMode implements Serializable {

    @SerializedName("client_scale")
    public final boolean clientScale;

    @SerializedName("font_scale")
    public final boolean fontScale;

    @SerializedName("font_scale_max_ratio")
    public final Float fontScaleMaxRatio;

    @SerializedName("hide_full_mode")
    public final Boolean hideFullMode;

    @SerializedName("hide_half_mode")
    public final Boolean hideHalfMode;

    public final ConfigMode copy(Boolean bool, Boolean bool2, boolean z, boolean z2, Float f) {
        return new ConfigMode(bool, bool2, z, z2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigMode)) {
            return false;
        }
        ConfigMode configMode = (ConfigMode) obj;
        return Intrinsics.areEqual(this.hideFullMode, configMode.hideFullMode) && Intrinsics.areEqual(this.hideHalfMode, configMode.hideHalfMode) && this.clientScale == configMode.clientScale && this.fontScale == configMode.fontScale && Intrinsics.areEqual((Object) this.fontScaleMaxRatio, (Object) configMode.fontScaleMaxRatio);
    }

    public int hashCode() {
        Boolean bool = this.hideFullMode;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.hideHalfMode;
        int iHashCode2 = (((((iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (this.clientScale ? 1231 : 1237)) * 31) + (this.fontScale ? 1231 : 1237)) * 31;
        Float f = this.fontScaleMaxRatio;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigMode(hideFullMode=");
        sb.append(this.hideFullMode);
        sb.append(", hideHalfMode=");
        sb.append(this.hideHalfMode);
        sb.append(", clientScale=");
        sb.append(this.clientScale);
        sb.append(", fontScale=");
        sb.append(this.fontScale);
        sb.append(", fontScaleMaxRatio=");
        sb.append(this.fontScaleMaxRatio);
        sb.append(')');
        return StringBuilderCache.release(sb);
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

    public final Boolean getHideFullMode() {
        return this.hideFullMode;
    }

    public final Boolean getHideHalfMode() {
        return this.hideHalfMode;
    }

    public ConfigMode() {
        this(Boolean.FALSE, Boolean.FALSE, false, false, null);
    }

    public ConfigMode(Boolean bool, Boolean bool2, boolean z, boolean z2, Float f) {
        this.hideFullMode = bool;
        this.hideHalfMode = bool2;
        this.clientScale = z;
        this.fontScale = z2;
        this.fontScaleMaxRatio = f;
    }
}
