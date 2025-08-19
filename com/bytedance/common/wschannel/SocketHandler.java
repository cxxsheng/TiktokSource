package com.bytedance.common.wschannel;

import X.C440770HAa;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public class SocketHandler implements WeakHandler.IHandler {
    public static WeakHandler mHandler;
    public static volatile SocketHandler sInstance;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public WeakHandler getHandler() {
        return mHandler;
    }

    public static SocketHandler inst() {
        if (sInstance == null) {
            synchronized (SocketHandler.class) {
                if (sInstance == null) {
                    sInstance = new SocketHandler();
                }
            }
        }
        return sInstance;
    }

    public SocketHandler() {
        if (mHandler == null) {
            try {
                mHandler = C440770HAa.LIZJ().a;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.SocketHandler", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("WsHT");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                WeakHandler weakHandler = new WeakHandler(pthreadHandlerThreadV2.getLooper(), this);
                QmiHandler.setName2(weakHandler, "SocketHandler_<init>_mHandler");
                mHandler = weakHandler;
            }
        }
    }

    public void postRunnable(Runnable runnable) {
        postRunnable(runnable, 0L);
    }

    public static void setStartedHandlerThread(HandlerThread handlerThread) {
        synchronized (SocketHandler.class) {
            if (mHandler == null) {
                WeakHandler weakHandler = new WeakHandler(handlerThread.getLooper(), new WeakHandler.IHandler() { // from class: com.bytedance.common.wschannel.SocketHandler.1
                    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                    public void handleMsg(Message message) {
                    }
                });
                QmiHandler.setName2(weakHandler, "SocketHandler_setStartedHandlerThread_mHandler");
                mHandler = weakHandler;
            }
        }
    }

    public void postRunnable(Runnable runnable, long j) {
        if (j <= 0) {
            mHandler.post(runnable);
        } else {
            mHandler.postDelayed(runnable, j);
        }
    }
}
