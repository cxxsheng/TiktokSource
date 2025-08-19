package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ThemeGradientColor implements Serializable {

    @SerializedName("dark")
    public final GradientColor dark;

    @SerializedName("light")
    public final GradientColor light;

    public final ThemeGradientColor copy(GradientColor gradientColor, GradientColor gradientColor2) {
        return new ThemeGradientColor(gradientColor, gradientColor2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeGradientColor)) {
            return false;
        }
        ThemeGradientColor themeGradientColor = (ThemeGradientColor) obj;
        return Intrinsics.areEqual(this.light, themeGradientColor.light) && Intrinsics.areEqual(this.dark, themeGradientColor.dark);
    }

    public int hashCode() {
        GradientColor gradientColor = this.light;
        int iHashCode = (gradientColor == null ? 0 : gradientColor.hashCode()) * 31;
        GradientColor gradientColor2 = this.dark;
        return iHashCode + (gradientColor2 != null ? gradientColor2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemeGradientColor(light=");
        sb.append(this.light);
        sb.append(", dark=");
        sb.append(this.dark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GradientColor getDark() {
        return this.dark;
    }

    public final GradientColor getLight() {
        return this.light;
    }

    public ThemeGradientColor() {
        this(null, null);
    }

    public ThemeGradientColor(GradientColor gradientColor, GradientColor gradientColor2) {
        this.light = gradientColor;
        this.dark = gradientColor2;
    }
}
