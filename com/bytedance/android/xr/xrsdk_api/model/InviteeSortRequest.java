package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InviteeSortRequest {

    @SerializedName("biz_type")
    public final Integer bizType;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("sec_user_ids")
    public final List<String> secUidList;

    public final InviteeSortRequest copy(Long l, List<String> list, Integer num) {
        return new InviteeSortRequest(l, list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InviteeSortRequest)) {
            return false;
        }
        InviteeSortRequest inviteeSortRequest = (InviteeSortRequest) obj;
        return Intrinsics.areEqual(this.roomId, inviteeSortRequest.roomId) && Intrinsics.areEqual(this.secUidList, inviteeSortRequest.secUidList) && Intrinsics.areEqual(this.bizType, inviteeSortRequest.bizType);
    }

    public int hashCode() {
        Long l = this.roomId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<String> list = this.secUidList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.bizType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteeSortRequest(roomId=");
        sb.append(this.roomId);
        sb.append(", secUidList=");
        sb.append(this.secUidList);
        sb.append(", bizType=");
        sb.append(this.bizType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBizType() {
        return this.bizType;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final List<String> getSecUidList() {
        return this.secUidList;
    }

    public InviteeSortRequest() {
        this(0L, new ArrayList(), 0);
    }

    public InviteeSortRequest(Long l, List<String> list, Integer num) {
        this.roomId = l;
        this.secUidList = list;
        this.bizType = num;
    }
}
