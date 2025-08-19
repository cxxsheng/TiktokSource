package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Condition {

    @SerializedName("FilterEndTime")
    public final long filterEndTime;

    @SerializedName("FilterLadders")
    public final List<String> filterLadders;

    @SerializedName("FilterStartTime")
    public final long filterStartTime;

    @SerializedName("StrategyName")
    public final String strategyName;

    public final Condition copy(long j, List<String> list, long j2, String str) {
        return new Condition(j, list, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) obj;
        return this.filterEndTime == condition.filterEndTime && Intrinsics.areEqual(this.filterLadders, condition.filterLadders) && this.filterStartTime == condition.filterStartTime && Intrinsics.areEqual(this.strategyName, condition.strategyName);
    }

    public int hashCode() {
        long j = this.filterEndTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<String> list = this.filterLadders;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j2 = this.filterStartTime;
        int i2 = (((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.strategyName;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Condition(filterEndTime=");
        sb.append(this.filterEndTime);
        sb.append(", filterLadders=");
        sb.append(this.filterLadders);
        sb.append(", filterStartTime=");
        sb.append(this.filterStartTime);
        sb.append(", strategyName=");
        sb.append(this.strategyName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getFilterEndTime() {
        return this.filterEndTime;
    }

    public final List<String> getFilterLadders() {
        return this.filterLadders;
    }

    public final long getFilterStartTime() {
        return this.filterStartTime;
    }

    public final String getStrategyName() {
        return this.strategyName;
    }

    public Condition() {
        this(-1L, new ArrayList(), -1L, "");
    }

    public Condition(long j, List<String> list, long j2, String str) {
        this.filterEndTime = j;
        this.filterLadders = list;
        this.filterStartTime = j2;
        this.strategyName = str;
    }
}
