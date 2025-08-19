package com.bytedance.common.jato.boost.hardware;

import android.content.Context;

/* loaded from: classes37.dex */
public interface ICpuBoost {
    void init(BoostFramework boostFramework, Context context);

    void release();

    boolean tryBoostCpu(long j);

    boolean tryBoostGpu(long j);

    boolean tryBoostStorage(long j);
}
