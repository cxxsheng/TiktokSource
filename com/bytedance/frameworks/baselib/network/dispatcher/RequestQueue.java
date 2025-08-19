package com.bytedance.frameworks.baselib.network.dispatcher;

import X.AbstractRunnableC20215113wY;
import X.C20214313wQ;
import X.C20214413wR;
import X.C20215013wX;
import X.InterfaceC20215513wc;

/* loaded from: classes36.dex */
public class RequestQueue implements InterfaceC20215513wc {
    public static volatile boolean sDynamicAdjustThreadPoolSizeOpen = true;
    public static volatile RequestQueue sRequestQueue;
    public static volatile C20214413wR sThreadConfig;

    public static boolean isDynamicAdjustThredPool() {
        return sDynamicAdjustThreadPoolSizeOpen;
    }

    public RequestQueue() {
        this(8, 8);
    }

    public static RequestQueue getDefaultRequestQueue() {
        if (sRequestQueue == null) {
            synchronized (RequestQueue.class) {
                if (sRequestQueue == null) {
                    sRequestQueue = new RequestQueue();
                }
            }
        }
        return sRequestQueue;
    }

    public static synchronized C20214413wR getThreadPoolConfig() {
        if (sThreadConfig == null) {
            C20214313wQ c20214313wQ = new C20214313wQ();
            c20214313wQ.LIZ(8, 8);
            c20214313wQ.LIZIZ(8, 8);
            c20214313wQ.LJFF = 30L;
            c20214313wQ.LJII = 10L;
            c20214313wQ.LJI = 10L;
            c20214313wQ.LJIIIIZZ = true;
            sThreadConfig = new C20214413wR(c20214313wQ);
        }
        return sThreadConfig;
    }

    public static synchronized void setThreadPoolConfig(C20214413wR c20214413wR) {
        sThreadConfig = c20214413wR;
        sThreadConfig.LJIIIIZZ = sDynamicAdjustThreadPoolSizeOpen;
    }

    public synchronized void add(ApiThread apiThread) {
        if (apiThread != null) {
            C20215013wX.h.LIZ(apiThread);
        }
    }

    public synchronized void addDownload(ApiThread apiThread) {
        if (apiThread != null) {
            C20215013wX.h.LIZIZ(apiThread);
        }
    }

    public static synchronized void setDynamicAdjustThreadPoolSizeOpen(boolean z) {
        sDynamicAdjustThreadPoolSizeOpen = z;
        if (sThreadConfig != null) {
            sThreadConfig.LJIIIIZZ = sDynamicAdjustThreadPoolSizeOpen;
        }
    }

    @Override // X.InterfaceC20215513wc
    public synchronized void add(AbstractRunnableC20215113wY abstractRunnableC20215113wY) {
        if (abstractRunnableC20215113wY != null) {
            C20215013wX.h.LIZ(abstractRunnableC20215113wY);
        }
    }

    @Override // X.InterfaceC20215513wc
    public synchronized void addDownload(AbstractRunnableC20215113wY abstractRunnableC20215113wY) {
        if (abstractRunnableC20215113wY != null) {
            C20215013wX.h.LIZIZ(abstractRunnableC20215113wY);
        }
    }

    public RequestQueue(int i, int i2) {
        if (sThreadConfig == null) {
            C20214313wQ c20214313wQ = new C20214313wQ();
            c20214313wQ.LIZ(8, 8);
            c20214313wQ.LIZIZ(8, 8);
            c20214313wQ.LJFF = 30L;
            c20214313wQ.LJII = 10L;
            c20214313wQ.LJI = 10L;
            c20214313wQ.LJIIIIZZ = true;
            sThreadConfig = new C20214413wR(c20214313wQ);
        }
    }
}
