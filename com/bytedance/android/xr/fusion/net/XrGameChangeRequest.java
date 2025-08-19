package com.bytedance.android.xr.fusion.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XrGameChangeRequest {

    @SerializedName("data")
    public String data;

    @SerializedName("game_room_id")
    public Long gameRoomId;

    @SerializedName("room_id")
    public Long roomId;

    @SerializedName("to_user_ids")
    public List<Long> toUsers;

    public final XrGameChangeRequest copy(Long l, Long l2, List<Long> list, String str) {
        return new XrGameChangeRequest(l, l2, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGameChangeRequest)) {
            return false;
        }
        XrGameChangeRequest xrGameChangeRequest = (XrGameChangeRequest) obj;
        return Intrinsics.areEqual(this.roomId, xrGameChangeRequest.roomId) && Intrinsics.areEqual(this.gameRoomId, xrGameChangeRequest.gameRoomId) && Intrinsics.areEqual(this.toUsers, xrGameChangeRequest.toUsers) && Intrinsics.areEqual(this.data, xrGameChangeRequest.data);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.gameRoomId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<Long> list = this.toUsers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.data;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrGameChangeRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", gameRoomId=");
        sb.append(this.gameRoomId);
        sb.append(", toUsers=");
        sb.append(this.toUsers);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final Long getGameRoomId() {
        return this.gameRoomId;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final List<Long> getToUsers() {
        return this.toUsers;
    }

    public XrGameChangeRequest() {
        this(-1L, -1L, new ArrayList(), "");
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setGameRoomId(Long l) {
        this.gameRoomId = l;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setToUsers(List<Long> list) {
        this.toUsers = list;
    }

    public XrGameChangeRequest(Long l, Long l2, List<Long> list, String str) {
        this.roomId = l;
        this.gameRoomId = l2;
        this.toUsers = list;
        this.data = str;
    }
}
