package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoomDestroyCmd {

    @SerializedName("im_user_id")
    public Long imUserId;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("room_id")
    public Long roomId;

    public final RoomDestroyCmd copy(Long l, Long l2, String str) {
        return new RoomDestroyCmd(l, l2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomDestroyCmd)) {
            return false;
        }
        RoomDestroyCmd roomDestroyCmd = (RoomDestroyCmd) obj;
        return Intrinsics.areEqual(this.imUserId, roomDestroyCmd.imUserId) && Intrinsics.areEqual(this.roomId, roomDestroyCmd.roomId) && Intrinsics.areEqual(this.logId, roomDestroyCmd.logId);
    }

    public int hashCode() {
        Long l = this.imUserId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.roomId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.logId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomDestroyCmd(imUserId=");
        sb.append(this.imUserId);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getImUserId() {
        return this.imUserId;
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

    public RoomDestroyCmd() {
        this(null, null, null);
    }

    public final void setImUserId(Long l) {
        this.imUserId = l;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public RoomDestroyCmd(Long l, Long l2, String str) {
        this.imUserId = l;
        this.roomId = l2;
        this.logId = str;
    }
}
