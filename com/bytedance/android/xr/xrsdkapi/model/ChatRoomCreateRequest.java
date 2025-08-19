package com.bytedance.android.xr.xrsdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChatRoomCreateRequest {

    @SerializedName("ext")
    public final Map<String, String> extras;

    @SerializedName("uid_list")
    public final List<Long> inviteList;

    @SerializedName("room_type")
    public final int roomType;

    public final ChatRoomCreateRequest copy(int i, List<Long> inviteList, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(inviteList, "inviteList");
        return new ChatRoomCreateRequest(i, inviteList, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatRoomCreateRequest)) {
            return false;
        }
        ChatRoomCreateRequest chatRoomCreateRequest = (ChatRoomCreateRequest) obj;
        return this.roomType == chatRoomCreateRequest.roomType && Intrinsics.areEqual(this.inviteList, chatRoomCreateRequest.inviteList) && Intrinsics.areEqual(this.extras, chatRoomCreateRequest.extras);
    }

    public int hashCode() {
        int iHashCode = ((this.roomType * 31) + this.inviteList.hashCode()) * 31;
        Map<String, String> map = this.extras;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatRoomCreateRequest(roomType=");
        sb.append(this.roomType);
        sb.append(", inviteList=");
        sb.append(this.inviteList);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final List<Long> getInviteList() {
        return this.inviteList;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public ChatRoomCreateRequest(int i, List<Long> inviteList, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(inviteList, "inviteList");
        this.roomType = i;
        this.inviteList = inviteList;
        this.extras = map;
    }
}
