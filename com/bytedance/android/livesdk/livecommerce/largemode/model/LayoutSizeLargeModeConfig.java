package com.bytedance.android.livesdk.livecommerce.largemode.model;

import X.C0OJR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LayoutSizeLargeModeConfig implements Serializable {
    public static final C0OJR Companion = new Object() { // from class: X.0OJR
    };

    @SerializedName("type")
    public final String type;

    @SerializedName("value")
    public final float value;

    public final LayoutSizeLargeModeConfig copy(String str, float f) {
        return new LayoutSizeLargeModeConfig(str, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutSizeLargeModeConfig)) {
            return false;
        }
        LayoutSizeLargeModeConfig layoutSizeLargeModeConfig = (LayoutSizeLargeModeConfig) obj;
        return Intrinsics.areEqual(this.type, layoutSizeLargeModeConfig.type) && Float.compare(this.value, layoutSizeLargeModeConfig.value) == 0;
    }

    public int hashCode() {
        String str = this.type;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.value);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutSizeLargeModeConfig(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getType() {
        return this.type;
    }

    public final float getValue() {
        return this.value;
    }

    public LayoutSizeLargeModeConfig(String str, float f) {
        this.type = str;
        this.value = f;
    }
}
