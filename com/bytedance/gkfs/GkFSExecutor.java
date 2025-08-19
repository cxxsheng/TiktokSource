package com.bytedance.gkfs;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class GkFSExecutor {
    public static final GkFSExecutor LIZJ = new GkFSExecutor();
    public static final TransmitThreadPoolExecutor LIZ = new TransmitThreadPoolExecutor(3, 5, 30, TimeUnit.MINUTES, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Gxr
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "gkfs-parallel");
            ThreadMethodProxy.setPriority(transmitThread, 6);
            return transmitThread;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(60));

    @JvmStatic
    public static final void LIZ(Runnable runnable) {
        LIZJ.getClass();
        ((Handler) LIZIZ.getValue()).post(runnable);
    }
}
