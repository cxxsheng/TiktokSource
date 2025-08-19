package com.bytedance.bdp.appbase.base.thread;

import X.C0JCL;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes4.dex */
public class PlatformHandlerThread {
    public static volatile C0JCL LIZ;
    public static volatile C0JCL LIZIZ;
    public static volatile BdpHandler LIZJ;
    public static volatile BdpHandler LIZLLL;

    public static Handler getBackgroundHandler() {
        BdpHandler bdpHandler;
        synchronized (PlatformHandlerThread.class) {
            getBackgroundHandlerThread();
            bdpHandler = LIZLLL;
        }
        return bdpHandler;
    }

    public static Handler getDefaultHandler() {
        BdpHandler bdpHandler;
        synchronized (PlatformHandlerThread.class) {
            getDefaultHandlerThread();
            bdpHandler = LIZJ;
        }
        return bdpHandler;
    }

    public static HandlerThread getBackgroundHandlerThread() {
        C0JCL c0jcl;
        if (LIZIZ != null && ThreadMethodProxy.isAlive(LIZIZ)) {
            return LIZIZ;
        }
        synchronized (PlatformHandlerThread.class) {
            if (LIZIZ == null || !ThreadMethodProxy.isAlive(LIZIZ)) {
                LIZIZ = new C0JCL(0);
                ThreadMethodProxy.start(LIZIZ);
                BdpHandler bdpHandler = new BdpHandler(LIZIZ.getLooper());
                QmiHandler.setName2(bdpHandler, "PlatformHandlerThread_getBackgroundHandlerThread_backgroundHandler");
                LIZLLL = bdpHandler;
            }
            c0jcl = LIZIZ;
        }
        return c0jcl;
    }

    public static HandlerThread getDefaultHandlerThread() {
        C0JCL c0jcl;
        if (LIZ != null && ThreadMethodProxy.isAlive(LIZ)) {
            return LIZ;
        }
        synchronized (PlatformHandlerThread.class) {
            if (LIZ == null || !ThreadMethodProxy.isAlive(LIZ)) {
                LIZ = new C0JCL();
                Process.setThreadPriority(1);
                ThreadMethodProxy.start(LIZ);
                BdpHandler bdpHandler = new BdpHandler(LIZ.getLooper());
                QmiHandler.setName2(bdpHandler, "PlatformHandlerThread_getDefaultHandlerThread_defaultHandler");
                LIZJ = bdpHandler;
            }
            c0jcl = LIZ;
        }
        return c0jcl;
    }
}
