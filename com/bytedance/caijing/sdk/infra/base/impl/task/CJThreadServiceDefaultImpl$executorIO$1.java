package com.bytedance.caijing.sdk.infra.base.impl.task;

import com.bytedance.caijing.sdk.infra.base.impl.task.CJThreadServiceDefaultImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CJThreadServiceDefaultImpl$executorIO$1 extends TransmitThreadPoolExecutor {
    public final /* synthetic */ CJThreadServiceDefaultImpl c;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            super.execute(command);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ta.CJThreadServiceDefaultImpl$executorIO$1", "exe", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            this.c.executeCPU(command);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJThreadServiceDefaultImpl$executorIO$1(CJThreadServiceDefaultImpl cJThreadServiceDefaultImpl, TimeUnit timeUnit, SynchronousQueue<Runnable> synchronousQueue, CJThreadServiceDefaultImpl.CJThreadFactory cJThreadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(0, 128, 60L, timeUnit, synchronousQueue, cJThreadFactory, rejectedExecutionHandler);
        this.c = cJThreadServiceDefaultImpl;
    }
}
