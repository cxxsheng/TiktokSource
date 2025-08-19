package com.ss.android.ugc.effectmanager.knadapt;

import X.InterfaceExecutorC20350214dF;
import com.ss.android.ugc.effectmanager.knadapt.KNExecutorService;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class KNExecutorService implements InterfaceExecutorC20350214dF {
    public final ExecutorService iExecutor;

    public void shutdown() {
        this.iExecutor.shutdown();
    }

    /* renamed from: execute$lambda-0, reason: not valid java name */
    public static final void m989execute$lambda0(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public KNExecutorService(ExecutorService iExecutor) {
        Intrinsics.checkNotNullParameter(iExecutor, "iExecutor");
        this.iExecutor = iExecutor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        this.iExecutor.execute(new Runnable() { // from class: X.1Fh3
            @Override // java.lang.Runnable
            public final void run() {
                KNExecutorService.m989execute$lambda0(runnable);
            }
        });
    }
}
