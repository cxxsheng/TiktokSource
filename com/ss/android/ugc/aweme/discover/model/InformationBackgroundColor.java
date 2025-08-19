package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class InformationBackgroundColor implements Serializable {

    @SerializedName("bg_type")
    public final String bgType;

    @SerializedName("gradient_color")
    public final ThemeGradientColor gradientColor;

    public final InformationBackgroundColor copy(String str, ThemeGradientColor themeGradientColor) {
        return new InformationBackgroundColor(str, themeGradientColor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InformationBackgroundColor)) {
            return false;
        }
        InformationBackgroundColor informationBackgroundColor = (InformationBackgroundColor) obj;
        return Intrinsics.areEqual(this.bgType, informationBackgroundColor.bgType) && Intrinsics.areEqual(this.gradientColor, informationBackgroundColor.gradientColor);
    }

    public int hashCode() {
        String str = this.bgType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ThemeGradientColor themeGradientColor = this.gradientColor;
        return iHashCode + (themeGradientColor != null ? themeGradientColor.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InformationBackgroundColor(bgType=");
        sb.append(this.bgType);
        sb.append(", gradientColor=");
        sb.append(this.gradientColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgType() {
        return this.bgType;
    }

    public final ThemeGradientColor getGradientColor() {
        return this.gradientColor;
    }

    public InformationBackgroundColor() {
        this(null, null);
    }

    public InformationBackgroundColor(String str, ThemeGradientColor themeGradientColor) {
        this.bgType = str;
        this.gradientColor = themeGradientColor;
    }
}
