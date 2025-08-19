package com.xiaomi.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public class l {
    public static volatile Handler a;

    /* renamed from: a, reason: collision with other field name */
    public static final Object f942a = new Object();
    public static volatile Handler b;

    public static Handler b() {
        if (a == null) {
            synchronized (l.class) {
                if (a == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("handle_receiver");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "l_b_a");
                    a = transmitHandler;
                }
            }
        }
        return a;
    }

    public static Handler a() {
        if (b == null) {
            synchronized (f942a) {
                if (b == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("receiver_task");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "l_a_b");
                    b = transmitHandler;
                }
            }
        }
        return b;
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        return a(context, broadcastReceiver, intentFilter, (String) null, i);
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return a(context, broadcastReceiver, intentFilter, str, handler, 2);
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i) {
        return a(context, broadcastReceiver, intentFilter, str, b(), i);
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        if (context != null && broadcastReceiver != null && intentFilter != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler, i);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
        }
        return null;
    }
}
