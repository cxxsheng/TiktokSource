package com.ss.android.ugc.aweme.closefriends.widget.guide.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class CloseFriendsWidgetOptimizeConfig implements Serializable {

    @SerializedName("color_ring_click_times")
    public final int colorRingClickTimes;

    @SerializedName("consumer_close_widget_exit_days")
    public final long consumerCloseWidgetExitDays;

    @SerializedName("consumer_close_widget_guide_times")
    public final int consumerCloseWidgetGuideTimes;

    @SerializedName("consumer_total_can_show_times")
    public final int consumerTotalShowTimes;

    @SerializedName("publish_close_widget_exit_days")
    public final long publishCloseWidgetExitDays;

    @SerializedName("publish_close_widget_guide_times")
    public final int publishCloseWidgetGuideTimes;

    @SerializedName("publish_times")
    public final int publishTimes;

    @SerializedName("publish_total_can_show_times")
    public final int publishTotalShowTimes;

    @SerializedName("close_widget_frequency_days")
    public final long widgetFrequencyDays;

    @SerializedName("widget_red_dot_times")
    public final int widgetRedDotTimes;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.colorRingClickTimes), Integer.valueOf(this.publishTimes), Long.valueOf(this.widgetFrequencyDays), Integer.valueOf(this.consumerCloseWidgetGuideTimes), Long.valueOf(this.consumerCloseWidgetExitDays), Integer.valueOf(this.publishCloseWidgetGuideTimes), Long.valueOf(this.publishCloseWidgetExitDays), Integer.valueOf(this.consumerTotalShowTimes), Integer.valueOf(this.publishTotalShowTimes), Integer.valueOf(this.widgetRedDotTimes)};
    }

    public final CloseFriendsWidgetOptimizeConfig copy(int i, int i2, long j, int i3, long j2, int i4, long j3, int i5, int i6, int i7) {
        return new CloseFriendsWidgetOptimizeConfig(i, i2, j, i3, j2, i4, j3, i5, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloseFriendsWidgetOptimizeConfig) {
            return CheckNpe.checkEqual(((CloseFriendsWidgetOptimizeConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloseFriendsWidgetOptimizeConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getColorRingClickTimes() {
        return this.colorRingClickTimes;
    }

    public final long getConsumerCloseWidgetExitDays() {
        return this.consumerCloseWidgetExitDays;
    }

    public final int getConsumerCloseWidgetGuideTimes() {
        return this.consumerCloseWidgetGuideTimes;
    }

    public final int getConsumerTotalShowTimes() {
        return this.consumerTotalShowTimes;
    }

    public final long getPublishCloseWidgetExitDays() {
        return this.publishCloseWidgetExitDays;
    }

    public final int getPublishCloseWidgetGuideTimes() {
        return this.publishCloseWidgetGuideTimes;
    }

    public final int getPublishTimes() {
        return this.publishTimes;
    }

    public final int getPublishTotalShowTimes() {
        return this.publishTotalShowTimes;
    }

    public final long getWidgetFrequencyDays() {
        return this.widgetFrequencyDays;
    }

    public final int getWidgetRedDotTimes() {
        return this.widgetRedDotTimes;
    }

    public CloseFriendsWidgetOptimizeConfig() {
        this(3, 2, 2L, 2, 5L, 2, 5L, 5, 5, 1);
    }

    public CloseFriendsWidgetOptimizeConfig(int i, int i2, long j, int i3, long j2, int i4, long j3, int i5, int i6, int i7) {
        this.colorRingClickTimes = i;
        this.publishTimes = i2;
        this.widgetFrequencyDays = j;
        this.consumerCloseWidgetGuideTimes = i3;
        this.consumerCloseWidgetExitDays = j2;
        this.publishCloseWidgetGuideTimes = i4;
        this.publishCloseWidgetExitDays = j3;
        this.consumerTotalShowTimes = i5;
        this.publishTotalShowTimes = i6;
        this.widgetRedDotTimes = i7;
    }
}
