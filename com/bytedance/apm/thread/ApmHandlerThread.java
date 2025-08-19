package com.bytedance.apm.thread;

import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ApmHandlerThread {
    public static volatile Handler defaultMainHandler;
    public static HashSet<HandlerThread> handlerThreads = new HashSet<>();

    public static Handler getDefaultMainHandler() {
        return defaultMainHandler;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ApmHandlerThread_<clinit>_defaultMainHandler");
        defaultMainHandler = transmitHandler;
    }

    public static HandlerThread getNewHandlerThread(String str) {
        return getNewHandlerThread(str, -1);
    }

    public static ThreadWithHandler getThreadWithHandler(String str) {
        ThreadWithHandler threadWithHandler = new ThreadWithHandler(str);
        threadWithHandler.start();
        return threadWithHandler;
    }

    public static HandlerThread getNewHandlerThread(String str, int i) {
        Iterator<HandlerThread> it = handlerThreads.iterator();
        while (it.hasNext()) {
            if (!ThreadMethodProxy.isAlive(it.next())) {
                it.remove();
            }
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(str);
        if (i != -1) {
            ThreadMethodProxy.setPriority(pthreadHandlerThreadV2, i);
        }
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        handlerThreads.add(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }
}
