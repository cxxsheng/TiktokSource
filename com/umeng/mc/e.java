package com.umeng.mc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class e {
    public static HandlerThread a;
    public static Handler b;
    public static h c;
    public static Object d = new Object();
    public static HashMap<Integer, a> e = null;

    public interface a {
        void a(Object obj, int i);
    }

    public static synchronized void a() {
        try {
            if (a == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("work_thread");
                a = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                if (b == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(a.getLooper()) { // from class: com.umeng.mc.e.1
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                com_umeng_mc_e$1_fork_by_async_handleMessage(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public void com_umeng_mc_e$1_fork_by_async_handleMessage(Message message) {
                            if (message.what == 256) {
                                e.b(message);
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "e_a_b");
                    b = (AnonymousClass1) transmitHandler;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Message message) {
        a aVar;
        int i = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i / 100);
        HashMap<Integer, a> map = e;
        if (map != null && map.containsKey(numValueOf) && (aVar = e.get(numValueOf)) != null) {
            aVar.a(obj, i);
        }
    }

    public static void a(Context context, int i, a aVar, Object obj) {
        a(context, 256, i, aVar, obj, 0L);
    }

    public static void a(Context context, int i, int i2, a aVar, Object obj, long j) {
        if (context != null && aVar != null) {
            if (e == null) {
                e = new HashMap<>();
            }
            Integer numValueOf = Integer.valueOf(i2 / 100);
            if (!e.containsKey(numValueOf)) {
                e.put(numValueOf, aVar);
            }
            if (a == null || b == null) {
                a();
            }
            try {
                if (b != null) {
                    synchronized (d) {
                        if (c == null) {
                            c = new h();
                        }
                    }
                    Message messageObtainMessage = b.obtainMessage();
                    messageObtainMessage.what = i;
                    messageObtainMessage.arg1 = i2;
                    messageObtainMessage.obj = obj;
                    b.sendMessageDelayed(messageObtainMessage, j);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
