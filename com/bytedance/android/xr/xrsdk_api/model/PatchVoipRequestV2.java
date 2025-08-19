package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PatchVoipRequestV2 {
    public final Long call_id;
    public final Integer call_type;
    public final long im_user_id;
    public final Integer status;
    public final int type;

    public final PatchVoipRequestV2 copy(Long l, long j, int i, Integer num, Integer num2) {
        return new PatchVoipRequestV2(l, j, i, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatchVoipRequestV2)) {
            return false;
        }
        PatchVoipRequestV2 patchVoipRequestV2 = (PatchVoipRequestV2) obj;
        return Intrinsics.areEqual(this.call_id, patchVoipRequestV2.call_id) && this.im_user_id == patchVoipRequestV2.im_user_id && this.type == patchVoipRequestV2.type && Intrinsics.areEqual(this.status, patchVoipRequestV2.status) && Intrinsics.areEqual(this.call_type, patchVoipRequestV2.call_type);
    }

    public int hashCode() {
        Long l = this.call_id;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.im_user_id;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.type) * 31;
        Integer num = this.status;
        int iHashCode2 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.call_type;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchVoipRequestV2(call_id=");
        sb.append(this.call_id);
        sb.append(", im_user_id=");
        sb.append(this.im_user_id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", status=");
        sb.append(this.status);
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

    public final Integer getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public PatchVoipRequestV2(Long l, long j, int i, Integer num, Integer num2) {
        this.call_id = l;
        this.im_user_id = j;
        this.type = i;
        this.status = num;
        this.call_type = num2;
    }
}
