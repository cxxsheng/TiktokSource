package com.bytedance.android.xr.fusion.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class XrGameReadyRequest {

    @SerializedName("game_room_id")
    public long gameRoomId;

    @SerializedName("room_id")
    public long roomId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Long.valueOf(this.gameRoomId)};
    }

    public final XrGameReadyRequest copy(long j, long j2) {
        return new XrGameReadyRequest(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrGameReadyRequest) {
            return CheckNpe.checkEqual(((XrGameReadyRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrGameReadyRequest:%s,%s", getObjects());
    }

    public final long getGameRoomId() {
        return this.gameRoomId;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public XrGameReadyRequest() {
        this(-1L, -1L);
    }

    public final void setGameRoomId(long j) {
        this.gameRoomId = j;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public XrGameReadyRequest(long j, long j2) {
        this.roomId = j;
        this.gameRoomId = j2;
    }
}
