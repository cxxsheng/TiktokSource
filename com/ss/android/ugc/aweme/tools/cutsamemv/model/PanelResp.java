package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import X.C2318431FiI;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PanelResp extends BaseImuseResp {

    @SerializedName("data")
    public final C2318431FiI LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PanelResp) && Intrinsics.areEqual(this.LIZIZ, ((PanelResp) obj).LIZIZ);
    }

    public final int hashCode() {
        C2318431FiI c2318431FiI = this.LIZIZ;
        if (c2318431FiI == null) {
            return 0;
        }
        return c2318431FiI.hashCode();
    }

    public PanelResp() {
        this(null);
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.BaseNetResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelResp data = ");
        sb.append(this.LIZIZ);
        sb.append(", status_code = ");
        sb.append(getStatus_code());
        sb.append(", msg = ");
        sb.append(getMessage());
        sb.append(", log_id = ");
        sb.append(getLogId());
        return StringBuilderCache.release(sb);
    }

    public PanelResp(C2318431FiI c2318431FiI) {
        this.LIZIZ = c2318431FiI;
    }
}
