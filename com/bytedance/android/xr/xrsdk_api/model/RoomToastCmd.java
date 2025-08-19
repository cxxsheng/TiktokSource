package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoomToastCmd {

    @SerializedName("log_id")
    public String logId;

    @SerializedName("room_id")
    public Long roomId;

    @SerializedName("text")
    public String text;

    public final RoomToastCmd copy(String str, Long l, String str2) {
        return new RoomToastCmd(str, l, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomToastCmd)) {
            return false;
        }
        RoomToastCmd roomToastCmd = (RoomToastCmd) obj;
        return Intrinsics.areEqual(this.text, roomToastCmd.text) && Intrinsics.areEqual(this.roomId, roomToastCmd.roomId) && Intrinsics.areEqual(this.logId, roomToastCmd.logId);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.roomId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.logId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomToastCmd(text=");
        sb.append(this.text);
        sb.append(", roomId=");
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

    public final String getText() {
        return this.text;
    }

    public Long roomId() {
        return this.roomId;
    }

    public RoomToastCmd() {
        this(null, null, null);
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public RoomToastCmd(String str, Long l, String str2) {
        this.text = str;
        this.roomId = l;
        this.logId = str2;
    }
}
