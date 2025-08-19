package com.bytedance.android.xr.xrsdk_api.model;

import X.C01PM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShowAttachableRoomCmd {
    public static final C01PM Companion = new Object() { // from class: X.01PM
    };

    @SerializedName("log_id")
    public String logId;

    @SerializedName("room_id")
    public Long roomId;

    @SerializedName("type")
    public Integer type;

    public final ShowAttachableRoomCmd copy(Long l, Integer num, String str) {
        return new ShowAttachableRoomCmd(l, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowAttachableRoomCmd)) {
            return false;
        }
        ShowAttachableRoomCmd showAttachableRoomCmd = (ShowAttachableRoomCmd) obj;
        return Intrinsics.areEqual(this.roomId, showAttachableRoomCmd.roomId) && Intrinsics.areEqual(this.type, showAttachableRoomCmd.type) && Intrinsics.areEqual(this.logId, showAttachableRoomCmd.logId);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.logId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowAttachableRoomCmd(roomId=");
        sb.append(this.roomId);
        sb.append(", type=");
        sb.append(this.type);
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

    public final Integer getType() {
        return this.type;
    }

    public Long roomId() {
        return this.roomId;
    }

    public ShowAttachableRoomCmd() {
        this(null, null, null);
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public ShowAttachableRoomCmd(Long l, Integer num, String str) {
        this.roomId = l;
        this.type = num;
        this.logId = str;
    }
}
