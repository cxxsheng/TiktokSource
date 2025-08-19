package com.bytedance.android.xr.xrsdk_api.model;

import X.C965680b7z;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RoomInviteCmd {
    public static final C965680b7z Companion = new Object() { // from class: X.0b7z
    };

    @SerializedName("im_user_id")
    public Long imUserId;

    @SerializedName("invite_type")
    public Integer inviteType;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("room_id")
    public Long roomId;

    public final RoomInviteCmd copy(Integer num, Long l, Long l2, String str) {
        return new RoomInviteCmd(num, l, l2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoomInviteCmd)) {
            return false;
        }
        RoomInviteCmd roomInviteCmd = (RoomInviteCmd) obj;
        return Intrinsics.areEqual(this.inviteType, roomInviteCmd.inviteType) && Intrinsics.areEqual(this.roomId, roomInviteCmd.roomId) && Intrinsics.areEqual(this.imUserId, roomInviteCmd.imUserId) && Intrinsics.areEqual(this.logId, roomInviteCmd.logId);
    }

    public int hashCode() {
        Integer num = this.inviteType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.roomId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.imUserId;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.logId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInviteCmd(inviteType=");
        sb.append(this.inviteType);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", imUserId=");
        sb.append(this.imUserId);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getImUserId() {
        return this.imUserId;
    }

    public final Integer getInviteType() {
        return this.inviteType;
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

    public RoomInviteCmd() {
        this(null, null, null, null);
    }

    public final void setImUserId(Long l) {
        this.imUserId = l;
    }

    public final void setInviteType(Integer num) {
        this.inviteType = num;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public RoomInviteCmd(Integer num, Long l, Long l2, String str) {
        this.inviteType = num;
        this.roomId = l;
        this.imUserId = l2;
        this.logId = str;
    }
}
