package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ParticipantExtInfoRequest {

    @SerializedName("ext")
    public final String ext;

    @SerializedName("room_id")
    public final long roomId;

    public final ParticipantExtInfoRequest copy(long j, String str) {
        return new ParticipantExtInfoRequest(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParticipantExtInfoRequest)) {
            return false;
        }
        ParticipantExtInfoRequest participantExtInfoRequest = (ParticipantExtInfoRequest) obj;
        return this.roomId == participantExtInfoRequest.roomId && Intrinsics.areEqual(this.ext, participantExtInfoRequest.ext);
    }

    public int hashCode() {
        long j = this.roomId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.ext;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParticipantExtInfoRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getExt() {
        return this.ext;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public ParticipantExtInfoRequest() {
        this(0L, "");
    }

    public ParticipantExtInfoRequest(long j, String str) {
        this.roomId = j;
        this.ext = str;
    }
}
