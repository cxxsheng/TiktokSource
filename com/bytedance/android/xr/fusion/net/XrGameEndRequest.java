package com.bytedance.android.xr.fusion.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XrGameEndRequest {

    @SerializedName("game_room_id")
    public Long gameRoomId;

    @SerializedName("game_unique_id")
    public Long identify;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("stage")
    public long stage;

    public final XrGameEndRequest copy(long j, long j2, Long l, Long l2) {
        return new XrGameEndRequest(j, j2, l, l2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGameEndRequest)) {
            return false;
        }
        XrGameEndRequest xrGameEndRequest = (XrGameEndRequest) obj;
        return this.stage == xrGameEndRequest.stage && this.roomId == xrGameEndRequest.roomId && Intrinsics.areEqual(this.gameRoomId, xrGameEndRequest.gameRoomId) && Intrinsics.areEqual(this.identify, xrGameEndRequest.identify);
    }

    public int hashCode() {
        long j = this.stage;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.roomId;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Long l = this.gameRoomId;
        int iHashCode = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.identify;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrGameEndRequest(stage=");
        sb.append(this.stage);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", gameRoomId=");
        sb.append(this.gameRoomId);
        sb.append(", identify=");
        sb.append(this.identify);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getGameRoomId() {
        return this.gameRoomId;
    }

    public final Long getIdentify() {
        return this.identify;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getStage() {
        return this.stage;
    }

    public XrGameEndRequest() {
        this(0L, -1L, -1L, -1L);
    }

    public final void setGameRoomId(Long l) {
        this.gameRoomId = l;
    }

    public final void setIdentify(Long l) {
        this.identify = l;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setStage(long j) {
        this.stage = j;
    }

    public XrGameEndRequest(long j, long j2, Long l, Long l2) {
        this.stage = j;
        this.roomId = j2;
        this.gameRoomId = l;
        this.identify = l2;
    }
}
