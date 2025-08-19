package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Countdown {

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("first_show_bubble_text")
    public final String firstShowBubbleText;

    @SerializedName("start_time")
    public final long startTime;

    @SerializedName("text_color")
    public final String textColor;

    public final Countdown copy(long j, long j2, String str, String str2) {
        return new Countdown(j, j2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Countdown)) {
            return false;
        }
        Countdown countdown = (Countdown) obj;
        return this.startTime == countdown.startTime && this.endTime == countdown.endTime && Intrinsics.areEqual(this.textColor, countdown.textColor) && Intrinsics.areEqual(this.firstShowBubbleText, countdown.firstShowBubbleText);
    }

    public int hashCode() {
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.endTime;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.textColor;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstShowBubbleText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Countdown(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", firstShowBubbleText=");
        sb.append(this.firstShowBubbleText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getFirstShowBubbleText() {
        return this.firstShowBubbleText;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public Countdown(long j, long j2, String str, String str2) {
        this.startTime = j;
        this.endTime = j2;
        this.textColor = str;
        this.firstShowBubbleText = str2;
    }
}
