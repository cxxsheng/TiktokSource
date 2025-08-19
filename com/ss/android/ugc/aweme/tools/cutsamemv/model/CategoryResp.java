package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import X.C2318421FiH;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CategoryResp extends BaseImuseResp {

    @SerializedName("data")
    public final C2318421FiH LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CategoryResp) && Intrinsics.areEqual(this.LIZIZ, ((CategoryResp) obj).LIZIZ);
    }

    public final int hashCode() {
        C2318421FiH c2318421FiH = this.LIZIZ;
        if (c2318421FiH == null) {
            return 0;
        }
        return c2318421FiH.hashCode();
    }

    public final C2318421FiH LIZIZ() {
        return this.LIZIZ;
    }

    public CategoryResp() {
        this(null);
    }

    @Override // com.ss.android.ugc.effectmanager.common.model.BaseNetResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryResp data = ");
        sb.append(this.LIZIZ);
        sb.append(", status_code = ");
        sb.append(getStatus_code());
        sb.append(", msg = ");
        sb.append(getMessage());
        sb.append(", log_id = ");
        sb.append(getLogId());
        return StringBuilderCache.release(sb);
    }

    public CategoryResp(C2318421FiH c2318421FiH) {
        this.LIZIZ = c2318421FiH;
    }
}
