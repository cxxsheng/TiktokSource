package com.bytedance.bdp.bdpbase.util;

import com.bytedance.bdp.bdpbase.util.BdpThreadUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BdpThreadUtil$executorIO$1 extends TransmitThreadPoolExecutor {
    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        try {
            super.execute(command);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.BdpThreadUtil$executorIO$1", "exe", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            BdpThreadUtil.executeCPU(command);
        }
    }

    public BdpThreadUtil$executorIO$1(int i, TimeUnit timeUnit, SynchronousQueue<Runnable> synchronousQueue, BdpThreadUtil.BdpThreadFactory bdpThreadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(0, i, 60L, timeUnit, synchronousQueue, bdpThreadFactory, rejectedExecutionHandler);
    }
}
