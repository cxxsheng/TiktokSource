package com.bytedance.im.core.model.metrics;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TaskMetrics {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskMetrics) {
            return CheckNpe.checkEqual(((TaskMetrics) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskMetrics:%s,%s,%s", LIZ());
    }

    public TaskMetrics(String submitMethod, String submitThread, String targetExecutor) {
        Intrinsics.checkNotNullParameter(submitMethod, "submitMethod");
        Intrinsics.checkNotNullParameter(submitThread, "submitThread");
        Intrinsics.checkNotNullParameter(targetExecutor, "targetExecutor");
        this.LIZ = submitMethod;
        this.LIZIZ = submitThread;
        this.LIZJ = targetExecutor;
    }
}
