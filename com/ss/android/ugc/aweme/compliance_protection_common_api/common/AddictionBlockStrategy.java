package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AddictionBlockStrategy implements Serializable {

    @SerializedName("action_type")
    public final int actionType;

    @SerializedName("block_begin_time")
    public final long blockBeginTime;

    @SerializedName("block_end_time")
    public final long blockEndTime;

    @SerializedName("block_status")
    public boolean blockStatus;

    @SerializedName("logEvent")
    public final AddictionBlockLogEvent logEvent;

    @SerializedName("remain_block_duration")
    public final int remainBlockDuration;

    @SerializedName("text")
    public final AddictionBlockText text;

    public final AddictionBlockStrategy copy(boolean z, int i, long j, long j2, int i2, AddictionBlockText addictionBlockText, AddictionBlockLogEvent addictionBlockLogEvent) {
        return new AddictionBlockStrategy(z, i, j, j2, i2, addictionBlockText, addictionBlockLogEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddictionBlockStrategy)) {
            return false;
        }
        AddictionBlockStrategy addictionBlockStrategy = (AddictionBlockStrategy) obj;
        return this.blockStatus == addictionBlockStrategy.blockStatus && this.remainBlockDuration == addictionBlockStrategy.remainBlockDuration && this.blockBeginTime == addictionBlockStrategy.blockBeginTime && this.blockEndTime == addictionBlockStrategy.blockEndTime && this.actionType == addictionBlockStrategy.actionType && Intrinsics.areEqual(this.text, addictionBlockStrategy.text) && Intrinsics.areEqual(this.logEvent, addictionBlockStrategy.logEvent);
    }

    public int hashCode() {
        int i = (((this.blockStatus ? 1231 : 1237) * 31) + this.remainBlockDuration) * 31;
        long j = this.blockBeginTime;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.blockEndTime;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.actionType) * 31;
        AddictionBlockText addictionBlockText = this.text;
        int iHashCode = (i3 + (addictionBlockText == null ? 0 : addictionBlockText.hashCode())) * 31;
        AddictionBlockLogEvent addictionBlockLogEvent = this.logEvent;
        return iHashCode + (addictionBlockLogEvent != null ? addictionBlockLogEvent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionBlockStrategy(blockStatus=");
        sb.append(this.blockStatus);
        sb.append(", remainBlockDuration=");
        sb.append(this.remainBlockDuration);
        sb.append(", blockBeginTime=");
        sb.append(this.blockBeginTime);
        sb.append(", blockEndTime=");
        sb.append(this.blockEndTime);
        sb.append(", actionType=");
        sb.append(this.actionType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", logEvent=");
        sb.append(this.logEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final long getBlockBeginTime() {
        return this.blockBeginTime;
    }

    public final long getBlockEndTime() {
        return this.blockEndTime;
    }

    public final boolean getBlockStatus() {
        return this.blockStatus;
    }

    public final AddictionBlockLogEvent getLogEvent() {
        return this.logEvent;
    }

    public final int getRemainBlockDuration() {
        return this.remainBlockDuration;
    }

    public final AddictionBlockText getText() {
        return this.text;
    }

    public AddictionBlockStrategy() {
        this(false, 0, 0L, 0L, 0, null, null);
    }

    public final void setBlockStatus(boolean z) {
        this.blockStatus = z;
    }

    public AddictionBlockStrategy(boolean z, int i, long j, long j2, int i2, AddictionBlockText addictionBlockText, AddictionBlockLogEvent addictionBlockLogEvent) {
        this.blockStatus = z;
        this.remainBlockDuration = i;
        this.blockBeginTime = j;
        this.blockEndTime = j2;
        this.actionType = i2;
        this.text = addictionBlockText;
        this.logEvent = addictionBlockLogEvent;
    }
}
