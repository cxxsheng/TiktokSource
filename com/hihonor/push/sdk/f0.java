package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.z;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class f0 implements ServiceConnection {
    public static final Object e = new Object();
    public AsyncContext _async_context;
    public final RemoteServiceBean a;
    public a b;
    public Handler c = null;
    public boolean d = false;

    public interface a {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_hihonor_push_sdk_f0_fork_by_transmit_onServiceConnected(componentName, iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void a() {
        synchronized (e) {
            Handler handler = this.c;
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 1001);
                this.c = null;
            }
        }
    }

    public void b() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trying to unbind service from ");
            sb.append(this);
            StringBuilderCache.release(sb);
            l.e.a().unbindService(this);
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on unBind service exception:");
            sb2.append(e2.getMessage());
            StringBuilderCache.release(sb2);
        }
    }

    public f0(RemoteServiceBean remoteServiceBean) {
        this.a = remoteServiceBean;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.a.a.set(1);
            c0Var.a.a(8002002);
            c0Var.a.b = null;
        }
    }

    public final void a(int i) {
        int i2;
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            AtomicInteger atomicInteger = c0Var.a.a;
            if (i == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            atomicInteger.set(i2);
            c0Var.a.a(i);
            c0Var.a.b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        if (this.d) {
            this.d = false;
            return;
        }
        b();
        a();
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.a.a.set(1);
            c0Var.a.a(8002005);
            c0Var.a.b = null;
        }
    }

    public void com_hihonor_push_sdk_f0_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a();
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.a.b = IPushInvoke.Stub.asInterface(iBinder);
            if (c0Var.a.b == null) {
                c0Var.a.d.b();
                c0Var.a.a.set(1);
                c0Var.a.a(8002001);
                return;
            }
            c0Var.a.a.set(3);
            b0.a aVar2 = c0Var.a.c;
            if (aVar2 == null) {
                return;
            }
            z.a aVar3 = (z.a) aVar2;
            if (Looper.myLooper() == z.this.a.getLooper()) {
                aVar3.b();
            } else {
                z.this.a.post(new x(aVar3));
            }
        }
    }
}
