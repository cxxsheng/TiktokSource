package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import X.C1GMU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BackgroundConfig implements Serializable {
    public static final C1GMU Companion = new Object() { // from class: X.1GMU
    };

    @SerializedName("end_color")
    public final String endColor;

    @SerializedName("gradient_height")
    public final int gradientHeight;

    @SerializedName("position_color")
    public final String positionColor;

    @SerializedName("start_color")
    public final String startColor;

    @SerializedName("start_height")
    public final int startHeight;

    public final BackgroundConfig copy(String str, int i, String str2, int i2, String str3) {
        return new BackgroundConfig(str, i, str2, i2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundConfig)) {
            return false;
        }
        BackgroundConfig backgroundConfig = (BackgroundConfig) obj;
        return Intrinsics.areEqual(this.startColor, backgroundConfig.startColor) && this.startHeight == backgroundConfig.startHeight && Intrinsics.areEqual(this.endColor, backgroundConfig.endColor) && this.gradientHeight == backgroundConfig.gradientHeight && Intrinsics.areEqual(this.positionColor, backgroundConfig.positionColor);
    }

    public int hashCode() {
        String str = this.startColor;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.startHeight) * 31;
        String str2 = this.endColor;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.gradientHeight) * 31;
        String str3 = this.positionColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundConfig(startColor=");
        sb.append(this.startColor);
        sb.append(", startHeight=");
        sb.append(this.startHeight);
        sb.append(", endColor=");
        sb.append(this.endColor);
        sb.append(", gradientHeight=");
        sb.append(this.gradientHeight);
        sb.append(", positionColor=");
        sb.append(this.positionColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final int getGradientHeight() {
        return this.gradientHeight;
    }

    public final String getPositionColor() {
        return this.positionColor;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public final int getStartHeight() {
        return this.startHeight;
    }

    public BackgroundConfig() {
        this(null, -1, null, 0, null);
    }

    public BackgroundConfig(String str, int i, String str2, int i2, String str3) {
        this.startColor = str;
        this.startHeight = i;
        this.endColor = str2;
        this.gradientHeight = i2;
        this.positionColor = str3;
    }
}
