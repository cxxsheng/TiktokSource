package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomButtonConfig implements Serializable {

    @SerializedName("client_scale")
    public final boolean clientScale;

    @SerializedName("font_scale")
    public final boolean fontScale;

    @SerializedName("font_scale_max_ratio")
    public final float fontScaleMaxRatio;

    @SerializedName("need_enlarged")
    public final Boolean needEnlarged;

    public final BottomButtonConfig copy(Boolean bool, boolean z, boolean z2, float f) {
        return new BottomButtonConfig(bool, z, z2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomButtonConfig)) {
            return false;
        }
        BottomButtonConfig bottomButtonConfig = (BottomButtonConfig) obj;
        return Intrinsics.areEqual(this.needEnlarged, bottomButtonConfig.needEnlarged) && this.clientScale == bottomButtonConfig.clientScale && this.fontScale == bottomButtonConfig.fontScale && Float.compare(this.fontScaleMaxRatio, bottomButtonConfig.fontScaleMaxRatio) == 0;
    }

    public int hashCode() {
        Boolean bool = this.needEnlarged;
        return ((((((bool == null ? 0 : bool.hashCode()) * 31) + (this.clientScale ? 1231 : 1237)) * 31) + (this.fontScale ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.fontScaleMaxRatio);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomButtonConfig(needEnlarged=");
        sb.append(this.needEnlarged);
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

    public final float getFontScaleMaxRatio() {
        return this.fontScaleMaxRatio;
    }

    public final Boolean getNeedEnlarged() {
        return this.needEnlarged;
    }

    public BottomButtonConfig() {
        this(null, false, false, 1.0f);
    }

    public BottomButtonConfig(Boolean bool, boolean z, boolean z2, float f) {
        this.needEnlarged = bool;
        this.clientScale = z;
        this.fontScale = z2;
        this.fontScaleMaxRatio = f;
    }
}
