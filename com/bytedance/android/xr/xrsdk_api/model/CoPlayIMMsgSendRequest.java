package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CoPlayIMMsgSendRequest {
    public final String client_message_id;
    public final String content;
    public final Integer message_type;
    public final Long room_id;

    public final CoPlayIMMsgSendRequest copy(Long l, String str, Integer num, String str2) {
        return new CoPlayIMMsgSendRequest(l, str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoPlayIMMsgSendRequest)) {
            return false;
        }
        CoPlayIMMsgSendRequest coPlayIMMsgSendRequest = (CoPlayIMMsgSendRequest) obj;
        return Intrinsics.areEqual(this.room_id, coPlayIMMsgSendRequest.room_id) && Intrinsics.areEqual(this.client_message_id, coPlayIMMsgSendRequest.client_message_id) && Intrinsics.areEqual(this.message_type, coPlayIMMsgSendRequest.message_type) && Intrinsics.areEqual(this.content, coPlayIMMsgSendRequest.content);
    }

    public int hashCode() {
        Long l = this.room_id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.client_message_id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.message_type;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.content;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoPlayIMMsgSendRequest(room_id=");
        sb.append(this.room_id);
        sb.append(", client_message_id=");
        sb.append(this.client_message_id);
        sb.append(", message_type=");
        sb.append(this.message_type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getClient_message_id() {
        return this.client_message_id;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getMessage_type() {
        return this.message_type;
    }

    public final Long getRoom_id() {
        return this.room_id;
    }

    public CoPlayIMMsgSendRequest(Long l, String str, Integer num, String str2) {
        this.room_id = l;
        this.client_message_id = str;
        this.message_type = num;
        this.content = str2;
    }
}
