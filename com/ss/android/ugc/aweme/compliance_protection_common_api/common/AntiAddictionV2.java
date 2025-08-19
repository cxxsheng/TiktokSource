package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AntiAddictionV2 implements Serializable {

    @SerializedName("block_strategy")
    public AddictionBlockStrategy blockStrategy;

    @SerializedName("record_frequency")
    public Integer recordFrequency;

    @SerializedName("time_record_on")
    public boolean timeRecordOn;

    public final AntiAddictionV2 copy(boolean z, Integer num, AddictionBlockStrategy addictionBlockStrategy) {
        return new AntiAddictionV2(z, num, addictionBlockStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AntiAddictionV2)) {
            return false;
        }
        AntiAddictionV2 antiAddictionV2 = (AntiAddictionV2) obj;
        return this.timeRecordOn == antiAddictionV2.timeRecordOn && Intrinsics.areEqual(this.recordFrequency, antiAddictionV2.recordFrequency) && Intrinsics.areEqual(this.blockStrategy, antiAddictionV2.blockStrategy);
    }

    public int hashCode() {
        int i = (this.timeRecordOn ? 1231 : 1237) * 31;
        Integer num = this.recordFrequency;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        AddictionBlockStrategy addictionBlockStrategy = this.blockStrategy;
        return iHashCode + (addictionBlockStrategy != null ? addictionBlockStrategy.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddictionV2(timeRecordOn=");
        sb.append(this.timeRecordOn);
        sb.append(", recordFrequency=");
        sb.append(this.recordFrequency);
        sb.append(", blockStrategy=");
        sb.append(this.blockStrategy);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AddictionBlockStrategy getBlockStrategy() {
        return this.blockStrategy;
    }

    public final Integer getRecordFrequency() {
        return this.recordFrequency;
    }

    public final boolean getTimeRecordOn() {
        return this.timeRecordOn;
    }

    public AntiAddictionV2() {
        this(false, 30, null);
    }

    public final void setBlockStrategy(AddictionBlockStrategy addictionBlockStrategy) {
        this.blockStrategy = addictionBlockStrategy;
    }

    public final void setRecordFrequency(Integer num) {
        this.recordFrequency = num;
    }

    public final void setTimeRecordOn(boolean z) {
        this.timeRecordOn = z;
    }

    public AntiAddictionV2(boolean z, Integer num, AddictionBlockStrategy addictionBlockStrategy) {
        this.timeRecordOn = z;
        this.recordFrequency = num;
        this.blockStrategy = addictionBlockStrategy;
    }
}
