package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StopRingCmd {

    @SerializedName("log_id")
    public String logId;

    @SerializedName("room_id")
    public Long roomId;

    public final StopRingCmd copy(Long l, String str) {
        return new StopRingCmd(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StopRingCmd)) {
            return false;
        }
        StopRingCmd stopRingCmd = (StopRingCmd) obj;
        return Intrinsics.areEqual(this.roomId, stopRingCmd.roomId) && Intrinsics.areEqual(this.logId, stopRingCmd.logId);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.logId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StopRingCmd(roomId=");
        sb.append(this.roomId);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLogId() {
        return this.logId;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public Long roomId() {
        return this.roomId;
    }

    public StopRingCmd() {
        this(null, null);
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public StopRingCmd(Long l, String str) {
        this.roomId = l;
        this.logId = str;
    }
}
