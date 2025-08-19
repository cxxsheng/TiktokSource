package com.ss.android.ugc.aweme.homepage.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BubbleNoticeSettings {

    @SerializedName("bubble_notice_interval_seconds_diff_type")
    public final Integer diffTypeFrequency;

    @SerializedName("notice_bubble_display_duration_seconds")
    public final Integer noticeBubbleDisplayDurationSeconds;

    @SerializedName("bubble_notice_interval_seconds_same_type")
    public final Integer sameTypeFrequency;

    @SerializedName("show_notice_bubble")
    public final Integer showNoticeBubble;

    public final BubbleNoticeSettings copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new BubbleNoticeSettings(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleNoticeSettings)) {
            return false;
        }
        BubbleNoticeSettings bubbleNoticeSettings = (BubbleNoticeSettings) obj;
        return Intrinsics.areEqual(this.sameTypeFrequency, bubbleNoticeSettings.sameTypeFrequency) && Intrinsics.areEqual(this.diffTypeFrequency, bubbleNoticeSettings.diffTypeFrequency) && Intrinsics.areEqual(this.showNoticeBubble, bubbleNoticeSettings.showNoticeBubble) && Intrinsics.areEqual(this.noticeBubbleDisplayDurationSeconds, bubbleNoticeSettings.noticeBubbleDisplayDurationSeconds);
    }

    public int hashCode() {
        Integer num = this.sameTypeFrequency;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.diffTypeFrequency;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.showNoticeBubble;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.noticeBubbleDisplayDurationSeconds;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleNoticeSettings(sameTypeFrequency=");
        sb.append(this.sameTypeFrequency);
        sb.append(", diffTypeFrequency=");
        sb.append(this.diffTypeFrequency);
        sb.append(", showNoticeBubble=");
        sb.append(this.showNoticeBubble);
        sb.append(", noticeBubbleDisplayDurationSeconds=");
        sb.append(this.noticeBubbleDisplayDurationSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDiffTypeFrequency() {
        return this.diffTypeFrequency;
    }

    public final Integer getNoticeBubbleDisplayDurationSeconds() {
        return this.noticeBubbleDisplayDurationSeconds;
    }

    public final Integer getSameTypeFrequency() {
        return this.sameTypeFrequency;
    }

    public final Integer getShowNoticeBubble() {
        return this.showNoticeBubble;
    }

    public BubbleNoticeSettings() {
        this(null, null, null, null);
    }

    public BubbleNoticeSettings(Integer num, Integer num2, Integer num3, Integer num4) {
        this.sameTypeFrequency = num;
        this.diffTypeFrequency = num2;
        this.showNoticeBubble = num3;
        this.noticeBubbleDisplayDurationSeconds = num4;
    }
}
