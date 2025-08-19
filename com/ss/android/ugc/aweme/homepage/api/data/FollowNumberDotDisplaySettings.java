package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FollowNumberDotDisplaySettings {

    @SerializedName("bubble_notice_settings")
    public BubbleNoticeSettings bubbleNoticeSettings;

    @SerializedName("number_dot_display_times")
    public int numberDotDisplayTimes;

    @SerializedName("number_dot_downgrade_to_dot_seconds")
    public int numberDotDowngradeTime;

    @SerializedName("number_dot_value_max")
    public int numberDotValueMax;

    @SerializedName("show_number_dot")
    public Integer showNumberDot;

    public final FollowNumberDotDisplaySettings copy(int i, int i2, int i3, Integer num, BubbleNoticeSettings bubbleNoticeSettings) {
        return new FollowNumberDotDisplaySettings(i, i2, i3, num, bubbleNoticeSettings);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowNumberDotDisplaySettings)) {
            return false;
        }
        FollowNumberDotDisplaySettings followNumberDotDisplaySettings = (FollowNumberDotDisplaySettings) obj;
        return this.numberDotDowngradeTime == followNumberDotDisplaySettings.numberDotDowngradeTime && this.numberDotDisplayTimes == followNumberDotDisplaySettings.numberDotDisplayTimes && this.numberDotValueMax == followNumberDotDisplaySettings.numberDotValueMax && Intrinsics.areEqual(this.showNumberDot, followNumberDotDisplaySettings.showNumberDot) && Intrinsics.areEqual(this.bubbleNoticeSettings, followNumberDotDisplaySettings.bubbleNoticeSettings);
    }

    public int hashCode() {
        int i = ((((this.numberDotDowngradeTime * 31) + this.numberDotDisplayTimes) * 31) + this.numberDotValueMax) * 31;
        Integer num = this.showNumberDot;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        BubbleNoticeSettings bubbleNoticeSettings = this.bubbleNoticeSettings;
        return iHashCode + (bubbleNoticeSettings != null ? bubbleNoticeSettings.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowNumberDotDisplaySettings(numberDotDowngradeTime=");
        sb.append(this.numberDotDowngradeTime);
        sb.append(", numberDotDisplayTimes=");
        sb.append(this.numberDotDisplayTimes);
        sb.append(", numberDotValueMax=");
        sb.append(this.numberDotValueMax);
        sb.append(", showNumberDot=");
        sb.append(this.showNumberDot);
        sb.append(", bubbleNoticeSettings=");
        sb.append(this.bubbleNoticeSettings);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BubbleNoticeSettings getBubbleNoticeSettings() {
        return this.bubbleNoticeSettings;
    }

    public final int getNumberDotDisplayTimes() {
        return this.numberDotDisplayTimes;
    }

    public final int getNumberDotDowngradeTime() {
        return this.numberDotDowngradeTime;
    }

    public final int getNumberDotValueMax() {
        return this.numberDotValueMax;
    }

    public final Integer getShowNumberDot() {
        return this.showNumberDot;
    }

    public FollowNumberDotDisplaySettings() {
        this(0, 0, 99, null, null);
    }

    public final void setBubbleNoticeSettings(BubbleNoticeSettings bubbleNoticeSettings) {
        this.bubbleNoticeSettings = bubbleNoticeSettings;
    }

    public final void setNumberDotDisplayTimes(int i) {
        this.numberDotDisplayTimes = i;
    }

    public final void setNumberDotDowngradeTime(int i) {
        this.numberDotDowngradeTime = i;
    }

    public final void setNumberDotValueMax(int i) {
        this.numberDotValueMax = i;
    }

    public final void setShowNumberDot(Integer num) {
        this.showNumberDot = num;
    }

    public FollowNumberDotDisplaySettings(int i, int i2, int i3, Integer num, BubbleNoticeSettings bubbleNoticeSettings) {
        this.numberDotDowngradeTime = i;
        this.numberDotDisplayTimes = i2;
        this.numberDotValueMax = i3;
        this.showNumberDot = num;
        this.bubbleNoticeSettings = bubbleNoticeSettings;
    }
}
