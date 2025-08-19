package com.bytedance.sysoptimizer;

import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class SuspendByPeerOpt {
    public static native int nStart(boolean z);

    public static void mockTimeout() {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.SuspendByPeerOpt.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    ThreadMethodProxy.setName(ThreadMethodProxy.currentThread(), "world");
                    Thread.getAllStackTraces();
                }
            }
        });
        ThreadMethodProxy.start(transmitThread);
        ThreadMethodProxy.setName(transmitThread, "hello");
    }

    public static int start(Context context, boolean z) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            int iNStart = nStart(z);
            if (z) {
                mockTimeout();
            }
            return iNStart;
        }
        return -1;
    }
}
