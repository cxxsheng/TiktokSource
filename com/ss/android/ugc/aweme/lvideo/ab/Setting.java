package com.ss.android.ugc.aweme.lvideo.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Setting {

    @SerializedName("cover_preload_count")
    public final Integer coverPreloadCount;

    @SerializedName("filter_preload_count")
    public final Integer filterPreloadCount;

    @SerializedName("hot_preload_count")
    public final Integer hotPreloadCount;

    @SerializedName("toggle_feed_preload")
    public final Integer toggleFeedPreload;

    @SerializedName("video_preload_count")
    public final Integer videoPreloadCount;

    @SerializedName("video_preload_size")
    public final Long videoPreloadSize;

    public final Setting copy(Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5) {
        return new Setting(num, num2, num3, l, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Setting)) {
            return false;
        }
        Setting setting = (Setting) obj;
        return Intrinsics.areEqual(this.videoPreloadCount, setting.videoPreloadCount) && Intrinsics.areEqual(this.coverPreloadCount, setting.coverPreloadCount) && Intrinsics.areEqual(this.toggleFeedPreload, setting.toggleFeedPreload) && Intrinsics.areEqual(this.videoPreloadSize, setting.videoPreloadSize) && Intrinsics.areEqual(this.hotPreloadCount, setting.hotPreloadCount) && Intrinsics.areEqual(this.filterPreloadCount, setting.filterPreloadCount);
    }

    public int hashCode() {
        Integer num = this.videoPreloadCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.coverPreloadCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.toggleFeedPreload;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l = this.videoPreloadSize;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num4 = this.hotPreloadCount;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.filterPreloadCount;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Setting(videoPreloadCount=");
        sb.append(this.videoPreloadCount);
        sb.append(", coverPreloadCount=");
        sb.append(this.coverPreloadCount);
        sb.append(", toggleFeedPreload=");
        sb.append(this.toggleFeedPreload);
        sb.append(", videoPreloadSize=");
        sb.append(this.videoPreloadSize);
        sb.append(", hotPreloadCount=");
        sb.append(this.hotPreloadCount);
        sb.append(", filterPreloadCount=");
        sb.append(this.filterPreloadCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCoverPreloadCount() {
        return this.coverPreloadCount;
    }

    public final Integer getFilterPreloadCount() {
        return this.filterPreloadCount;
    }

    public final Integer getHotPreloadCount() {
        return this.hotPreloadCount;
    }

    public final Integer getToggleFeedPreload() {
        return this.toggleFeedPreload;
    }

    public final Integer getVideoPreloadCount() {
        return this.videoPreloadCount;
    }

    public final Long getVideoPreloadSize() {
        return this.videoPreloadSize;
    }

    public Setting() {
        this(null, null, null, null, null, null);
    }

    public Setting(Integer num, Integer num2, Integer num3, Long l, Integer num4, Integer num5) {
        this.videoPreloadCount = num;
        this.coverPreloadCount = num2;
        this.toggleFeedPreload = num3;
        this.videoPreloadSize = l;
        this.hotPreloadCount = num4;
        this.filterPreloadCount = num5;
    }
}
