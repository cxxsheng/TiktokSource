package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MultiJoinRoomRequest {

    @SerializedName("biz_type")
    public final Integer biz_type;

    @SerializedName("call_id")
    public final Long call_id;

    public final MultiJoinRoomRequest copy(Long l, Integer num) {
        return new MultiJoinRoomRequest(l, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiJoinRoomRequest)) {
            return false;
        }
        MultiJoinRoomRequest multiJoinRoomRequest = (MultiJoinRoomRequest) obj;
        return Intrinsics.areEqual(this.call_id, multiJoinRoomRequest.call_id) && Intrinsics.areEqual(this.biz_type, multiJoinRoomRequest.biz_type);
    }

    public int hashCode() {
        Long l = this.call_id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.biz_type;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiJoinRoomRequest(call_id=");
        sb.append(this.call_id);
        sb.append(", biz_type=");
        sb.append(this.biz_type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBiz_type() {
        return this.biz_type;
    }

    public final Long getCall_id() {
        return this.call_id;
    }

    public MultiJoinRoomRequest() {
        this(null, null);
    }

    public MultiJoinRoomRequest(Long l, Integer num) {
        this.call_id = l;
        this.biz_type = num;
    }
}
