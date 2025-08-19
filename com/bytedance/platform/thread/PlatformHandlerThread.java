package com.bytedance.platform.thread;

import X.HandlerThreadC435440Gvb;
import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class PlatformHandlerThread {
    public static volatile Handler backgroundHandler;
    public static volatile HandlerThread backgroundHandlerThread;
    public static volatile Handler defaultHandler;
    public static volatile HandlerThread defaultHandlerThread;
    public static volatile Handler defaultMainHandler;
    public static HashMap<String, HandlerThread> handlerThreads;

    public static HandlerThread getNewHandlerThread(String str) {
        return com_bytedance_platform_thread_PlatformHandlerThread_com_ss_android_ugc_aweme_lancet_ThreadConvergenceLancet_getNewHandlerThread(str);
    }

    public static Handler getDefaultMainHandler() {
        return defaultMainHandler;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlatformHandlerThread_<clinit>_defaultMainHandler");
        defaultMainHandler = transmitHandler;
        handlerThreads = new HashMap<>();
    }

    public static Handler getBackgroundHandler() {
        Handler handler;
        synchronized (PlatformHandlerThread.class) {
            if (backgroundHandler == null) {
                getBackgroundHandlerThread();
            }
            handler = backgroundHandler;
        }
        return handler;
    }

    public static Handler getDefaultHandler() {
        Handler handler;
        synchronized (PlatformHandlerThread.class) {
            if (defaultHandler == null) {
                getDefaultHandlerThread();
            }
            handler = defaultHandler;
        }
        return handler;
    }

    public static HandlerThread getBackgroundHandlerThread() {
        HandlerThread handlerThread;
        synchronized (PlatformHandlerThread.class) {
            if (backgroundHandlerThread == null) {
                backgroundHandlerThread = new HandlerThreadC435440Gvb("back_handler_thread", 10);
                ThreadMethodProxy.start(backgroundHandlerThread);
                TransmitHandler transmitHandler = new TransmitHandler(backgroundHandlerThread.getLooper());
                QmiHandler.setName2(transmitHandler, "PlatformHandlerThread_getBackgroundHandlerThread_backgroundHandler");
                backgroundHandler = transmitHandler;
            }
            handlerThread = backgroundHandlerThread;
        }
        return handlerThread;
    }

    public static HandlerThread getDefaultHandlerThread() {
        HandlerThread handlerThread;
        synchronized (PlatformHandlerThread.class) {
            if (defaultHandlerThread == null) {
                defaultHandlerThread = new HandlerThreadC435440Gvb();
                ThreadMethodProxy.start(defaultHandlerThread);
                TransmitHandler transmitHandler = new TransmitHandler(defaultHandlerThread.getLooper());
                QmiHandler.setName2(transmitHandler, "PlatformHandlerThread_getDefaultHandlerThread_defaultHandler");
                defaultHandler = transmitHandler;
            }
            handlerThread = defaultHandlerThread;
        }
        return handlerThread;
    }

    public static HandlerThread com_bytedance_platform_thread_PlatformHandlerThread__getNewHandlerThread$___twin___(String str) {
        return getNewHandlerThread(str, 0, "");
    }

    public static HandlerThread com_bytedance_platform_thread_PlatformHandlerThread_com_ss_android_ugc_aweme_lancet_ThreadConvergenceLancet_getNewHandlerThread(String str) {
        if ("pool-monitor".equals(str)) {
            return new FakeHandlerThread(str);
        }
        return com_bytedance_platform_thread_PlatformHandlerThread__getNewHandlerThread$___twin___(str);
    }

    public static HandlerThread getNewHandlerThread(String str, String str2) {
        return getNewHandlerThread(str, 0, str2);
    }

    public static HandlerThread getNewHandlerThread(String str, int i, String str2) {
        Iterator<Map.Entry<String, HandlerThread>> it = handlerThreads.entrySet().iterator();
        while (it.hasNext()) {
            if (!ThreadMethodProxy.isAlive(it.next().getValue())) {
                it.remove();
            }
        }
        HandlerThread handlerThread = handlerThreads.get(str);
        if (handlerThread == null) {
            HandlerThreadC435440Gvb handlerThreadC435440Gvb = new HandlerThreadC435440Gvb(str, i);
            ThreadMethodProxy.start(handlerThreadC435440Gvb);
            handlerThreads.put(str, handlerThreadC435440Gvb);
            return handlerThreadC435440Gvb;
        }
        return handlerThread;
    }
}
