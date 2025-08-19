package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PatchVoipTypeRequest {
    public final Long call_id;
    public final Integer call_type;
    public final long im_user_id;
    public final int type;

    public final PatchVoipTypeRequest copy(Long l, long j, int i, Integer num) {
        return new PatchVoipTypeRequest(l, j, i, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatchVoipTypeRequest)) {
            return false;
        }
        PatchVoipTypeRequest patchVoipTypeRequest = (PatchVoipTypeRequest) obj;
        return Intrinsics.areEqual(this.call_id, patchVoipTypeRequest.call_id) && this.im_user_id == patchVoipTypeRequest.im_user_id && this.type == patchVoipTypeRequest.type && Intrinsics.areEqual(this.call_type, patchVoipTypeRequest.call_type);
    }

    public int hashCode() {
        Long l = this.call_id;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.im_user_id;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.type) * 31;
        Integer num = this.call_type;
        return i + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchVoipTypeRequest(call_id=");
        sb.append(this.call_id);
        sb.append(", im_user_id=");
        sb.append(this.im_user_id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", call_type=");
        sb.append(this.call_type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCall_id() {
        return this.call_id;
    }

    public final Integer getCall_type() {
        return this.call_type;
    }

    public final long getIm_user_id() {
        return this.im_user_id;
    }

    public final int getType() {
        return this.type;
    }

    public PatchVoipTypeRequest(Long l, long j, int i, Integer num) {
        this.call_id = l;
        this.im_user_id = j;
        this.type = i;
        this.call_type = num;
    }
}
