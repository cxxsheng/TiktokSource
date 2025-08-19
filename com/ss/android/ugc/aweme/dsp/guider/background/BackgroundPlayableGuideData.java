package com.ss.android.ugc.aweme.dsp.guider.background;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BackgroundPlayableGuideData {
    public Boolean hasBackgroundPlayed;
    public Long lastShowTime;
    public Integer showTimes;

    public final BackgroundPlayableGuideData copy(Integer num, Long l, Boolean bool) {
        return new BackgroundPlayableGuideData(num, l, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundPlayableGuideData)) {
            return false;
        }
        BackgroundPlayableGuideData backgroundPlayableGuideData = (BackgroundPlayableGuideData) obj;
        return Intrinsics.areEqual(this.showTimes, backgroundPlayableGuideData.showTimes) && Intrinsics.areEqual(this.lastShowTime, backgroundPlayableGuideData.lastShowTime) && Intrinsics.areEqual(this.hasBackgroundPlayed, backgroundPlayableGuideData.hasBackgroundPlayed);
    }

    public int hashCode() {
        Integer num = this.showTimes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.lastShowTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.hasBackgroundPlayed;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundPlayableGuideData(showTimes=");
        sb.append(this.showTimes);
        sb.append(", lastShowTime=");
        sb.append(this.lastShowTime);
        sb.append(", hasBackgroundPlayed=");
        sb.append(this.hasBackgroundPlayed);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getHasBackgroundPlayed() {
        return this.hasBackgroundPlayed;
    }

    public final Long getLastShowTime() {
        return this.lastShowTime;
    }

    public final Integer getShowTimes() {
        return this.showTimes;
    }

    public BackgroundPlayableGuideData() {
        this(0, 0L, Boolean.FALSE);
    }

    public final void setHasBackgroundPlayed(Boolean bool) {
        this.hasBackgroundPlayed = bool;
    }

    public final void setLastShowTime(Long l) {
        this.lastShowTime = l;
    }

    public final void setShowTimes(Integer num) {
        this.showTimes = num;
    }

    public BackgroundPlayableGuideData(Integer num, Long l, Boolean bool) {
        this.showTimes = num;
        this.lastShowTime = l;
        this.hasBackgroundPlayed = bool;
    }
}
