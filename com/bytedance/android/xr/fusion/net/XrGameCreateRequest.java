package com.bytedance.android.xr.fusion.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XrGameCreateRequest {

    @SerializedName("data")
    public String data;

    @SerializedName("room_id")
    public Long roomId;

    @SerializedName("to_user_ids")
    public List<Long> toUsers;

    public final XrGameCreateRequest copy(Long l, List<Long> list, String str) {
        return new XrGameCreateRequest(l, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrGameCreateRequest)) {
            return false;
        }
        XrGameCreateRequest xrGameCreateRequest = (XrGameCreateRequest) obj;
        return Intrinsics.areEqual(this.roomId, xrGameCreateRequest.roomId) && Intrinsics.areEqual(this.toUsers, xrGameCreateRequest.toUsers) && Intrinsics.areEqual(this.data, xrGameCreateRequest.data);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<Long> list = this.toUsers;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.data;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrGameCreateRequest(roomId=");
        sb.append(this.roomId);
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

    public final Long getRoomId() {
        return this.roomId;
    }

    public final List<Long> getToUsers() {
        return this.toUsers;
    }

    public XrGameCreateRequest() {
        this(-1L, new ArrayList(), "");
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setRoomId(Long l) {
        this.roomId = l;
    }

    public final void setToUsers(List<Long> list) {
        this.toUsers = list;
    }

    public XrGameCreateRequest(Long l, List<Long> list, String str) {
        this.roomId = l;
        this.toUsers = list;
        this.data = str;
    }
}
