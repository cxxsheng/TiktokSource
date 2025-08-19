package com.ss.android.ugc.aweme.task.tribute.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PayTributeTimerConfig {

    @SerializedName("acked_ts")
    public int ackedTs;

    @SerializedName("actions")
    public final List<String> actions;

    @SerializedName("expire_at")
    public final long expireAt;

    @SerializedName("millstones_ts")
    public final List<Integer> millstonesTs;

    @SerializedName("report_interval_ts")
    public final int reportIntervalTs;

    @SerializedName("target_ts")
    public final int targetTs;

    @SerializedName("timer_rules")
    public final Map<String, List<String>> timerRules;

    public final PayTributeTimerConfig copy(List<String> list, Map<String, ? extends List<String>> map, int i, int i2, long j, int i3, List<Integer> list2) {
        return new PayTributeTimerConfig(list, map, i, i2, j, i3, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayTributeTimerConfig)) {
            return false;
        }
        PayTributeTimerConfig payTributeTimerConfig = (PayTributeTimerConfig) obj;
        return Intrinsics.areEqual(this.actions, payTributeTimerConfig.actions) && Intrinsics.areEqual(this.timerRules, payTributeTimerConfig.timerRules) && this.targetTs == payTributeTimerConfig.targetTs && this.ackedTs == payTributeTimerConfig.ackedTs && this.expireAt == payTributeTimerConfig.expireAt && this.reportIntervalTs == payTributeTimerConfig.reportIntervalTs && Intrinsics.areEqual(this.millstonesTs, payTributeTimerConfig.millstonesTs);
    }

    public int hashCode() {
        List<String> list = this.actions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, List<String>> map = this.timerRules;
        int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.targetTs) * 31) + this.ackedTs) * 31;
        long j = this.expireAt;
        int i = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.reportIntervalTs) * 31;
        List<Integer> list2 = this.millstonesTs;
        return i + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeTimerConfig(actions=");
        sb.append(this.actions);
        sb.append(", timerRules=");
        sb.append(this.timerRules);
        sb.append(", targetTs=");
        sb.append(this.targetTs);
        sb.append(", ackedTs=");
        sb.append(this.ackedTs);
        sb.append(", expireAt=");
        sb.append(this.expireAt);
        sb.append(", reportIntervalTs=");
        sb.append(this.reportIntervalTs);
        sb.append(", millstonesTs=");
        sb.append(this.millstonesTs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAckedTs() {
        return this.ackedTs;
    }

    public final List<String> getActions() {
        return this.actions;
    }

    public final long getExpireAt() {
        return this.expireAt;
    }

    public final List<Integer> getMillstonesTs() {
        return this.millstonesTs;
    }

    public final int getReportIntervalTs() {
        return this.reportIntervalTs;
    }

    public final int getTargetTs() {
        return this.targetTs;
    }

    public final Map<String, List<String>> getTimerRules() {
        return this.timerRules;
    }

    public PayTributeTimerConfig() {
        this(null, null, 0, 0, 0L, 60, null);
    }

    public final void setAckedTs(int i) {
        this.ackedTs = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PayTributeTimerConfig(List<String> list, Map<String, ? extends List<String>> map, int i, int i2, long j, int i3, List<Integer> list2) {
        this.actions = list;
        this.timerRules = map;
        this.targetTs = i;
        this.ackedTs = i2;
        this.expireAt = j;
        this.reportIntervalTs = i3;
        this.millstonesTs = list2;
    }
}
