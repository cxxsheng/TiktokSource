package com.bytedance.android.xr.xrsdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChatRoomJoinRequest {

    @SerializedName("ext")
    public final Map<String, String> extras;

    @SerializedName("room_id")
    public final long roomId;

    @SerializedName("source_type")
    public final long sourceType;

    public final ChatRoomJoinRequest copy(long j, long j2, Map<String, String> map) {
        return new ChatRoomJoinRequest(j, j2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatRoomJoinRequest)) {
            return false;
        }
        ChatRoomJoinRequest chatRoomJoinRequest = (ChatRoomJoinRequest) obj;
        return this.roomId == chatRoomJoinRequest.roomId && this.sourceType == chatRoomJoinRequest.sourceType && Intrinsics.areEqual(this.extras, chatRoomJoinRequest.extras);
    }

    public int hashCode() {
        long j = this.roomId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.sourceType;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Map<String, String> map = this.extras;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatRoomJoinRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getSourceType() {
        return this.sourceType;
    }

    public ChatRoomJoinRequest(long j, long j2, Map<String, String> map) {
        this.roomId = j;
        this.sourceType = j2;
        this.extras = map;
    }
}
