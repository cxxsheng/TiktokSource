package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ProgressBar {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("corner_radius")
    public final int cornerRadius;

    @SerializedName("first_show_bubble_text")
    public final String firstShowBubbleText;

    @SerializedName("process_pause_bubble_text")
    public final String processPauseBubbleText;

    @SerializedName("rate_color")
    public final String rateColor;

    @SerializedName("rate_start_color")
    public final String rateStartColor;

    @SerializedName("vertical_width")
    public final int verticalWidth;

    public final ProgressBar copy(String str, String str2, String str3, int i, int i2, String str4, String str5) {
        return new ProgressBar(str, str2, str3, i, i2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressBar)) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) obj;
        return Intrinsics.areEqual(this.bgColor, progressBar.bgColor) && Intrinsics.areEqual(this.rateColor, progressBar.rateColor) && Intrinsics.areEqual(this.rateStartColor, progressBar.rateStartColor) && this.verticalWidth == progressBar.verticalWidth && this.cornerRadius == progressBar.cornerRadius && Intrinsics.areEqual(this.firstShowBubbleText, progressBar.firstShowBubbleText) && Intrinsics.areEqual(this.processPauseBubbleText, progressBar.processPauseBubbleText);
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rateColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rateStartColor;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.verticalWidth) * 31) + this.cornerRadius) * 31;
        String str4 = this.firstShowBubbleText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.processPauseBubbleText;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressBar(bgColor=");
        sb.append(this.bgColor);
        sb.append(", rateColor=");
        sb.append(this.rateColor);
        sb.append(", rateStartColor=");
        sb.append(this.rateStartColor);
        sb.append(", verticalWidth=");
        sb.append(this.verticalWidth);
        sb.append(", cornerRadius=");
        sb.append(this.cornerRadius);
        sb.append(", firstShowBubbleText=");
        sb.append(this.firstShowBubbleText);
        sb.append(", processPauseBubbleText=");
        sb.append(this.processPauseBubbleText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getFirstShowBubbleText() {
        return this.firstShowBubbleText;
    }

    public final String getProcessPauseBubbleText() {
        return this.processPauseBubbleText;
    }

    public final String getRateColor() {
        return this.rateColor;
    }

    public final String getRateStartColor() {
        return this.rateStartColor;
    }

    public final int getVerticalWidth() {
        return this.verticalWidth;
    }

    public ProgressBar() {
        this(null, null, null, 6, 6, null, null);
    }

    public ProgressBar(String str, String str2, String str3, int i, int i2, String str4, String str5) {
        this.bgColor = str;
        this.rateColor = str2;
        this.rateStartColor = str3;
        this.verticalWidth = i;
        this.cornerRadius = i2;
        this.firstShowBubbleText = str4;
        this.processPauseBubbleText = str5;
    }
}
