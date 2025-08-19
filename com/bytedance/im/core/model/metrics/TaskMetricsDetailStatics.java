package com.bytedance.im.core.model.metrics;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TaskMetricsDetailStatics {
    public final FixedSizeQueue<TaskMetrics> LIZ;

    public TaskMetricsDetailStatics() {
        this(new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT), new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT));
    }

    public TaskMetricsDetailStatics(FixedSizeQueue<TaskMetrics> submitTask, FixedSizeQueue<TaskMetrics> executedTask) {
        Intrinsics.checkNotNullParameter(submitTask, "submitTask");
        Intrinsics.checkNotNullParameter(executedTask, "executedTask");
        this.LIZ = submitTask;
    }
}
