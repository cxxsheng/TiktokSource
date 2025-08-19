package com.bytedance.common.jato.view;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes.dex */
public class ViewHandler {
    public static Handler handler;
    public static volatile boolean isInited;
    public static HandlerThread worker;

    public static Handler getHandler() {
        if (!isInited) {
            synchronized (ViewHandler.class) {
                if (!isInited) {
                    init();
                    isInited = true;
                }
            }
        }
        return handler;
    }

    public static void init() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ViewHandler");
        worker = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(worker.getLooper());
        QmiHandler.setName2(transmitHandler, "ViewHandler_init_handler");
        handler = transmitHandler;
    }
}
