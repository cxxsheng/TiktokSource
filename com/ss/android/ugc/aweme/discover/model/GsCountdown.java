package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsCountdown implements Serializable {

    @SerializedName("background_gradient_color")
    public final GradientStruct backgroundGradientColor;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("prefix_text")
    public final String prefixText;

    @SerializedName("text_color")
    public String textColor;

    public final GsCountdown copy(String str, Long l, String str2, GradientStruct gradientStruct) {
        return new GsCountdown(str, l, str2, gradientStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsCountdown)) {
            return false;
        }
        GsCountdown gsCountdown = (GsCountdown) obj;
        return Intrinsics.areEqual(this.prefixText, gsCountdown.prefixText) && Intrinsics.areEqual(this.endTime, gsCountdown.endTime) && Intrinsics.areEqual(this.textColor, gsCountdown.textColor) && Intrinsics.areEqual(this.backgroundGradientColor, gsCountdown.backgroundGradientColor);
    }

    public int hashCode() {
        String str = this.prefixText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.endTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GradientStruct gradientStruct = this.backgroundGradientColor;
        return iHashCode3 + (gradientStruct != null ? gradientStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsCountdown(prefixText=");
        sb.append(this.prefixText);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", backgroundGradientColor=");
        sb.append(this.backgroundGradientColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GradientStruct getBackgroundGradientColor() {
        return this.backgroundGradientColor;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getPrefixText() {
        return this.prefixText;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public GsCountdown() {
        this(null, null, null, null);
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public GsCountdown(String str, Long l, String str2, GradientStruct gradientStruct) {
        this.prefixText = str;
        this.endTime = l;
        this.textColor = str2;
        this.backgroundGradientColor = gradientStruct;
    }
}
