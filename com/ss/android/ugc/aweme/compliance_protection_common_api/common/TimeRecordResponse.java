package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TimeRecordResponse implements Serializable {

    @SerializedName("accumulate_done")
    public final Boolean accumulateDone;

    @SerializedName("block_strategy")
    public final AddictionBlockStrategy blockStrategy;

    @SerializedName("record_frequency")
    public final Integer recordFrequency;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final TimeRecordResponse copy(int i, Integer num, AddictionBlockStrategy addictionBlockStrategy, Boolean bool, String str) {
        return new TimeRecordResponse(i, num, addictionBlockStrategy, bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeRecordResponse)) {
            return false;
        }
        TimeRecordResponse timeRecordResponse = (TimeRecordResponse) obj;
        return this.statusCode == timeRecordResponse.statusCode && Intrinsics.areEqual(this.recordFrequency, timeRecordResponse.recordFrequency) && Intrinsics.areEqual(this.blockStrategy, timeRecordResponse.blockStrategy) && Intrinsics.areEqual(this.accumulateDone, timeRecordResponse.accumulateDone) && Intrinsics.areEqual(this.statusMsg, timeRecordResponse.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        Integer num = this.recordFrequency;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        AddictionBlockStrategy addictionBlockStrategy = this.blockStrategy;
        int iHashCode2 = (iHashCode + (addictionBlockStrategy == null ? 0 : addictionBlockStrategy.hashCode())) * 31;
        Boolean bool = this.accumulateDone;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.statusMsg;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRecordResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", recordFrequency=");
        sb.append(this.recordFrequency);
        sb.append(", blockStrategy=");
        sb.append(this.blockStrategy);
        sb.append(", accumulateDone=");
        sb.append(this.accumulateDone);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getAccumulateDone() {
        return this.accumulateDone;
    }

    public final AddictionBlockStrategy getBlockStrategy() {
        return this.blockStrategy;
    }

    public final Integer getRecordFrequency() {
        return this.recordFrequency;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public TimeRecordResponse() {
        this(-1, 30, null, Boolean.TRUE, "");
    }

    public TimeRecordResponse(int i, Integer num, AddictionBlockStrategy addictionBlockStrategy, Boolean bool, String str) {
        this.statusCode = i;
        this.recordFrequency = num;
        this.blockStrategy = addictionBlockStrategy;
        this.accumulateDone = bool;
        this.statusMsg = str;
    }
}
