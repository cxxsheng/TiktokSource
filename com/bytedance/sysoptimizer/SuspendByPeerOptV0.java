package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.bytedance.shadowhook.ShadowHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class SuspendByPeerOptV0 {
    public static native int nStart(boolean z);

    public static void mockTimeout() {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.sysoptimizer.SuspendByPeerOptV0.1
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
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            int iNStart = nStart(z);
            if (z) {
                mockTimeout();
            }
            return iNStart;
        }
        return -1;
    }
}
