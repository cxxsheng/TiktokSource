package com.bytedance.minigame.merge.appbase.base.thread;

import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes30.dex */
public class PlatformHandlerThread {
    public static volatile Handler backgroundHandler;
    public static volatile HandlerThread backgroundHandlerThread;
    public static volatile Handler defaultHandler;
    public static volatile HandlerThread defaultHandlerThread;
    public static volatile Handler defaultMainHandler;
    public static HashMap<String, HandlerThread> handlerThreads;

    public static Handler getDefaultMainHandler() {
        return defaultMainHandler;
    }

    public static class InnerHandlerThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;
        public volatile boolean isStart;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
        public synchronized void start() {
            if (this.isStart) {
                return;
            }
            this.isStart = true;
            super.start();
        }

        public InnerHandlerThread(String str) {
            super(str);
        }

        public InnerHandlerThread(String str, int i) {
            super(str, i);
        }
    }

    static {
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "PlatformHandlerThread_<clinit>_defaultMainHandler");
        defaultMainHandler = bdpHandler;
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
                backgroundHandlerThread = new NoQuitHandlerThread("platform-back-handler", 10);
                ThreadMethodProxy.start(backgroundHandlerThread);
                BdpHandler bdpHandler = new BdpHandler(backgroundHandlerThread.getLooper());
                QmiHandler.setName2(bdpHandler, "PlatformHandlerThread_getBackgroundHandlerThread_backgroundHandler");
                backgroundHandler = bdpHandler;
            }
            handlerThread = backgroundHandlerThread;
        }
        return handlerThread;
    }

    public static HandlerThread getDefaultHandlerThread() {
        HandlerThread handlerThread;
        synchronized (PlatformHandlerThread.class) {
            if (defaultHandlerThread == null) {
                defaultHandlerThread = new NoQuitHandlerThread("platform-handler");
                ThreadMethodProxy.start(defaultHandlerThread);
                BdpHandler bdpHandler = new BdpHandler(defaultHandlerThread.getLooper());
                QmiHandler.setName2(bdpHandler, "PlatformHandlerThread_getDefaultHandlerThread_defaultHandler");
                defaultHandler = bdpHandler;
            }
            handlerThread = defaultHandlerThread;
        }
        return handlerThread;
    }

    public static class NoQuitHandlerThread extends InnerHandlerThread {
        public CallbackRunnable _d_p;

        @Override // android.os.HandlerThread
        public boolean quit() {
            return true;
        }

        @Override // android.os.HandlerThread
        public boolean quitSafely() {
            return true;
        }

        public NoQuitHandlerThread(String str) {
            super(str);
        }

        public NoQuitHandlerThread(String str, int i) {
            super(str, i);
        }
    }

    public static HandlerThread getNewHandlerThread(String str) {
        return getNewHandlerThread(str, 0, "");
    }

    public static HandlerThread getNewHandlerThread(String str, String str2) {
        return getNewHandlerThread(str, 0, str2);
    }

    public static HandlerThread getNewHandlerThread(String str, int i, String str2) {
        HandlerThread innerHandlerThread;
        synchronized (PlatformHandlerThread.class) {
            Iterator<Map.Entry<String, HandlerThread>> it = handlerThreads.entrySet().iterator();
            while (it.hasNext()) {
                if (!ThreadMethodProxy.isAlive(it.next().getValue())) {
                    it.remove();
                }
            }
            innerHandlerThread = handlerThreads.get(str);
            if (innerHandlerThread == null) {
                innerHandlerThread = new InnerHandlerThread(str, i);
                ThreadMethodProxy.start(innerHandlerThread);
                handlerThreads.put(str, innerHandlerThread);
            }
        }
        return innerHandlerThread;
    }
}
