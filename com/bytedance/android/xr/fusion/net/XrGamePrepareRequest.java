package com.bytedance.android.xr.fusion.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XrGamePrepareRequest {

    @SerializedName("data")
    public String data;

    @SerializedName("room_id")
    public Long roomId;

    public final XrGamePrepareRequest copy(Long l, String str) {
        return new XrGamePrepareRequest(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGamePrepareRequest)) {
            return false;
        }
        XrGamePrepareRequest xrGamePrepareRequest = (XrGamePrepareRequest) obj;
        return Intrinsics.areEqual(this.roomId, xrGamePrepareRequest.roomId) && Intrinsics.areEqual(this.data, xrGamePrepareRequest.data);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.data;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrGamePrepareRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public XrGamePrepareRequest() {
        this(-1L, "");
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public XrGamePrepareRequest(Long l, String str) {
        this.roomId = l;
        this.data = str;
    }
}
