package com.bytedance.caijing.sdk.infra.base.api.task;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes3.dex */
public interface CJThreadService extends ICJService {
    void executeCPU(Runnable runnable);

    void executeIO(Runnable runnable);

    void executeLogic(Runnable runnable);

    void removeCPU(Runnable runnable);

    void removeIO(Runnable runnable);
}
