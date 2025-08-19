package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VoipCallConfigRequest {

    @SerializedName("con_short_id")
    public final Long conShortId;

    @SerializedName("to_sec_user_id")
    public final String toSecUserId;

    public final VoipCallConfigRequest copy(Long l, String str) {
        return new VoipCallConfigRequest(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoipCallConfigRequest)) {
            return false;
        }
        VoipCallConfigRequest voipCallConfigRequest = (VoipCallConfigRequest) obj;
        return Intrinsics.areEqual(this.conShortId, voipCallConfigRequest.conShortId) && Intrinsics.areEqual(this.toSecUserId, voipCallConfigRequest.toSecUserId);
    }

    public int hashCode() {
        Long l = this.conShortId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.toSecUserId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipCallConfigRequest(conShortId=");
        sb.append(this.conShortId);
        sb.append(", toSecUserId=");
        sb.append(this.toSecUserId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getConShortId() {
        return this.conShortId;
    }

    public final String getToSecUserId() {
        return this.toSecUserId;
    }

    public VoipCallConfigRequest(Long l, String str) {
        this.conShortId = l;
        this.toSecUserId = str;
    }
}
