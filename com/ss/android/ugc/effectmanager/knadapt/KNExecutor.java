package com.ss.android.ugc.effectmanager.knadapt;

import X.InterfaceExecutorC20350214dF;
import com.ss.android.ugc.effectmanager.knadapt.KNExecutor;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class KNExecutor implements InterfaceExecutorC20350214dF {
    public final Executor iExecutor;

    public void shutdown() {
    }

    /* renamed from: execute$lambda-0, reason: not valid java name */
    public static final void m987execute$lambda0(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public KNExecutor(Executor iExecutor) {
        Intrinsics.checkNotNullParameter(iExecutor, "iExecutor");
        this.iExecutor = iExecutor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        this.iExecutor.execute(new Runnable() { // from class: X.1Fh2
            @Override // java.lang.Runnable
            public final void run() {
                KNExecutor.m987execute$lambda0(runnable);
            }
        });
    }
}
