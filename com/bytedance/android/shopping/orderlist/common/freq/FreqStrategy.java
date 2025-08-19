package com.bytedance.android.shopping.orderlist.common.freq;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FreqStrategy implements Serializable {

    @SerializedName("actions")
    public final FreqActionType actions;

    @SerializedName("freezing_period")
    public final Long freezingPeriod;

    @SerializedName("lookback_period")
    public final Long lookBackPeriod;

    @SerializedName("target_status")
    public final FreqStatus targetStatus;

    public final FreqStrategy copy(FreqActionType freqActionType, FreqStatus freqStatus, Long l, Long l2) {
        return new FreqStrategy(freqActionType, freqStatus, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreqStrategy)) {
            return false;
        }
        FreqStrategy freqStrategy = (FreqStrategy) obj;
        return Intrinsics.areEqual(this.actions, freqStrategy.actions) && this.targetStatus == freqStrategy.targetStatus && Intrinsics.areEqual(this.freezingPeriod, freqStrategy.freezingPeriod) && Intrinsics.areEqual(this.lookBackPeriod, freqStrategy.lookBackPeriod);
    }

    public int hashCode() {
        FreqActionType freqActionType = this.actions;
        int iHashCode = (freqActionType == null ? 0 : freqActionType.hashCode()) * 31;
        FreqStatus freqStatus = this.targetStatus;
        int iHashCode2 = (iHashCode + (freqStatus == null ? 0 : freqStatus.hashCode())) * 31;
        Long l = this.freezingPeriod;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.lookBackPeriod;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreqStrategy(actions=");
        sb.append(this.actions);
        sb.append(", targetStatus=");
        sb.append(this.targetStatus);
        sb.append(", freezingPeriod=");
        sb.append(this.freezingPeriod);
        sb.append(", lookBackPeriod=");
        sb.append(this.lookBackPeriod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FreqActionType getActions() {
        return this.actions;
    }

    public final Long getFreezingPeriod() {
        return this.freezingPeriod;
    }

    public final Long getLookBackPeriod() {
        return this.lookBackPeriod;
    }

    public final FreqStatus getTargetStatus() {
        return this.targetStatus;
    }

    public FreqStrategy() {
        this(null, null, null, null);
    }

    public FreqStrategy(FreqActionType freqActionType, FreqStatus freqStatus, Long l, Long l2) {
        this.actions = freqActionType;
        this.targetStatus = freqStatus;
        this.freezingPeriod = l;
        this.lookBackPeriod = l2;
    }
}
