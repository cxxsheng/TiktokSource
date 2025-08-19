package com.bytedance.im.core.utils.aggregation;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AggregationTask {
    public final BaseAggregationTask LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AggregationTask:%s", this.LIZ);
    }

    public AggregationTask(BaseAggregationTask data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregationTask)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AggregationTask) obj).LIZ}, new Object[]{this.LIZ});
    }
}
