package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FollowLiveLabelDisplaySettings {

    @SerializedName("bubble_notice_settings")
    public BubbleNoticeSettings bubbleNoticeSettings;

    @SerializedName("live_label_display_interval_seconds")
    public final Integer liveLabelDisplayIntervalSeconds;

    @SerializedName("live_label_display_times")
    public final Integer liveLabelDisplayTimes;

    @SerializedName("live_label_downgrade_seconds")
    public final Integer liveLabelDowngradeSeconds;

    @SerializedName("show_live_label")
    public final Integer showLiveLabel;

    public final FollowLiveLabelDisplaySettings copy(Integer num, Integer num2, Integer num3, Integer num4, BubbleNoticeSettings bubbleNoticeSettings) {
        return new FollowLiveLabelDisplaySettings(num, num2, num3, num4, bubbleNoticeSettings);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowLiveLabelDisplaySettings)) {
            return false;
        }
        FollowLiveLabelDisplaySettings followLiveLabelDisplaySettings = (FollowLiveLabelDisplaySettings) obj;
        return Intrinsics.areEqual(this.showLiveLabel, followLiveLabelDisplaySettings.showLiveLabel) && Intrinsics.areEqual(this.liveLabelDisplayTimes, followLiveLabelDisplaySettings.liveLabelDisplayTimes) && Intrinsics.areEqual(this.liveLabelDowngradeSeconds, followLiveLabelDisplaySettings.liveLabelDowngradeSeconds) && Intrinsics.areEqual(this.liveLabelDisplayIntervalSeconds, followLiveLabelDisplaySettings.liveLabelDisplayIntervalSeconds) && Intrinsics.areEqual(this.bubbleNoticeSettings, followLiveLabelDisplaySettings.bubbleNoticeSettings);
    }

    public int hashCode() {
        Integer num = this.showLiveLabel;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.liveLabelDisplayTimes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.liveLabelDowngradeSeconds;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.liveLabelDisplayIntervalSeconds;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        BubbleNoticeSettings bubbleNoticeSettings = this.bubbleNoticeSettings;
        return iHashCode4 + (bubbleNoticeSettings != null ? bubbleNoticeSettings.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowLiveLabelDisplaySettings(showLiveLabel=");
        sb.append(this.showLiveLabel);
        sb.append(", liveLabelDisplayTimes=");
        sb.append(this.liveLabelDisplayTimes);
        sb.append(", liveLabelDowngradeSeconds=");
        sb.append(this.liveLabelDowngradeSeconds);
        sb.append(", liveLabelDisplayIntervalSeconds=");
        sb.append(this.liveLabelDisplayIntervalSeconds);
        sb.append(", bubbleNoticeSettings=");
        sb.append(this.bubbleNoticeSettings);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BubbleNoticeSettings getBubbleNoticeSettings() {
        return this.bubbleNoticeSettings;
    }

    public final Integer getLiveLabelDisplayIntervalSeconds() {
        return this.liveLabelDisplayIntervalSeconds;
    }

    public final Integer getLiveLabelDisplayTimes() {
        return this.liveLabelDisplayTimes;
    }

    public final Integer getLiveLabelDowngradeSeconds() {
        return this.liveLabelDowngradeSeconds;
    }

    public final Integer getShowLiveLabel() {
        return this.showLiveLabel;
    }

    public FollowLiveLabelDisplaySettings() {
        this(null, null, null, null, null);
    }

    public final void setBubbleNoticeSettings(BubbleNoticeSettings bubbleNoticeSettings) {
        this.bubbleNoticeSettings = bubbleNoticeSettings;
    }

    public FollowLiveLabelDisplaySettings(Integer num, Integer num2, Integer num3, Integer num4, BubbleNoticeSettings bubbleNoticeSettings) {
        this.showLiveLabel = num;
        this.liveLabelDisplayTimes = num2;
        this.liveLabelDowngradeSeconds = num3;
        this.liveLabelDisplayIntervalSeconds = num4;
        this.bubbleNoticeSettings = bubbleNoticeSettings;
    }
}
