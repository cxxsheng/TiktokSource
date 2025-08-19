package com.bytedance.im.core.utils;

import com.bytedance.im.core.internal.task.ExecutorType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DelayTask {
    public final String LIZ;
    public final Runnable LIZIZ;
    public final long LIZJ;
    public final ExecutorType LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DelayTask) {
            return CheckNpe.checkEqual(((DelayTask) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelayTask:%s,%s,%s,%s", LIZ());
    }

    public DelayTask(String name, Runnable task, long j, ExecutorType executorType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(executorType, "executorType");
        this.LIZ = name;
        this.LIZIZ = task;
        this.LIZJ = j;
        this.LIZLLL = executorType;
    }
}
