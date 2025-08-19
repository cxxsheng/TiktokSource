package com.vivo.push;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes43.dex */
public final class t {
    public static final Handler a;
    public static final HandlerThread b;
    public static final Handler c;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "t_<clinit>_a");
        a = transmitHandler;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("push_client_thread");
        b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        u uVar = new u(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(uVar, "t_<clinit>_c");
        c = uVar;
    }

    public static void b(Runnable runnable) {
        a.post(runnable);
    }

    public static void c(Runnable runnable) {
        Handler handler = c;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        Handler handler = c;
        QmiHandler.removeCallbacks2(handler, runnable);
        handler.postDelayed(runnable, 15000L);
    }

    public static void a(s sVar) {
        if (sVar == null) {
            com.vivo.push.util.t.a("PushClientThread", "client thread error, task is null!");
            return;
        }
        int iA = sVar.a();
        Message message = new Message();
        message.what = iA;
        message.obj = sVar;
        c.sendMessageDelayed(message, 0L);
    }
}
