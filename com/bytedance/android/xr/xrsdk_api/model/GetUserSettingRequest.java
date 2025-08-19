package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetUserSettingRequest {

    @SerializedName("con_short_id")
    public final Long conId;

    @SerializedName("to_user_id")
    public final long toUid;

    public final GetUserSettingRequest copy(long j, Long l) {
        return new GetUserSettingRequest(j, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetUserSettingRequest)) {
            return false;
        }
        GetUserSettingRequest getUserSettingRequest = (GetUserSettingRequest) obj;
        return this.toUid == getUserSettingRequest.toUid && Intrinsics.areEqual(this.conId, getUserSettingRequest.conId);
    }

    public int hashCode() {
        long j = this.toUid;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Long l = this.conId;
        return i + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetUserSettingRequest(toUid=");
        sb.append(this.toUid);
        sb.append(", conId=");
        sb.append(this.conId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getConId() {
        return this.conId;
    }

    public final long getToUid() {
        return this.toUid;
    }

    public GetUserSettingRequest(long j, Long l) {
        this.toUid = j;
        this.conId = l;
    }
}
