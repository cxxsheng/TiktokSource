package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StatisticConfigData {
    public final long backgroundDiff;
    public final int feedStatisticCount;
    public final Map<String, String> logUAMap;
    public final long sessionCycle;
    public final Set<String> sessionTabFilter;

    public final StatisticConfigData copy(long j, long j2, Set<String> set, int i, Map<String, String> logUAMap) {
        Intrinsics.checkNotNullParameter(logUAMap, "logUAMap");
        return new StatisticConfigData(j, j2, set, i, logUAMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatisticConfigData)) {
            return false;
        }
        StatisticConfigData statisticConfigData = (StatisticConfigData) obj;
        return this.backgroundDiff == statisticConfigData.backgroundDiff && this.sessionCycle == statisticConfigData.sessionCycle && Intrinsics.areEqual(this.sessionTabFilter, statisticConfigData.sessionTabFilter) && this.feedStatisticCount == statisticConfigData.feedStatisticCount && Intrinsics.areEqual(this.logUAMap, statisticConfigData.logUAMap);
    }

    public int hashCode() {
        long j = this.backgroundDiff;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.sessionCycle;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Set<String> set = this.sessionTabFilter;
        return ((((i2 + (set == null ? 0 : set.hashCode())) * 31) + this.feedStatisticCount) * 31) + this.logUAMap.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatisticConfigData(backgroundDiff=");
        sb.append(this.backgroundDiff);
        sb.append(", sessionCycle=");
        sb.append(this.sessionCycle);
        sb.append(", sessionTabFilter=");
        sb.append(this.sessionTabFilter);
        sb.append(", feedStatisticCount=");
        sb.append(this.feedStatisticCount);
        sb.append(", logUAMap=");
        sb.append(this.logUAMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getBackgroundDiff() {
        return this.backgroundDiff;
    }

    public final int getFeedStatisticCount() {
        return this.feedStatisticCount;
    }

    public final Map<String, String> getLogUAMap() {
        return this.logUAMap;
    }

    public final long getSessionCycle() {
        return this.sessionCycle;
    }

    public final Set<String> getSessionTabFilter() {
        return this.sessionTabFilter;
    }

    public StatisticConfigData() {
        this(30000L, 86400L, SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "others_homepage", "general_search"}), 6, MapsKt__MapsKt.mapOf(TuplesKt.to("like", "like"), TuplesKt.to("dislike", "dislike"), TuplesKt.to("post_comment", UGCMonitor.EVENT_COMMENT), TuplesKt.to("click_comment_button", "click_comment"), TuplesKt.to("video_play_finish", "finish"), TuplesKt.to("enter_personal_detail", "head"), TuplesKt.to("share_video", "share")));
    }

    public StatisticConfigData(long j, long j2, Set<String> set, int i, Map<String, String> logUAMap) {
        Intrinsics.checkNotNullParameter(logUAMap, "logUAMap");
        this.backgroundDiff = j;
        this.sessionCycle = j2;
        this.sessionTabFilter = set;
        this.feedStatisticCount = i;
        this.logUAMap = logUAMap;
    }
}
