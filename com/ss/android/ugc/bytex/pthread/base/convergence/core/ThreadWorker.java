package com.ss.android.ugc.bytex.pthread.base.convergence.core;

import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public final class ThreadWorker implements IThreadWorker, PriorityRunnable {
    public static final Companion Companion = new Companion();
    public final Function1<Thread, Unit> callback;
    public final Thread delegate;
    public final IThreadExitListener exitListener;
    public boolean skipSetPriority;
    public final int type;

    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThreadWorker(Thread thread, boolean z, IThreadExitListener iThreadExitListener, int i, Function1<? super Thread, Unit> function1) {
        this.delegate = thread;
        this.skipSetPriority = z;
        this.exitListener = iThreadExitListener;
        this.type = i;
        this.callback = function1;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker
    public Thread getDelegate() {
        return this.delegate;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider
    public int priorityAffinity() {
        Object obj = this.delegate;
        if (!(obj instanceof PriorityProvider)) {
            obj = null;
        }
        PriorityProvider priorityProvider = (PriorityProvider) obj;
        if (priorityProvider != null) {
            return priorityProvider.priorityAffinity();
        }
        return 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:5:0x0008, B:7:0x000e, B:8:0x0013, B:10:0x0025, B:12:0x0036, B:14:0x0041, B:16:0x0045, B:18:0x004b, B:20:0x0051, B:23:0x005e, B:24:0x0063, B:26:0x006a, B:21:0x0055), top: B:34:0x0008 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r7 = this;
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r2 == 0) goto L82
            com.ss.android.ugc.bytex.pthread.base.convergence.core.ICoreThread r2 = (com.ss.android.ugc.bytex.pthread.base.convergence.core.ICoreThread) r2
            int r0 = r7.type     // Catch: java.lang.Throwable -> L78
            r0 = r0 & 5
            if (r0 <= 0) goto L13
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            r2.associateDelegateThread(r0)     // Catch: java.lang.Throwable -> L78
        L13:
            com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool r6 = com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool.INSTANCE     // Catch: java.lang.Throwable -> L78
            com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver r3 = r6.getThreadLifecycleObserver()     // Catch: java.lang.Throwable -> L78
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            int r5 = r0.getPriority()     // Catch: java.lang.Throwable -> L78
            com.ss.android.ugc.bytex.pthread.base.convergence.executor.IThreadNameTransformer r4 = r6.getThreadNameTransformer()     // Catch: java.lang.Throwable -> L78
            if (r4 == 0) goto L55
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = "delegate.name"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r4.transform(r1)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L55
        L36:
            r2.setName(r0)     // Catch: java.lang.Throwable -> L78
            com.ss.android.ugc.bytex.pthread.base.convergence.core.ExecuteController r0 = com.ss.android.ugc.bytex.pthread.base.convergence.core.ExecuteController.INSTANCE     // Catch: java.lang.Throwable -> L78
            boolean r0 = r0.adjustThreadPriority()     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L5c
            boolean r0 = r7.skipSetPriority     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L5c
            boolean r0 = r6.getEnablePriority()     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L5c
            int r0 = r2.getPriority()     // Catch: java.lang.Throwable -> L78
            if (r0 == r5) goto L5c
            r2.setPriority(r5)     // Catch: java.lang.Throwable -> L78
            goto L5c
        L55:
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L78
            goto L36
        L5c:
            if (r3 == 0) goto L63
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            r3.onAttach(r2, r0)     // Catch: java.lang.Throwable -> L78
        L63:
            kotlin.jvm.functions.Function1<java.lang.Thread, kotlin.Unit> r0 = r7.callback     // Catch: java.lang.Throwable -> L78
            r0.invoke(r2)     // Catch: java.lang.Throwable -> L78
            if (r3 == 0) goto L6f
            java.lang.Thread r0 = r7.delegate     // Catch: java.lang.Throwable -> L78
            r3.onDetach(r2, r0)     // Catch: java.lang.Throwable -> L78
        L6f:
            r2.resetThread()
            com.ss.android.ugc.bytex.pthread.base.convergence.core.IThreadExitListener r0 = r7.exitListener
            r0.onThreadExit()
            return
        L78:
            r1 = move-exception
            r2.resetThread()
            com.ss.android.ugc.bytex.pthread.base.convergence.core.IThreadExitListener r0 = r7.exitListener
            r0.onThreadExit()
            throw r1
        L82:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.bytex.pthread.base.convergence.core.ICoreThread"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.core.ThreadWorker.run():void");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker
    public void setPriorityEnable(boolean z) {
        this.skipSetPriority = !z;
    }
}
