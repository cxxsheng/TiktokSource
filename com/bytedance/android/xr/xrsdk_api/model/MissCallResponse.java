package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MissCallResponse {

    @SerializedName("miss_calls")
    public final List<VoipMissCallInfo> missCalls;

    public final MissCallResponse copy(List<VoipMissCallInfo> list) {
        return new MissCallResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MissCallResponse) && Intrinsics.areEqual(this.missCalls, ((MissCallResponse) obj).missCalls);
    }

    public int hashCode() {
        List<VoipMissCallInfo> list = this.missCalls;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MissCallResponse(missCalls=");
        sb.append(this.missCalls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<VoipMissCallInfo> getMissCalls() {
        return this.missCalls;
    }

    public MissCallResponse() {
        this(new ArrayList());
    }

    public MissCallResponse(List<VoipMissCallInfo> list) {
        this.missCalls = list;
    }
}
