package com.bytedance.im.core.metric;

import X.InterfaceC20422914oy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.metrics.FixedSizeQueue;
import com.bytedance.im.core.model.metrics.TaskMetricsDetailStatics;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TaskMetricCollect extends MultiInstanceBaseObject implements InterfaceC20422914oy {
    public final Set<String> a;
    public final TaskMetricsDetailStatics b;

    @Override // X.InterfaceC20422914oy
    public final TaskMetricsDetailStatics getDetail() {
        return this.b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskMetricCollect(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.bytedance.im.core.metric.TaskMetricCollect", "com.bytedance.im.core.internal.task.Task"});
        this.b = new TaskMetricsDetailStatics(new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT), new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT));
    }
}
