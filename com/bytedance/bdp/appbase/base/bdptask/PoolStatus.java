package com.bytedance.bdp.appbase.base.bdptask;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PoolStatus {
    public final int queueCount;
    public final int runningCount;
    public final BdpTask.TaskType type;

    public PoolStatus(BdpTask.TaskType type, int i, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.runningCount = i;
        this.queueCount = i2;
    }
}
