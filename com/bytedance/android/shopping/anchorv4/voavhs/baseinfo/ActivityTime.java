package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActivityTime implements Serializable {

    @SerializedName("activity_desc")
    public final TextElement activityDesc;

    @SerializedName("count_down_text_bg_color")
    public final String countDownTextBgColor;

    @SerializedName("count_down_text_style")
    public final FontStyle countDownTextStyle;

    @SerializedName("interval_time")
    public final long countdownInterval;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("pre_start_time")
    public final long preStartTime;

    @SerializedName("rest_begin_time")
    public final long restBeginTime;

    @SerializedName("rest_end_time")
    public final long restEndTime;

    @SerializedName("server_time")
    public final long serverTime;

    @SerializedName("start_time")
    public final long startTime;

    public final ActivityTime copy(long j, long j2, long j3, long j4, long j5, long j6, TextElement textElement, long j7, String str, FontStyle fontStyle) {
        return new ActivityTime(j, j2, j3, j4, j5, j6, textElement, j7, str, fontStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTime)) {
            return false;
        }
        ActivityTime activityTime = (ActivityTime) obj;
        return this.serverTime == activityTime.serverTime && this.startTime == activityTime.startTime && this.endTime == activityTime.endTime && this.preStartTime == activityTime.preStartTime && this.restBeginTime == activityTime.restBeginTime && this.restEndTime == activityTime.restEndTime && Intrinsics.areEqual(this.activityDesc, activityTime.activityDesc) && this.countdownInterval == activityTime.countdownInterval && Intrinsics.areEqual(this.countDownTextBgColor, activityTime.countDownTextBgColor) && Intrinsics.areEqual(this.countDownTextStyle, activityTime.countDownTextStyle);
    }

    public int hashCode() {
        long j = this.serverTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.startTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.endTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.preStartTime;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.restBeginTime;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.restEndTime;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        TextElement textElement = this.activityDesc;
        int iHashCode = textElement == null ? 0 : textElement.hashCode();
        long j7 = this.countdownInterval;
        int i7 = (((i6 + iHashCode) * 31) + ((int) ((j7 >>> 32) ^ j7))) * 31;
        String str = this.countDownTextBgColor;
        int iHashCode2 = (i7 + (str == null ? 0 : str.hashCode())) * 31;
        FontStyle fontStyle = this.countDownTextStyle;
        return iHashCode2 + (fontStyle != null ? fontStyle.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTime(serverTime=");
        sb.append(this.serverTime);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", preStartTime=");
        sb.append(this.preStartTime);
        sb.append(", restBeginTime=");
        sb.append(this.restBeginTime);
        sb.append(", restEndTime=");
        sb.append(this.restEndTime);
        sb.append(", activityDesc=");
        sb.append(this.activityDesc);
        sb.append(", countdownInterval=");
        sb.append(this.countdownInterval);
        sb.append(", countDownTextBgColor=");
        sb.append(this.countDownTextBgColor);
        sb.append(", countDownTextStyle=");
        sb.append(this.countDownTextStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextElement getActivityDesc() {
        return this.activityDesc;
    }

    public final String getCountDownTextBgColor() {
        return this.countDownTextBgColor;
    }

    public final FontStyle getCountDownTextStyle() {
        return this.countDownTextStyle;
    }

    public final long getCountdownInterval() {
        return this.countdownInterval;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getPreStartTime() {
        return this.preStartTime;
    }

    public final long getRestBeginTime() {
        return this.restBeginTime;
    }

    public final long getRestEndTime() {
        return this.restEndTime;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public ActivityTime() {
        this(0L, 0L, 0L, 0L, 0L, 0L, null, 1000L, null, null);
    }

    public ActivityTime(long j, long j2, long j3, long j4, long j5, long j6, TextElement textElement, long j7, String str, FontStyle fontStyle) {
        this.serverTime = j;
        this.startTime = j2;
        this.endTime = j3;
        this.preStartTime = j4;
        this.restBeginTime = j5;
        this.restEndTime = j6;
        this.activityDesc = textElement;
        this.countdownInterval = j7;
        this.countDownTextBgColor = str;
        this.countDownTextStyle = fontStyle;
    }
}
