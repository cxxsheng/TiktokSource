package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import java.util.concurrent.Executor;

/* loaded from: classes35.dex */
public class CallingThreadExecutor implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
