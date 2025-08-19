package com.ss.android.ecom.pigeon.user.dto;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class QueryBatchParticipatorInfoRequestParams {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QueryBatchParticipatorInfoRequestParams) {
            return CheckNpe.checkEqual(((QueryBatchParticipatorInfoRequestParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QueryBatchParticipatorInfoRequestParams:%s,%s,%s", LIZ());
    }

    public QueryBatchParticipatorInfoRequestParams(String pigeonBizType, List<String> pigeonIds, Map<String, String> extend) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonIds, "pigeonIds");
        Intrinsics.checkNotNullParameter(extend, "extend");
        this.LIZ = pigeonBizType;
        this.LIZIZ = pigeonIds;
        this.LIZJ = extend;
    }
}
