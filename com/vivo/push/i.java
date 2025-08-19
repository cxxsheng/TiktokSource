package com.vivo.push;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.vivo.push.util.ag;
import com.vivo.vms.IPCInvoke;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes43.dex */
public final class i implements ServiceConnection {
    public static final Object a = new Object();
    public static Map<String, i> b = new HashMap();
    public AsyncContext _async_context;
    public boolean c;
    public String d;
    public Context e;
    public volatile IPCInvoke g;
    public String i;
    public Handler j;
    public Object h = new Object();
    public AtomicInteger f = new AtomicInteger(1);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_vivo_push_i_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    private void e() {
        QmiHandler.removeMessages2(this.j, 1);
    }

    private void d() {
        QmiHandler.removeMessages2(this.j, 1);
        this.j.sendEmptyMessageDelayed(1, PageSessionHandleDelay.DEFAULT);
    }

    private boolean c() {
        Intent intent = new Intent(this.i);
        intent.setPackage(this.d);
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.e, intent, this, 1);
        } catch (Exception e) {
            com.vivo.push.util.t.a("AidlManager", "bind core error", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            this.e.unbindService(this);
        } catch (Exception e) {
            com.vivo.push.util.t.a("AidlManager", O.C("On unBindServiceException:", e.getMessage()));
        }
    }

    private void b() {
        int i = this.f.get();
        com.vivo.push.util.t.d("AidlManager", "Enter connect, Connection Status: ".concat(String.valueOf(i)));
        if (i != 4 && i != 2 && i != 3 && i != 5 && this.c) {
            a(2);
            if (!c()) {
                a(1);
                com.vivo.push.util.t.a("AidlManager", "bind core service fail");
            } else {
                d();
            }
        }
    }

    public final boolean a() {
        String strA = com.vivo.push.util.z.a(this.e);
        this.d = strA;
        boolean z = false;
        if (TextUtils.isEmpty(strA)) {
            com.vivo.push.util.t.c(this.e, "push pkgname is null");
            return false;
        }
        if (ag.a(this.e, this.d) >= 1260) {
            z = true;
        }
        this.c = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.f.set(i);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.g = null;
        a(1);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.vivo.push.util.t.b("AidlManager", "onBindingDied : ".concat(String.valueOf(componentName)));
    }

    public final boolean a(Bundle bundle) {
        b();
        if (this.f.get() == 2) {
            synchronized (this.h) {
                try {
                    this.h.wait(2000L);
                } catch (InterruptedException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        try {
            int i = this.f.get();
            if (i == 4) {
                QmiHandler.removeMessages2(this.j, 2);
                this.j.sendEmptyMessageDelayed(2, 30000L);
                this.g.asyncCall(bundle, null);
                return true;
            }
            com.vivo.push.util.t.d("AidlManager", "invoke error : connect status = ".concat(String.valueOf(i)));
            return false;
        } catch (Exception e2) {
            com.vivo.push.util.t.a("AidlManager", "invoke error ", e2);
            int i2 = this.f.get();
            com.vivo.push.util.t.d("AidlManager", "Enter disconnect, Connection Status: ".concat(String.valueOf(i2)));
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        a(1);
                        f();
                        return false;
                    }
                    return false;
                }
                a(1);
                return false;
            }
            e();
            a(1);
            return false;
        }
    }

    public i(Context context, String str) {
        this.j = null;
        this.e = context;
        this.i = str;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new j(this));
        QmiHandler.setName2(transmitHandler, "i_<init>_j");
        this.j = transmitHandler;
        String strA = com.vivo.push.util.z.a(context);
        this.d = strA;
        if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(this.i)) {
            this.c = ag.a(context, this.d) >= 1260;
            b();
        } else {
            com.vivo.push.util.t.c(this.e, O.C("init error : push pkgname is ", this.d, " ; action is ", this.i));
            this.c = false;
        }
    }

    public static i a(Context context, String str) {
        i iVar;
        i iVar2 = b.get(str);
        if (iVar2 == null) {
            synchronized (a) {
                iVar = b.get(str);
                if (iVar == null) {
                    iVar = new i(context, str);
                    b.put(str, iVar);
                }
            }
            return iVar;
        }
        return iVar2;
    }

    public final void com_vivo_push_i_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        e();
        this.g = IPCInvoke.Stub.asInterface(iBinder);
        if (this.g == null) {
            com.vivo.push.util.t.d("AidlManager", "onServiceConnected error : aidl must not be null.");
            f();
            this.f.set(1);
            return;
        }
        if (this.f.get() == 2) {
            a(4);
        } else if (this.f.get() != 4) {
            f();
        }
        synchronized (this.h) {
            this.h.notifyAll();
        }
    }
}
